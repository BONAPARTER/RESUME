package org.asgardtime.rezume.mappers;

import java.util.List;
import org.asgardtime.rezume.dto.ProjectDto;
import org.asgardtime.rezume.model.Project;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    ProjectDto toDto(Project project);
    List<ProjectDto> toDto(List<Project> projects);
}