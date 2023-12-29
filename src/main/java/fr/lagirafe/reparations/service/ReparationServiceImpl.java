package fr.lagirafe.reparations.service;

import fr.lagirafe.reparations.exception.ReparationNotFoundException;
import fr.lagirafe.reparations.model.Reparation;
import fr.lagirafe.reparations.model.ReparationStatus;
import fr.lagirafe.reparations.repository.ReparationRepository;
import fr.lagirafe.workbenches.model.Workbench;
import fr.lagirafe.workbenches.model.WorkbenchStatus;
import fr.lagirafe.workbenches.repository.WorkbenchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collection;

import static fr.lagirafe.reparations.model.ReparationStatus.CANCELED;
import static fr.lagirafe.reparations.model.ReparationStatus.FAILED;
import static fr.lagirafe.reparations.model.ReparationStatus.IN_PROGRESS;
import static fr.lagirafe.reparations.model.ReparationStatus.SUCCEEDED;
import static fr.lagirafe.reparations.model.ReparationStatus.WAITING;

@Service
public class ReparationServiceImpl implements ReparationService {

    @Autowired
    private ReparationRepository reparationRepository;
    @Autowired
    private WorkbenchRepository workbenchRepository;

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
    public void update(Reparation reparation, ReparationStatus status) {
        ReparationStatus oldStatus = reparation.getStatus();
        ReparationStatus newStatus = status;

        /*
         * Possible workflows are :
         * - WAITING > IN_PROGRESS > SUCCEEDED/FAILED
         * - WAITING > CANCELED
         * - WAITING > IN_PROGRESS > CANCELED (possible uniquement lorsque le réparateur se rend compte que l'appareil fonctionne correctement !)
         *
         */
        if ((oldStatus == WAITING && newStatus == IN_PROGRESS)
            || (oldStatus == IN_PROGRESS && (newStatus == SUCCEEDED || newStatus == FAILED))
            || ((oldStatus == WAITING || oldStatus == IN_PROGRESS) && newStatus == CANCELED)) {
            // We set the new status
            reparation.setStatus(newStatus);
            reparationRepository.updateReparation(reparation);
        }

        // When a reparation starts, we save its start date
        if (newStatus == IN_PROGRESS) {
            reparation.setStartDate(LocalDateTime.now());
            reparationRepository.updateReparation(reparation);
        } else if (newStatus == SUCCEEDED && newStatus == FAILED) {
            // We save the end date
            reparation.setEndDate(LocalDateTime.now());
            reparationRepository.updateReparation(reparation);
        }


        // When the workbench is closing
        if (reparation.getWorkbench().getStatus() == WorkbenchStatus.CLOSING) {
            // If the reparation is finished
            if (newStatus == SUCCEEDED || newStatus == FAILED) {
                Long a = countAssignedReparations(reparation.getWorkbench());
                // If no more customer is waiting
                if (a == 0) {
                    // We can close the workbench
                    reparation.getWorkbench().setStatus(WorkbenchStatus.CLOSED);
                    workbenchRepository.updateWorkbench(reparation.getWorkbench());
                }
            } else if (newStatus == CANCELED && countAssignedReparations(reparation.getWorkbench()) == 0) { // If the reparation is canceled
                Workbench workbench = reparation.getWorkbench();
                // We can close the workbench
                workbench.setStatus(WorkbenchStatus.CLOSED);

            }
            // We save the workbench
            workbenchRepository.updateWorkbench(reparation.getWorkbench());
        }
    }
}
