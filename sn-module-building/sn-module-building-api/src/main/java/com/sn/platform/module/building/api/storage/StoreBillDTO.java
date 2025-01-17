package com.sn.platform.module.building.api.storage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StoreBillDTO {
    private Long id;
    private String propertyName;
    private String spaceName;
    private String storeStatus;

}
