package com.app.optimal_truck.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class RequestDTO {
    @NotNull
    @Valid
    private TruckDTO truck;

    @NotNull
    @Valid
    private List<OrderDTO> orders;
}
