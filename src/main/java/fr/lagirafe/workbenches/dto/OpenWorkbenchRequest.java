package fr.lagirafe.workbenches.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Collection;

@Data
public class OpenWorkbenchRequest {

    @NotNull
    private Integer workbenchNumber;
    @NotBlank
    private String repairerName;
    @NotNull
    @NotEmpty
    private Collection<String> deviceTypeCodes;

}
