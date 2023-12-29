package fr.lagirafe.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorMessage {

    private HttpStatus status;
    private LocalDateTime date;
    private String message;

}
