package com.transport.system.repository;

import com.transport.system.domain.Trip;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Trip entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    // Поиск рейсов, где ТС занято в указанную дату и момент отправления.
    @Query("select t from Trip t where t.tripDate = :tripDate and :departureTime between t.departureTime and t.arrivalTime")
    List<Trip> findBusyVehiclesByDateTime(@Param("tripDate") LocalDate tripDate, @Param("departureTime") LocalTime departureTime);

    List<Trip> findByTripDate(LocalDate tripDate);

    List<Trip> findByVehicleIdAndTripDate(Long vehicleId, LocalDate tripDate);

    List<Trip> findByDriverIdAndTripDate(Long driverId, LocalDate tripDate);
}
