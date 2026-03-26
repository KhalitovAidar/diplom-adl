package com.transport.system.service;

import com.transport.system.domain.enumeration.TechnicalStatus;
import com.transport.system.repository.VehicleRepository;
import com.transport.system.service.dto.FleetStatisticsDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Возвращает агрегированную статистику по автопарку.
    public FleetStatisticsDTO getFleetStatistics() {
        var total = vehicleRepository.count();
        var operational = vehicleRepository.countByTechnicalStatus(TechnicalStatus.OPERATIONAL);
        var repair = vehicleRepository.countByTechnicalStatus(TechnicalStatus.REPAIR);
        return new FleetStatisticsDTO(total, operational, repair);
    }
}
