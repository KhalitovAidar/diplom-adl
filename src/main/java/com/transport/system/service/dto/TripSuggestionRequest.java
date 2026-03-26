package com.transport.system.service.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import javax.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TripSuggestionRequest {

    @NotNull
    private Long routeId;

    @NotNull
    private LocalDate tripDate;

    @NotNull
    private LocalTime departureTime;
}
