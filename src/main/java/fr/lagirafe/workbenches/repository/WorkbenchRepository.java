package fr.lagirafe.workbenches.repository;

import fr.lagirafe.workbenches.model.Workbench;

import java.util.Collection;
import java.util.Optional;

public interface WorkbenchRepository {

    Workbench createWorkbench(Workbench workbench);

    Workbench updateWorkbench(Workbench workbench);

    Collection<Workbench> findOpenWorkbenchesByDeviceTypeCode(String deviceTypeCode);

    Collection<Workbench> findAll();

    Optional<Workbench> findById(Integer workbenchId);

    Collection<Workbench> findWorkbenchByDeviceTypeCode(String deviceTypeCode);
}
