package br.com.eutawan.ms_customer.mapper;

import br.com.eutawan.ms_customer.dto.PetDTO;
import br.com.eutawan.ms_customer.entity.Pet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

import java.util.Set;

@Mapper(componentModel = "spring")
@Component
public interface PetMapper {

    @Mapping(target = "specie", expression = "java(br.com.eutawan.ms_customer.enums.Species.fromString(dto.getSpecie()))")
    Set<Pet> dtoToEntity(Set<PetDTO> petsDTO);

    Set<PetDTO> entityToDto(Set<Pet> pets);
}
