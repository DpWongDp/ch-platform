package com.sn.platform.module.energy.api.metering.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class EnergyLocationDTO {

    private String locationId;

    private String locationName;
}
