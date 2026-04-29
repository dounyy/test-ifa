package fr.lagirafe.reparations.repository;

import fr.lagirafe.database.RepositoryWithSequenceNumberMock;
import fr.lagirafe.reparations.exception.InvalidReparationException;
import fr.lagirafe.reparations.exception.ReparationAlreadyExistsException;
import fr.lagirafe.reparations.model.Reparation;
import fr.lagirafe.reparations.model.ReparationStatus;
import lombok.NonNull;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Component
public class ReparationRepositoryMock implements ReparationRepository, RepositoryWithSequenceNumberMock {

    private final Collection<Reparation> reparations = new ArrayList<>();
    private final AtomicInteger idSequence = new AtomicInteger();

    @Override
    public Reparation createReparation(@NonNull Reparation reparation) {
        if (reparation.getId() != null) {
            throw new InvalidReparationException();
        }

        reparation.setId(idSequence.incrementAndGet());
        if (findById(reparation.getId()).isPresent()) {
            throw new ReparationAlreadyExistsException();
        }

        reparations.add(reparation);

        return reparation;
    }

    @Override
    public Reparation updateReparation(Reparation reparation) {
        if (reparation.getId() == null) {
            throw new InvalidReparationException();
        }

        reparations.removeIf(r -> Objects.equals(r.getId(), reparation.getId()));
        reparations.add(reparation);

        return reparation;
    }

    @Override
    public Optional<Reparation> findById(Integer reparationId) {
        return reparations.stream()
                .filter(reparation -> Objects.equals(reparation.getId(), reparationId))
                .findFirst();
    }

    @Override
    public Collection<Reparation> findByWorkbenchNumber(Integer workbenchNumber) {
        return reparations.stream()
                .filter(reparation -> reparation.getWorkbench() != null)
                .filter(reparation -> Objects.equals(reparation.getWorkbench().getWorkbenchNumber(), workbenchNumber))
                .collect(Collectors.toList());
    }

    @Override
    public Collection<Reparation> findAll() {
        return new ArrayList<>(reparations);
    }

    @Override
    public Collection<Reparation> findActiveReparationsByWorkbenchNumber(Integer workbenchNumber) {
        return reparations.stream()
                .filter(reparation -> reparation.getWorkbench() != null)
                .filter(reparation -> Objects.equals(reparation.getWorkbench().getWorkbenchNumber(), workbenchNumber))
                .filter(reparation -> ReparationStatus.WAITING.equals(reparation.getStatus()) || ReparationStatus.IN_PROGRESS.equals(reparation.getStatus()))
                .collect(Collectors.toList());
    }

    @Override
    public void incrementSequenceNumber() {
        idSequence.incrementAndGet();
    }
}
