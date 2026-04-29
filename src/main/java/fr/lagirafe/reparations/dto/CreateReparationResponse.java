package fr.lagirafe.reparations.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateReparationResponse {
    private Integer id;
    private Integer assignedWorkbenchNumber;
    private Integer alreadyWaitingCustomers;
    private String repairerName;
    private boolean isLongWait;
}
