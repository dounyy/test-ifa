package fr.lagirafe.workbenches.mapper;

import fr.lagirafe.workbenches.dto.OpenWorkbenchRequest;
import fr.lagirafe.workbenches.model.Workbench;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public abstract class WorkbenchMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "OPEN")
    public abstract Workbench convertOpenWorkbenchRequestToWorkbenchModel(OpenWorkbenchRequest openWorkbenchRequest);

}
