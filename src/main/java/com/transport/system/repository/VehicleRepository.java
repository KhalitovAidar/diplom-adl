package com.transport.system.repository;

import com.transport.system.domain.Vehicle;
import com.transport.system.domain.enumeration.CapacityType;
import com.transport.system.domain.enumeration.TechnicalStatus;
import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Vehicle entity.
 */
@SuppressWarnings("unused")
@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    // Поиск свободных ТС по вместимости и техническому статусу.
    @Query("select v from Vehicle v where v.capacity = :capacity and v.technicalStatus = :status")
    List<Vehicle> findByCapacityAndStatus(@Param("capacity") CapacityType capacity, @Param("status") TechnicalStatus status);

    // Подсчет количества ТС по техническому статусу.
    long countByTechnicalStatus(TechnicalStatus status);
}
