package org.asgardtime.rezume.request;

import org.asgardtime.rezume.model.Format;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RequestForFilesAndEmail {
    @Email
    @NotBlank
    @Schema(description = "Ввод почты, куда отправляется файл",
            defaultValue = "ilya.golovach1508@gmail.com",
            example = "gg23@gmail.com")
    String adressEmail = "ilya.golovach1508@gmail.com";

    @NotEmpty
    @Size(min = 3, max = 30)
    @Schema(defaultValue = "ПРАКТИКА")
    String subject = "ПРАКТИКА";

    @NotBlank
    @Size(min = 5, max = 100)
    @Schema(defaultValue = "Пора делать практику")
    String text = "Пора делать практику";


    @Schema(defaultValue = "DOCX")
    Format typeFile = Format.DOCX;
}
