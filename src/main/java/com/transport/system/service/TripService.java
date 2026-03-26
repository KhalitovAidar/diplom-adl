package com.transport.system.service;

import com.transport.system.domain.Trip;
import com.transport.system.domain.Vehicle;
import com.transport.system.domain.enumeration.CapacityType;
import com.transport.system.domain.enumeration.TechnicalStatus;
import com.transport.system.repository.RouteRepository;
import com.transport.system.repository.TripRepository;
import com.transport.system.repository.VehicleRepository;
import com.transport.system.service.dto.TripSuggestionRequest;
import com.transport.system.web.rest.errors.BadRequestAlertException;
import com.transport.system.web.rest.errors.ErrorConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TripService {

    private static final Logger log = LoggerFactory.getLogger(TripService.class);

    private final VehicleRepository vehicleRepository;
    private final TripRepository tripRepository;
    private final RouteRepository routeRepository;

    public TripService(VehicleRepository vehicleRepository, TripRepository tripRepository, RouteRepository routeRepository) {
        this.vehicleRepository = vehicleRepository;
        this.tripRepository = tripRepository;
        this.routeRepository = routeRepository;
    }

    // Автоматический подбор свободного ТС с минимально достаточной вместимостью.
    @Transactional(readOnly = true)
    public Optional<Vehicle> findAvailableVehicle(Long routeId, LocalDate tripDate, LocalTime departureTime) {
        routeRepository.findById(routeId).orElseThrow(() -> new BadRequestAlertException(
            "Маршрут не найден",
            "trip",
            ErrorConstants.ERR_VALIDATION
        ));

        var busyVehicleIds = tripRepository
            .findBusyVehiclesByDateTime(tripDate, departureTime)
            .stream()
            .map(t -> t.getVehicle().getId())
            .collect(Collectors.toSet());

        var candidates = vehicleRepository.findByCapacityAndStatus(CapacityType.MEDIUM, TechnicalStatus.OPERATIONAL);
        return candidates
            .stream()
            .filter(vehicle -> !busyVehicleIds.contains(vehicle.getId()))
            .min(Comparator.comparing(Vehicle::getPassengerCapacity));
    }

    // API-метод для фронтенда, возвращающий предложенное ТС.
    @Transactional(readOnly = true)
    public Optional<Vehicle> suggestVehicleForTrip(TripSuggestionRequest request) {
        log.debug("Запрос подбора ТС: {}", request);
        return findAvailableVehicle(request.getRouteId(), request.getTripDate(), request.getDepartureTime());
    }

    // Проверка валидности временного интервала рейса.
    public void validateTripTime(LocalTime departureTime, LocalTime arrivalTime) {
        if (!arrivalTime.isAfter(departureTime)) {
            throw new BadRequestAlertException(
                "Время прибытия должно быть позже времени отправления",
                "trip",
                ErrorConstants.ERR_VALIDATION
            );
        }
    }

    @Transactional(readOnly = true)
    public List<Trip> getTripsByDate(LocalDate date) {
        return tripRepository.findByTripDate(date);
    }

    @Transactional(readOnly = true)
    public List<Trip> getTripsByVehicleAndDate(Long vehicleId, LocalDate date) {
        return tripRepository.findByVehicleIdAndTripDate(vehicleId, date);
    }

    @Transactional(readOnly = true)
    public List<Trip> getTripsByDriverAndDate(Long driverId, LocalDate date) {
        return tripRepository.findByDriverIdAndTripDate(driverId, date);
    }
}
