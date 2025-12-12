package edu.bbte.bibliospring.model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.EqualsAndHashCode;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@MappedSuperclass
@EqualsAndHashCode
@Setter
@ToString
public class AbstractModel {
    @Column(nullable = false, length = 36, unique = true)
    private String uid;

    public String getUid() {
        if (uid == null) {
            uid = UUID.randomUUID().toString();
        }
        return uid;
    }
}
