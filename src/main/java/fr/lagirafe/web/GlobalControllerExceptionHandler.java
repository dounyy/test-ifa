package fr.lagirafe.web;

import fr.lagirafe.web.dto.ErrorMessage;
import fr.lagirafe.web.exception.BadRequestException;
import fr.lagirafe.web.exception.ConflictException;
import fr.lagirafe.web.exception.InternalServerErrorException;
import fr.lagirafe.web.exception.NotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalControllerExceptionHandler {

    @ExceptionHandler({BadRequestException.class, ServletRequestBindingException.class, TypeMismatchException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<?> badRequestException(Throwable exception, WebRequest webRequest) {
        return generateError(HttpStatus.BAD_REQUEST, exception);
    }

    @ExceptionHandler({NotFoundException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<?> notFoundException(Throwable exception, WebRequest webRequest) {
        return generateError(HttpStatus.NOT_FOUND, exception);
    }

    @ExceptionHandler({HttpRequestMethodNotSupportedException.class})
    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
    public ResponseEntity<?> methodNotAllowedException(Throwable exception, WebRequest webRequest) {
        return generateError(HttpStatus.METHOD_NOT_ALLOWED, exception);
    }

    @ExceptionHandler({ConflictException.class})
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<?> conflictException(Throwable exception, WebRequest webRequest) {
        return generateError(HttpStatus.CONFLICT, exception);
    }

    @ExceptionHandler({InternalServerErrorException.class, Throwable.class})
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<?> defaultException(Throwable exception, WebRequest webRequest) {
        return generateError(HttpStatus.INTERNAL_SERVER_ERROR, exception);
    }

    private ResponseEntity<?> generateError(HttpStatus status, Throwable exception) {
        log.error(exception.getMessage(), exception);

        String message = exception.getMessage() == null
                ? exception.getClass().getSimpleName()
                : exception.getClass().getSimpleName() + ": " + exception.getMessage();
        return ResponseEntity.status(status)
                .body(new ErrorMessage(status, LocalDateTime.now(), message));
    }
}
