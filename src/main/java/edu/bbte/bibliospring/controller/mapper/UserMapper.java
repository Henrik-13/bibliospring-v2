package edu.bbte.bibliospring.controller.mapper;

import edu.bbte.bibliospring.dto.in.UserInDto;
import edu.bbte.bibliospring.dto.out.UserOutDto;
import edu.bbte.bibliospring.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "uid", ignore = true)
    @Mapping(target = "id", ignore = true)
    User userInDtoToUser(UserInDto userInDto);

    UserOutDto userToUserOutDto(User user);
}
