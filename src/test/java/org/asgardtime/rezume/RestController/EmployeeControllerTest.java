package org.asgardtime.rezume.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import java.util.List;
import org.asgardtime.rezume.RepositoriesAPI.EmployeeRepository;
import org.asgardtime.rezume.dto.EmployeeDto;
import org.asgardtime.rezume.mappers.EmployeeMapper;
import org.asgardtime.rezume.service.EmployeeServices;
import org.asgardtime.rezume.service.MailSenderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {
    private static final EmployeeDto employee1 = EmployeeDto.builder()
    .firstName("Ilya")
    .lastName("Golovach")
    .email("ilya.golovach1508@mail.ru")
    .image("/images/back.png")
    .build();

    private static final EmployeeDto employee2 = EmployeeDto.builder()
    .firstName("Kirill")
    .lastName("Golovach")
    .email("kirill.golovach1508@mail.ru")
    .image("/images/back.png")
    .build();

    private static final List<EmployeeDto> list = List.of(employee1, employee2);

    @MockitoBean
    private EmployeeServices service;

    @MockitoBean
    private MailSenderService mailSenderService;

    @MockitoBean
    private EmployeeRepository repository;

    @MockitoBean
    private EmployeeMapper mapper;

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        Mockito.when(service.getAllEmployees()).thenReturn(list);
    }

    @Test
    public void getAllEmployees() throws Exception {
        mockMvc.perform(get("/employees")).andExpect(status().isOk());
    }
}
