package edu.bbte.bibliospring.controller.mapper;

import edu.bbte.bibliospring.dto.in.UserInDto;
import edu.bbte.bibliospring.dto.out.UserOutDto;
import edu.bbte.bibliospring.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User userInDtoToUser(UserInDto userInDto);

    UserOutDto userToUserOutDto(User user);
}
