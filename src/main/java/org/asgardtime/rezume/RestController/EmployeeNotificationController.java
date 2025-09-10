package org.asgardtime.rezume.RestController;

import org.asgardtime.rezume.annotations.SimpleLog;
import org.asgardtime.rezume.dto.EmployeeDto;
import org.asgardtime.rezume.request.RequestForFilesAndEmail;
import org.asgardtime.rezume.service.EmployeeServices;
import org.asgardtime.rezume.service.MailSenderService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.asgardtime.rezume.model.Format;

@SimpleLog("SIMPLE LOG NEW ANNOTATION")
@RestController
@AllArgsConstructor
@RequestMapping("/mailSender")
public class EmployeeNotificationController {

    private final MailSenderService mailSender;
    private final EmployeeServices service;

    @PostMapping("/employee/{id}")
    public ResponseEntity<String> sendMessageInEmailWithRequest(@PathVariable("id") Long id,
                                                                @RequestBody @Valid RequestForFilesAndEmail request) {
        try {
            EmployeeDto employee = service.getEmployeeById(id);
            Format format = request.getTypeFile();
            String path = null;

            switch (format) {
                case DOCX:  {
                    path = mailSender.createDOCFile(employee);
                    break;
                }
                case XLS: {
                    path = mailSender.createXLSFile(employee);
                    break;
                }
            };

            if (path == null) {
                return ResponseEntity.badRequest().build();
            }
            
            mailSender.sendWithAttachment(request.getAdressEmail(), request.getSubject(), request.getText(), path);
            return ResponseEntity.ok("Сообщение отправилось успешно");
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        } 
    }

    // @PostMapping("/{id}/rabbit-email")
    // public ResponseEntity<String> sendMessageToRabbit(@PathVariable("id") Long id) {
    //     try {
    //         EmployeeDto employee = service.getEmployeeById(id);
    //         amqpProducerService.sendMessage(employee);
    //         return ResponseEntity.ok("Сообщение отправлено в очередь RabbitMQ");
    //     } catch (EntityNotFoundException e) {
    //         return ResponseEntity.notFound().build();
    //     }
    // }
}
