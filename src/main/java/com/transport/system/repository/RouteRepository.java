package com.transport.system.repository;

import com.transport.system.domain.Route;
import com.transport.system.domain.enumeration.RouteType;
import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Route entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {
    // Поиск маршрутов по типу.
    List<Route> findByRouteType(RouteType routeType);
}
