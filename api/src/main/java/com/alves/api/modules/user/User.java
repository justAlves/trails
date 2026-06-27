package com.alves.api.modules.user;


import com.alves.api.shared.util.Ulid;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.DependsOn;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @Ulid
    @Column(updatable = false)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @PrePersist
    public void prePersist(){
        this.createdAt = LocalDateTime.now();
    }
}
