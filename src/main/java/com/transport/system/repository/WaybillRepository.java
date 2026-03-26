package com.transport.system.repository;

import com.transport.system.domain.Waybill;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Waybill entity.
 */
@SuppressWarnings("unused")
@Repository
public interface WaybillRepository extends JpaRepository<Waybill, Long> {}
