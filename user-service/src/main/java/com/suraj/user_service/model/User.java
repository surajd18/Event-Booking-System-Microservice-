package com.suraj.user_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    String id;
    String name;
    @Column(unique = true,nullable = false)
    String email;
    String password;
}
