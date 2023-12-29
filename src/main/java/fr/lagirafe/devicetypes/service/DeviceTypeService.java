package fr.lagirafe.devicetypes.service;

import fr.lagirafe.devicetypes.model.DeviceType;

public interface DeviceTypeService {

    DeviceType findByCode(String deviceTypeCode);

}
