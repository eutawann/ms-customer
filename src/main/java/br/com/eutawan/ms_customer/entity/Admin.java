package br.com.eutawan.ms_customer.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter

public class Admin extends Person {

    @Column(unique = true)
    private String employeeCode;

}
