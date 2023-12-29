package fr.lagirafe.devicetypes.repository;

import fr.lagirafe.devicetypes.exception.DeviceTypeAlreadyExistsException;
import fr.lagirafe.devicetypes.exception.InvalidDeviceTypeException;
import fr.lagirafe.devicetypes.model.DeviceType;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

@Component
public class DeviceTypeRepositoryMock implements DeviceTypeRepository {

    private final Collection<DeviceType> deviceTypes = new ArrayList<>();

    @Override
    public DeviceType createDeviceType(DeviceType deviceType) {
        if (deviceType.getCode() == null) {
            throw new InvalidDeviceTypeException();
        }

        if (findByCode(deviceType.getCode()).isPresent()) {
            throw new DeviceTypeAlreadyExistsException();
        }

        deviceTypes.add(deviceType);

        return deviceType;
    }

    @Override
    public Optional<DeviceType> findByCode(String code) {
        return deviceTypes.stream()
                .filter(deviceType -> Objects.equals(deviceType.getCode(), code))
                .findFirst();
    }

    @Override
    public Collection<DeviceType> findAll() {
        return new ArrayList<>(deviceTypes);
    }
}
