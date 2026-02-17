package com.app.optimal_truck.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class TruckDTO {

    @NotBlank
   private String id;

    @Positive
    @JsonProperty("max_weight_lbs")
   private long maxWeightLbs;

    @Positive
    @JsonProperty("max_volume_cuft")
   private long maxVolumeCuft;

}
