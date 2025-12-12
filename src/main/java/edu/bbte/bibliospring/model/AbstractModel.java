package edu.bbte.bibliospring.model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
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
        ensureUid();
        return uid;
    }

    private void ensureUid() {
        if (uid == null) {
            uid = UUID.randomUUID().toString();
        }
    }

    @PrePersist
    public void prePersist() {
        ensureUid();
    }
}
