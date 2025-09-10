package org.asgardtime.rezume.RestController;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import javax.sql.DataSource;
import org.asgardtime.rezume.annotations.RandomEmployeeDto;
import org.asgardtime.rezume.dto.EmployeeDto;
import org.asgardtime.rezume.service.EmployeeServices;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
public class EmployeeControllerContainerTest {
    @Container
    static PostgreSQLContainer<?> postgreSQLContainer = new PostgreSQLContainer<>("postgres:15");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DataSource dataSource;


    @Autowired
    EmployeeServices service;

    @RandomEmployeeDto  
    private static EmployeeDto employee1;

    @RandomEmployeeDto
    private static EmployeeDto employee2;

    @RandomEmployeeDto
    private static EmployeeDto employee3;

    private static List<EmployeeDto> list;

    @BeforeEach
    void checkConnection() {
        try(Connection conn = dataSource.getConnection()) {
            assertTrue(conn.isValid(2));
        } catch (SQLException e) {
            fail("Database connection failed: " + e.getMessage());
        }
    }

    @BeforeEach
    void setUp() throws IllegalAccessException {
        service.deleteAll();
        list = List.of(employee1, employee2, employee3);
        service.saveAll(list);
     }

    @Test
    void getAllEmployees()throws Exception {
        mockMvc.perform(get("/employees")).andExpectAll(
            status().isOk(),
            content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON),
            content().json(new ObjectMapper().writeValueAsString(list))
            );
    }
}
