package ru.example.taskservice.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "name", nullable = false, length = 250)
    String name;

    @Column(name = "email", nullable = false, unique = true, length = 254)
    String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

}
