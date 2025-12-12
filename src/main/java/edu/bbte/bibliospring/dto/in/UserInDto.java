package edu.bbte.bibliospring.dto.in;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserInDto {
    @NotEmpty
    private String username;

    @NotEmpty
    private String password;
}
