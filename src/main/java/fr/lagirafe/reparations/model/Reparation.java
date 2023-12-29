package fr.lagirafe.reparations.model;

import fr.lagirafe.devicetypes.model.DeviceType;
import fr.lagirafe.workbenches.model.Workbench;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Reparation {

    private Integer id;
    private Workbench workbench;
    private DeviceType deviceType;
    private String deviceTypeExtraLabel;
    private Integer customerNumber;
    private ReparationStatus status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

}
