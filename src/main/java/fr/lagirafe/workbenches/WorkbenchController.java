package fr.lagirafe.workbenches;

import fr.lagirafe.reparations.model.Reparation;
import fr.lagirafe.workbenches.dto.OpenWorkbenchRequest;
import fr.lagirafe.workbenches.model.Workbench;
import fr.lagirafe.workbenches.service.WorkbenchService;
import fr.lagirafe.workbenches.service.WorkbenchServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

import static fr.lagirafe.workbenches.WorkbenchController.*;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping(BASE_URI)
public class WorkbenchController {

    public static final String BASE_URI = "workbench";
    public static final String GET_ALL_WORKBENCHES_URI = "";
    public static final String GET_ONE_WORKBENCH_URI = "/{workbenchId}";
    public static final String OPEN_WORKBENCH_URI = "";
    public static final String CLOSE_WORKBENCH_URI = "/{workbenchId}";

    @Autowired
    private WorkbenchService workbenchService;

    @GetMapping(GET_ALL_WORKBENCHES_URI)
    public ResponseEntity<?> getAllWorkbenches() {
        Collection<Workbench> workbenches = workbenchService.fetchAllWorkbenches();

        return ResponseEntity.status(OK).body(workbenches);
    }

    @GetMapping(GET_ONE_WORKBENCH_URI)
    public ResponseEntity<?> getWorkbench(@PathVariable("workbenchId") Integer workbenchId) {
        Workbench workbenches = workbenchService.fetchWorkbench(workbenchId);

        return ResponseEntity.status(OK).body(workbenches);
    }

    @PostMapping(OPEN_WORKBENCH_URI)
    public ResponseEntity<?> openWorkbench(@RequestBody OpenWorkbenchRequest request) {
        workbenchService.openWorkbench(request);

        return ResponseEntity.status(OK).build();
    }

    @PatchMapping(CLOSE_WORKBENCH_URI)
    public ResponseEntity<?> closeWorkbench(
            @PathVariable("workbenchId") Integer workbenchId
    ) {
        workbenchService.closeWorkbench(workbenchId);

        return ResponseEntity.status(OK).build();
    }
}
