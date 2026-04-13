package fr.lagirafe.reparations;

import fr.lagirafe.reparations.model.Reparation;
import fr.lagirafe.reparations.model.ReparationStatus;
import fr.lagirafe.reparations.service.ReparationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

import static fr.lagirafe.reparations.ReparationController.BASE_URI;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping(BASE_URI)
public class ReparationController {

    public static final String BASE_URI = "reparation";
    private static final String GET_ALL_REPARATIONS_URI = "";
    private static final String GET_ONE_REPARATION_URI = "/{reparationId}";

    @Autowired
    private ReparationService reparationService;

    @GetMapping(GET_ALL_REPARATIONS_URI)
    public ResponseEntity<?> getAllReparations() {
        Collection<Reparation> reparations = reparationService.fetchAllReparations();

        return ResponseEntity.status(OK).body(reparations);
    }

    @GetMapping(GET_ONE_REPARATION_URI)
    public ResponseEntity<?> getReparation(@PathVariable("reparationId") Integer reparationId) {
        Reparation reparation = reparationService.fetchReparation(reparationId);

        return ResponseEntity.status(OK).body(reparation);
    }

    @PostMapping("/update/{reparationId}")
    public ResponseEntity<?> updateReparation(
            @PathVariable("reparationId") Integer reparationId,
            @RequestParam("status") ReparationStatus newStatus
    ) {
        Reparation reparation = reparationService.fetchReparation(reparationId);
        reparationService.update(reparation, newStatus);

        return ResponseEntity.status(OK).build();
    }

}
