package br.com.eutawan.ms_customer.service;
import br.com.eutawan.ms_customer.constants.CustomerConstants;
import br.com.eutawan.ms_customer.dto.CustomerDTO;
import br.com.eutawan.ms_customer.dto.PetDTO;
import br.com.eutawan.ms_customer.entity.Customer;
import br.com.eutawan.ms_customer.entity.Pet;
import br.com.eutawan.ms_customer.exception.AlreadyExistsPetToCustomer;
import br.com.eutawan.ms_customer.mapper.ContactMapper;
import br.com.eutawan.ms_customer.mapper.CustomerMapper;
import br.com.eutawan.ms_customer.mapper.PetMapper;
import br.com.eutawan.ms_customer.repository.CustomerRepository;
import br.com.eutawan.ms_customer.repository.PetRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final PetMapper petMapper; // Adicione o PetMapper como dependência
    private final PetService petService;
    private final ContactMapper contactMapper;

    @Transactional
    public void save(CustomerDTO customerDTO) {
        Optional<Customer> existingCustomerOpt = customerRepository.findByCpf(customerDTO.getCpf());

        if (existingCustomerOpt.isEmpty()) {

            Customer newCustomer = customerMapper.dtoToEntity(customerDTO);
            customerRepository.save(newCustomer);

        } else {
            Customer customer = existingCustomerOpt.get();

            existsPetsToCustomer(customer, customerDTO.getPetDTO());
            Set<Pet> newPets = petMapper.dtoToEntity(customerDTO.getPetDTO());
            customer.getPets().addAll(newPets);

            customerRepository.save(customer);
            log.info("m=save, cpf={}, status=PETS_ADDED", customer.getCpf());
        }
    }

    public void existsPetsToCustomer(Customer customer, Set<PetDTO> pets) {
        if (verifyPetsOfCustomer(customer, pets)) {
            log.error("m = existsPetsToCustomer, exists pet to customer with cpf = {}", customer.getCpf());
            throw new AlreadyExistsPetToCustomer(CustomerConstants.CUSTOMER_MESSAGE_PET_EXISTS_400);
        }
    }

    private boolean verifyPetsOfCustomer(Customer customer, Set<PetDTO> pets) {
        if (pets == null || pets.isEmpty()) {
            return false;
        }
        var petsName = pets.stream().map(PetDTO::getName).collect(Collectors.toSet());
        return petService.existsPetFromCustomer(customer.getId(), petsName);
    }

    public Page<CustomerDTO> findAll(Pageable pageable) {
        var customers = customerRepository.findAll(pageable);

        return customers.map(
                c -> CustomerDTO.builder()
                        .name(c.getName())
                        .cpf(c.getCpf())
                        .email(c.getEmail())
                        .isActive(c.isActive())
                        .contactDTO(contactMapper.entityToDTO(c.getContact()))
                        .build()
        );
    }
}