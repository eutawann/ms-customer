package br.com.eutawan.ms_customer.entity;

import br.com.eutawan.ms_customer.enums.Species;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pet extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Species specie;

    @ManyToMany(mappedBy = "pets")
    private Set<Customer> customers;

}
