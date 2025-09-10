package org.asgardtime.rezume.RestController;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import java.util.List;
import org.asgardtime.rezume.model.Project;
import org.asgardtime.rezume.service.ProjectServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequiredArgsConstructor
@RequestMapping("/projects")
public class ProjectController {
    private final ProjectServices service;

   @GetMapping()
   public ResponseEntity<List<Project>> getAllProjects() {
    try {
        List<Project> projects = service.getAllProjects();
        return ResponseEntity.ok(projects);
    } catch (EntityNotFoundException e) {
        return ResponseEntity.notFound().build();
    }  
   }
}