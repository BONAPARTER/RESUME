package org.asgardtime.rezume.RestController;

import java.net.URI;
import java.util.List;

import org.asgardtime.rezume.model.Employee;
import org.asgardtime.rezume.model.Format;
import org.asgardtime.rezume.RepositoriesAPI.EmployeeRepository;
import org.asgardtime.rezume.dto.EmployeeDto;
import org.asgardtime.rezume.mappers.EmployeeMapper;
import org.asgardtime.rezume.request.CreateEmployeeRequest;
import org.asgardtime.rezume.service.EmployeeServices;
import org.asgardtime.rezume.service.MailSenderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@AllArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeServices service;
    private final MailSenderService mailSender;
    private final EmployeeRepository repository;
    public final String RESP = "All it's ok";
    private final EmployeeMapper mapper;
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long id) {
        try {
            EmployeeDto employee = service.getEmployeeById(id);

            return ResponseEntity.ok(employee);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        System.out.println("*****getAll*******");
        try {
            List<EmployeeDto> employees = service.getAllEmployees();
            return ResponseEntity.ok(employees);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<EmployeeDto> createEntity (
        @RequestBody CreateEmployeeRequest request) {
        try {
            EmployeeDto createdEmployee = service.createEmployee(request);
            Employee fullDataAboutCreatedEmployee = mapper.toEntity(createdEmployee);

            URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(fullDataAboutCreatedEmployee.getId())
                .toUri();
            return ResponseEntity.created(location).body(createdEmployee);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("{id}/hello")
    public void helloFromEmployee(@RequestParam("id") Long id) {
        var employee = repository.findById(id).orElseThrow();
        mailSender.send(
            "kozlovskijkirill129@gmail.com",
            "Hello from Employee",
            "Hello, I kiss you :), from " + employee.getFirstName()
        );
    }
    
    @GetMapping("/xls")
    public ResponseEntity<String> createFileXls() {
        try {
            mailSender.createXLSFile(service.getEmployeeById(2L));
            return ResponseEntity.ok().body(RESP);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        } 
    }
    
    @GetMapping("/docx")
    public ResponseEntity<String> createFileDocx() {
        try {
            mailSender.createDOCFile(service.getEmployeeById(3L));
            return ResponseEntity.ok().body("Created docx file");
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/postMessageWithFile")
    public ResponseEntity<String> sendMessageWithFile() {
        try {
            var path = mailSender.createDOCFile(service.getEmployeeById(3L));
            mailSender.sendWithAttachment("kozlovskijkirill129@gmail.com", "ILYTHFile", "Лови мой файл, и давайка пытайся вникнуть в работу", path);
            return ResponseEntity.ok("Файл отправлен по указанному адресу электронной почты");
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * @param id
     * @param format
     */
    @GetMapping("/gg/{id}")
    public ResponseEntity<String> testRequest(@PathVariable("id") Long id, @RequestParam("format") String format) {
        EmployeeDto employee = service.getEmployeeById(id);
        if (format.equals(Format.DOCX)) {
            mailSender.createDOCFile(employee);
            return ResponseEntity.ok("Создан DOCX файл");
        } else if (format.equals(Format.XLS)) {
            mailSender.createXLSFile(employee);
            return ResponseEntity.ok("Создан XLS файл");
        } else {
            return ResponseEntity.badRequest().build();
        }
    }
}