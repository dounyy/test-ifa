package fr.lagirafe.devicetypes.service;

import fr.lagirafe.devicetypes.exception.DeviceTypeNotFoundException;
import fr.lagirafe.devicetypes.model.DeviceType;
import fr.lagirafe.devicetypes.repository.DeviceTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeviceTypeServiceImpl implements DeviceTypeService {

    @Autowired
    private DeviceTypeRepository deviceTypeRepository;

    @Override
    public DeviceType findByCode(String deviceTypeCode) {
        return deviceTypeRepository.findByCode(deviceTypeCode)
                .orElseThrow(DeviceTypeNotFoundException::new);
    }
}
