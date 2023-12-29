package fr.lagirafe.workbenches.model;

import lombok.Data;

import java.util.Collection;

@Data
public class Workbench {

    private Integer id;
    private Integer workbenchNumber;
    private WorkbenchStatus status;
    private String repairerName;
    private Collection<String> deviceTypeCodes;

}
