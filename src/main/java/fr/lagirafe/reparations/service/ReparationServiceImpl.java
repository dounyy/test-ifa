package fr.lagirafe.reparations.service;

import fr.lagirafe.reparations.exception.ReparationNotFoundException;
import fr.lagirafe.reparations.model.Reparation;
import fr.lagirafe.reparations.repository.ReparationRepository;
import fr.lagirafe.workbenches.model.Workbench;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collection;

import static fr.lagirafe.reparations.model.ReparationStatus.IN_PROGRESS;
import static fr.lagirafe.reparations.model.ReparationStatus.WAITING;

@Service
public class ReparationServiceImpl implements ReparationService {

    @Autowired
    private ReparationRepository reparationRepository;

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
}
