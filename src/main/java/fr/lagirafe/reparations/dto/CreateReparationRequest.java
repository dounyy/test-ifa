package fr.lagirafe.reparations.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;


@Data
public class CreateReparationRequest {
    @NotNull
    private Integer customerNumber;
    @NotBlank
    private String deviceTypeCode;
    private String deviceTypeLabel;
}
