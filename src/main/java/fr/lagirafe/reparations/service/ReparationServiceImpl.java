package fr.lagirafe.reparations.service;

import fr.lagirafe.reparations.dto.CreateReparationRequest;
import fr.lagirafe.reparations.dto.CreateReparationResponse;
import fr.lagirafe.reparations.exception.ReparationNotFoundException;
import fr.lagirafe.reparations.model.Reparation;
import fr.lagirafe.reparations.repository.ReparationRepository;
import fr.lagirafe.web.exception.BadRequestException;
import fr.lagirafe.web.exception.NotFoundException;
import fr.lagirafe.workbenches.exception.WorkbenchNotFoundException;
import fr.lagirafe.workbenches.model.Workbench;
import fr.lagirafe.workbenches.repository.WorkbenchRepository;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

import static fr.lagirafe.reparations.model.ReparationStatus.IN_PROGRESS;
import static fr.lagirafe.reparations.model.ReparationStatus.WAITING;
import static java.util.Objects.isNull;

@Service
public class ReparationServiceImpl implements ReparationService {

    @Autowired
    private ReparationRepository reparationRepository;
    @Autowired
    private WorkbenchRepository workbenchRepository;

    @Value("${properties.default-code}")
    private String defaultCode;

    @Value("${properties.max-waiting-customers}")
    private int maxWaitingCustomers;

    @Override
    public Long countAssignedReparations(Workbench workbench) {
        return reparationRepository.findByWorkbenchNumber(workbench.getWorkbenchNumber())
                .stream()
                .filter(reparation -> Arrays.asList(WAITING, IN_PROGRESS).contains(reparation.getStatus()))
                .count();
    }

    @Override
    public Collection<Reparation> fetchAllReparations() {
        return reparationRepository.findAll();
    }

    @Override
    public Reparation fetchReparation(Integer reparationId) {
        return reparationRepository.findById(reparationId)
                .orElseThrow(ReparationNotFoundException::new);
    }

    @Override
    public CreateReparationResponse createReparation(CreateReparationRequest reparationRequest) {
        if(reparationRequest.getDeviceTypeCode().equals(defaultCode) && isNull(reparationRequest.getDeviceTypeLabel())) {
            throw new BadRequestException();
        }
        Collection<Workbench> openWorkbenchs = this.workbenchRepository
                .findOpenWorkbenchesByDeviceTypeCode(reparationRequest.getDeviceTypeCode());

        Workbench bestWorkbench = openWorkbenchs.stream()
                .min(Comparator.comparingInt(w ->
                        reparationRepository.findActiveReparationsByWorkbenchNumber(w.getWorkbenchNumber()).size()
                ))
                .orElseThrow(NotFoundException::new);

        int alreadyWaiting = reparationRepository
                .findActiveReparationsByWorkbenchNumber(bestWorkbench.getWorkbenchNumber()).size();

        Reparation reparation = createReparation(reparationRequest, bestWorkbench);

        Reparation saved = reparationRepository.createReparation(reparation);

        return new CreateReparationResponse(
                saved.getId(),
                bestWorkbench.getWorkbenchNumber(),
                alreadyWaiting,
                bestWorkbench.getRepairerName(),
                alreadyWaiting >= maxWaitingCustomers
        );
    }

    private static @NonNull Reparation createReparation(CreateReparationRequest reparationRequest, Workbench bestWorkbench) {
        Reparation reparation = new Reparation();
        reparation.setWorkbench(bestWorkbench);
        reparation.setCustomerNumber(reparationRequest.getCustomerNumber());
        reparation.setStatus(WAITING);
        reparation.setDeviceTypeExtraLabel(reparationRequest.getDeviceTypeLabel());
        return reparation;
    }
}
