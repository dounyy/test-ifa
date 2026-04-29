package fr.lagirafe.workbenches.repository;

import fr.lagirafe.database.RepositoryWithSequenceNumberMock;
import fr.lagirafe.workbenches.exception.InvalidWorkbenchException;
import fr.lagirafe.workbenches.exception.WorkbenchAlreadyExistsException;
import fr.lagirafe.workbenches.model.Workbench;
import fr.lagirafe.workbenches.model.WorkbenchStatus;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Component
public class WorkbenchRepositoryMock implements WorkbenchRepository, RepositoryWithSequenceNumberMock {

    private final Collection<Workbench> workbenches = new ArrayList<>();
    private final AtomicInteger idSequence = new AtomicInteger();

    @Override
    public Workbench createWorkbench(Workbench workbench) {
        if (workbench.getId() != null) {
            throw new InvalidWorkbenchException();
        }

        workbench.setId(idSequence.incrementAndGet());
        if (findById(workbench.getId()).isPresent()) {
            throw new WorkbenchAlreadyExistsException();
        }

        workbenches.add(workbench);

        return workbench;
    }

    @Override
    public Workbench updateWorkbench(Workbench workbench) {
        if (workbench.getId() == null) {
            throw new InvalidWorkbenchException();
        }

        workbenches.removeIf(r -> Objects.equals(r.getId(), workbench.getId()));
        workbenches.add(workbench);

        return workbench;
    }

    @Override
    public Collection<Workbench> findAll() {
        return new ArrayList<>(workbenches);
    }

    @Override
    public Optional<Workbench> findById(Integer workbenchId) {
        return workbenches.stream()
                .filter(workbench -> Objects.equals(workbench.getId(), workbenchId))
                .findFirst();
    }

    @Override
    public Collection<Workbench> findWorkbenchByDeviceTypeCode(String deviceTypeCode) {
        return workbenches.stream()
                .filter(workbench -> workbench.getDeviceTypeCodes().contains(deviceTypeCode))
                .collect(Collectors.toList());
    }

    @Override
    public Collection<Workbench> findOpenWorkbenchesByDeviceTypeCode(String deviceTypeCode) {
        return workbenches.stream()
                .filter(workbench -> workbench.getDeviceTypeCodes().contains(deviceTypeCode)
                        && WorkbenchStatus.OPEN.equals(workbench.getStatus()))
                .collect(Collectors.toList());
    }

    @Override
    public void incrementSequenceNumber() {
        idSequence.incrementAndGet();
    }
}
