package com.divyajyoti.security_app.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(
        name = "permissions",
        uniqueConstraints = @UniqueConstraint(name = "uk_permissions_name", columnNames = "name")
)
@Data
public class PermissionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Examples:
    // USER_READ, USER_WRITE, ORDER_CREATE, ORDER_DELETE
    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 255)
    private String description;

}
