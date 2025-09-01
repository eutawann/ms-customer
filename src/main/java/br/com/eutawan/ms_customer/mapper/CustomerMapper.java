package br.com.eutawan.ms_customer.mapper;

import br.com.eutawan.ms_customer.dto.CustomerDTO;
import br.com.eutawan.ms_customer.entity.Customer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CustomerMapper {

    private final PetMapper petMapper;
    private final ContactMapper contactMapper;

    public Customer dtoToEntity(CustomerDTO customerDTO) {

        var customer = new Customer();
        customer.setCpf(customerDTO.getCpf());
        customer.setEmail(customerDTO.getEmail());
        customer.setName(customerDTO.getName());
        customer.setActive(true);
        customer.setContact(contactMapper.dtoToEntity(customerDTO.getContactDTO()));
        customer.setPets(petMapper.dtoToEntity(customerDTO.getPetDTO()));

        return customer;
    }

}
