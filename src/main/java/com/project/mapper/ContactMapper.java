package com.project.mapper;

import com.project.dto.ContactsDTO;
import com.project.model.Contacts;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ContactMapper {

    ContactMapper INSTANCE = Mappers.getMapper(ContactMapper.class);

    ContactsDTO contactToContactDTO(Contacts contact);

    Contacts contactDTOToContact(ContactsDTO contactDTO);
}
