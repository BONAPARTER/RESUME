package org.asgardtime.rezume.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import java.util.List;
import org.asgardtime.rezume.RepositoriesAPI.EmployeeRepository;
import org.asgardtime.rezume.dto.EmployeeDto;
import org.asgardtime.rezume.mappers.EmployeeMapper;
import org.asgardtime.rezume.model.Employee;
import org.asgardtime.rezume.model.EnglishLevel;
import org.asgardtime.rezume.request.CreateEmployeeRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
public class EmployeeServicesTest {
    @Mock
    private EmployeeRepository repository;
    
    @Mock
    private EmployeeMapper mapper;
    private final CreateEmployeeRequest request = CreateEmployeeRequest.builder()
    .firstName("Ilya")
    .lastName("Golovach")
    .email("ilya.golovach1508@mail.ru")
    .number("+375295067831")
    .nickTelegram("@crashERI")
    .image("/images/back.png")
    .english_level(EnglishLevel.A1)
    .build();

    private final Employee employee = Employee.builder()
    .firstName("Ilya")
    .id(1L)
    .lastName("Golovach")
    .email("ilya.golovach1508@mail.ru")
    .number("+375295067831")
    .nickTelegram("@crashERI")
    .image("/images/back.png")
    .englishLevels(EnglishLevel.A1)
    .build();

    private final EmployeeDto DTO = EmployeeDto.builder()
    .firstName("Ilya")
    .lastName("Golovach")
    .email("ilya.golovach1508@mail.ru")
    .image("/images/back.png")
    .build();
    
    private final List<Employee> employees = List.of(employee);
    private final List<EmployeeDto> dto = List.of(DTO);

    @InjectMocks
    private EmployeeServices service;
    
    @Test
    public void testGetAllEmployees() {
        Mockito.when(repository.findAll()).thenReturn(employees);
        Mockito.when(mapper.toDto(employees)).thenReturn(dto);
        var result = service.getAllEmployees();
        assertEquals(dto, result);
    }

    @Test
    public void testCreateEmployee() {
        Mockito.when(repository.save(any())).thenReturn(employee);
        Mockito.when(mapper.toDto(employee)).thenReturn(DTO);
        var result = service.createEmployee(request);
        assertEquals(DTO, result);
    }
}
