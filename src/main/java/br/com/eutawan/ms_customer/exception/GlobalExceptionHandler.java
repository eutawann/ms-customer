package br.com.eutawan.ms_customer.exception;

import br.com.eutawan.ms_customer.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AlreadyExistsPetToCustomer.class)
    public ResponseEntity<ErrorResponseDTO> handleExistsPetToCustomer(AlreadyExistsPetToCustomer ex, WebRequest rq) {
        var errorResponseDTO = ErrorResponseDTO.builder()
                .uriPath(rq.getDescription(false))
                .errorMessage(ex.getMessage())
                .httpErrorStatus(HttpStatus.BAD_REQUEST.value())
                .timestamp(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(errorResponseDTO, HttpStatus.BAD_REQUEST);
    }

}
