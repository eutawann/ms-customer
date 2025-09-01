package br.com.eutawan.ms_customer.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ErrorResponseDTO {

    private String uriPath;

    private LocalDateTime timestamp;

    private String errorMessage;

    private Integer httpErrorStatus;

}
