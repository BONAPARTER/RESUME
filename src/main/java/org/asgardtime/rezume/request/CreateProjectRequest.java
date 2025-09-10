package org.asgardtime.rezume.request;

import org.asgardtime.rezume.model.Employee;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateProjectRequest {
     @NotBlank
     @Size(min = 5, max = 256)
     private String projectName;
     @NotBlank
     @Size(min = 5, max = 256)
     private String projectDescription;
     @NotBlank
     private Employee employee;
}
