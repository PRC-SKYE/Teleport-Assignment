package com.app.optimal_truck.DTO;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class OrderDTO {

    @NotBlank
    private String id;

    @JsonProperty("payout_cents")
    @Min(0)
    private long payoutCents;

    @JsonProperty("weight_lbs")
    @Positive
    private long weightLbs;

    @JsonProperty("volume_cuft")
    @Positive
    private long volumeCuft;

    @NotBlank
    private String origin;

    @NotBlank
    private String destination;

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("pickup_date")
    private LocalDate pickupDate;

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("delivery_date")
    private LocalDate deliveryDate;

    @NotNull
    @JsonProperty("is_hazmat")
    private Boolean isHazmat;
}
