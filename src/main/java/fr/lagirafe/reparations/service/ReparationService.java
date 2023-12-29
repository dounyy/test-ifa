package fr.lagirafe.reparations.service;

import fr.lagirafe.reparations.model.Reparation;
import fr.lagirafe.workbenches.model.Workbench;

import java.util.Collection;

public interface ReparationService {

    Long countAssignedReparations(Workbench workbench);

    Collection<Reparation> fetchAllReparations();

    Reparation fetchReparation(Integer reparationId);
}
