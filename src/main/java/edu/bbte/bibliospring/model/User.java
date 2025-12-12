package edu.bbte.bibliospring.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "Users")
@Getter
@Setter
@ToString(callSuper = true)
public class User extends BaseEntity {
    @Column(nullable = false, unique = true, length = 25)
    private String username;
    @Column(nullable = false, length = 25)
    private String password;
}
