package fr.lagirafe.devicetypes.repository;

import fr.lagirafe.devicetypes.model.DeviceType;

import java.util.Collection;
import java.util.Optional;

public interface DeviceTypeRepository {

    DeviceType createDeviceType(DeviceType deviceType);

    Optional<DeviceType> findByCode(String code);

    Collection<DeviceType> findAll();

}
