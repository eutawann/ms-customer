package br.com.eutawan.ms_customer.mapper;

import br.com.eutawan.ms_customer.dto.ContactDTO;
import br.com.eutawan.ms_customer.entity.Contact;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
@Component
public interface ContactMapper {

    Contact dtoToEntity(ContactDTO dto);

    ContactDTO entityToDTO(Contact contact);

}
