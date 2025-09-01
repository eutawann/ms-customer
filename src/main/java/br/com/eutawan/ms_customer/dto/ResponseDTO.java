package br.com.eutawan.ms_customer.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseDTO {

    private String message;

    private String statusHttp;

}
