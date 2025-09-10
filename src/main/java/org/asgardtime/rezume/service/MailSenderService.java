package org.asgardtime.rezume.service;

import org.apache.poi.ss.usermodel.Sheet;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.asgardtime.rezume.dto.EmployeeDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MailSenderService {
    @Value("spring.mail.username")
    private String from;
    private final MailSender mailSender;
    private final JavaMailSender javaMailSender;
    private final String PATH = "D:\\";

    public void send(String to, String subject, String body) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(to);
        mailMessage.setSubject(subject);
        mailMessage.setText(body);
        mailMessage.setFrom(from);

        mailSender.send(mailMessage);
    }

    public String createXLSFile(EmployeeDto employee) {
        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("gg");

        Row row0 = sheet.createRow(0);
        row0.createCell(0).setCellValue("Resume");

        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("ILYTH");

    try {
        var path = PATH + employee.getFirstName() + ".xlsx";
        FileOutputStream fileOutputStream = new FileOutputStream(path);
        workbook.write(fileOutputStream);
        fileOutputStream.close();
        return path;
    } catch (IOException e) {
        throw new RuntimeException(e);
    }    
    }

    public String createDOCFile(EmployeeDto employee) {
        XWPFDocument doc = new XWPFDocument();
        XWPFParagraph titleParagraph = doc.createParagraph();
        titleParagraph.setAlignment(ParagraphAlignment.CENTER);
        
        XWPFRun titleRun = titleParagraph.createRun();

        titleRun.setText("My Resume:");
        titleRun.addBreak();
        titleRun.setText(employee.getFirstName() + " " + employee.getLastName());
        titleRun.setBold(true);
        titleRun.setFontFamily("Times New Roman");
        titleRun.setFontSize(14);
        titleRun.setColor("00ff00");
        titleRun.addBreak();

        try {
            var path = PATH + "wordDocument" + ".docx";
            FileOutputStream fileOutputStream = new FileOutputStream(path);
            doc.write(fileOutputStream);
            fileOutputStream.close();
            return path;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendWithAttachment(String to, String subject, String text, String path) {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper;
            try {
                helper = new MimeMessageHelper(mimeMessage, true);
                helper.setTo(to);
                helper.setSubject(subject);
                helper.setText(text);
                helper.setFrom(from);

                // Добавление вложений
                FileSystemResource file = new FileSystemResource(path);
                helper.addAttachment(file.getFilename(), file);

                javaMailSender.send(mimeMessage);
            } catch (MessagingException e) {
                throw new RuntimeException("Ошибка при отправке файла на почту");
            }
    }
}