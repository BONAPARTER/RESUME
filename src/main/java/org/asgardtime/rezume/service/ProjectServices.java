package org.asgardtime.rezume.service;

import java.util.List;
import org.asgardtime.rezume.RepositoriesAPI.ProjectRepository;
import org.asgardtime.rezume.dto.ProjectDto;
import org.asgardtime.rezume.mappers.ProjectMapper;
import org.asgardtime.rezume.model.Project;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProjectServices {
    @Autowired
    private final ProjectRepository repository;

    private final ProjectMapper mapper;
    
    public List<Project> getAllProjects() {
        return repository.findAll();
    }

    public ProjectDto getByIdProject(Long id) {
        Project project = repository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Project not found."));
        return mapper.toDto(project);
    }
}
