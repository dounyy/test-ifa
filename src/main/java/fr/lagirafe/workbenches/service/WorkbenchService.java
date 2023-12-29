package fr.lagirafe.workbenches.service;

import fr.lagirafe.devicetypes.model.DeviceType;
import fr.lagirafe.workbenches.dto.OpenWorkbenchRequest;
import fr.lagirafe.workbenches.model.Workbench;
import fr.lagirafe.workbenches.model.WorkbenchStatus;

import java.util.Collection;

public interface WorkbenchService {
    void openWorkbench(OpenWorkbenchRequest request);

    void closeWorkbench(Integer workbenchId);

    Collection<Workbench> fetchAllWorkbenches();

    Workbench fetchWorkbench(Integer workbenchId);
}
