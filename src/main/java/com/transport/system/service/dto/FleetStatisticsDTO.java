package com.transport.system.service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FleetStatisticsDTO {
    private long total;
    private long operational;
    private long repair;
}
