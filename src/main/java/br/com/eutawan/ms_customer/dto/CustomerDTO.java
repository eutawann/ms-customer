package br.com.eutawan.ms_customer.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;
import org.hibernate.validator.constraints.br.CPF;

import java.util.Set;

@Data
@Builder
public class CustomerDTO {

    @NotBlank(message = "Customer´s name cannot be null or empty.")
    @Size(min = 2, max = 60)
    private String name;

    @NotBlank(message = "Customer´s cpf cannot be null or empty.")
    @CPF(message = "CPF not valid")
    private String cpf;

    @Email(message = "email not valid")
    private String email;

    @Valid
    private ContactDTO contactDTO;

    private Set<PetDTO> petDTO;

    private boolean isActive;

}
