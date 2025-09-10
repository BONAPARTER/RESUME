// package org.asgardtime.rezume.service.rabbitMQ;

// import org.asgardtime.rezume.config.RabbitConfig;
// import org.asgardtime.rezume.dto.EmployeeDto;
// import org.springframework.amqp.rabbit.core.RabbitTemplate;
// import org.springframework.stereotype.Service;
// import lombok.AllArgsConstructor;

// @Service
// @AllArgsConstructor
// public class AmqpProducerService {
//     private final RabbitTemplate template;

//     public void sendMessage(EmployeeDto employee) {
//         template.convertAndSend(RabbitConfig.MAIL_QUEUE, employee);
//     }
// }
