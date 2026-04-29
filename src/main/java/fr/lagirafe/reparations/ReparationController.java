package fr.lagirafe.reparations;

import fr.lagirafe.reparations.dto.CreateReparationRequest;
import fr.lagirafe.reparations.dto.CreateReparationResponse;
import fr.lagirafe.reparations.model.Reparation;
import fr.lagirafe.reparations.service.ReparationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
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

    @PostMapping()
    public ResponseEntity<CreateReparationResponse> createReparation(@RequestBody @Valid CreateReparationRequest reparationRequest) {
        CreateReparationResponse reparation = reparationService.createReparation(reparationRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(reparation);
    }

}
