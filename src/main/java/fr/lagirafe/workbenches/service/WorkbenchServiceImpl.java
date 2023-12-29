package fr.lagirafe.workbenches.service;

import fr.lagirafe.reparations.service.ReparationService;
import fr.lagirafe.workbenches.dto.OpenWorkbenchRequest;
import fr.lagirafe.workbenches.exception.WorkbenchAlreadyClosedException;
import fr.lagirafe.workbenches.exception.WorkbenchNotFoundException;
import fr.lagirafe.workbenches.mapper.WorkbenchMapper;
import fr.lagirafe.workbenches.model.Workbench;
import fr.lagirafe.workbenches.model.WorkbenchStatus;
import fr.lagirafe.workbenches.repository.WorkbenchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Collection;

@Service
public class WorkbenchServiceImpl implements WorkbenchService {

    @Autowired
    private WorkbenchRepository workbenchRepository;
    @Autowired
    private WorkbenchMapper workbenchMapper;
    @Autowired
    private ReparationService reparationService;

    @Override
    public void openWorkbench(OpenWorkbenchRequest request) {
        Mono.just(request)
                .map(workbenchMapper::convertOpenWorkbenchRequestToWorkbenchModel)
                .map(workbenchRepository::createWorkbench)
                .subscribe();
    }

    @Override
    public void closeWorkbench(Integer workbenchId) {
        Workbench workbench = workbenchRepository.findById(workbenchId)
                .orElseThrow(WorkbenchNotFoundException::new);
        if (workbench.getStatus() == WorkbenchStatus.CLOSED) {
            throw new WorkbenchAlreadyClosedException();
        }

        Long assignedReparations = reparationService.countAssignedReparations(workbench);
        workbench.setStatus(assignedReparations == 0L ? WorkbenchStatus.CLOSED : WorkbenchStatus.CLOSING);

        workbenchRepository.updateWorkbench(workbench);
    }

    @Override
    public Collection<Workbench> fetchAllWorkbenches() {
        return workbenchRepository.findAll();
    }

    @Override
    public Workbench fetchWorkbench(Integer workbenchId) {
        return workbenchRepository.findById(workbenchId)
                .orElseThrow(WorkbenchNotFoundException::new);
    }

}
