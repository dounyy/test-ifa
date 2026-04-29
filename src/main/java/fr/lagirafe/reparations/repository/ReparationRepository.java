package fr.lagirafe.reparations.repository;

import fr.lagirafe.reparations.model.Reparation;

import java.util.Collection;
import java.util.Optional;

public interface ReparationRepository {

    Reparation createReparation(Reparation reparation);

    Reparation updateReparation(Reparation reparation);

    Optional<Reparation> findById(Integer reparationId);

    Collection<Reparation> findByWorkbenchNumber(Integer workbenchNumber);

    Collection<Reparation> findAll();

    Collection<Reparation> findActiveReparationsByWorkbenchNumber(Integer workbenchNumber);

}
