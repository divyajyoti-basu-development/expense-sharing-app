package com.divyajyoti.security_app.entities;

import jakarta.persistence.*;
import lombok.Data;
import com.divyajyoti.security_app.utilities.RoleEnum;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Entity
@Table(
        name = "roles",
        uniqueConstraints = @UniqueConstraint(name = "uk_roles_name", columnNames = "name")
)
@Data
public class RoleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Example: ADMIN, USER, MANAGER
    @Column(nullable = false, length = 50)
    private RoleEnum name;

    @Column(name = "description")
    private String description;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "role_permissions",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    private Set<PermissionEntity> permissions;

    /**
     * Exposes:
     * - ROLE_{name}
     * - permission names
     */
    public Set<GrantedAuthority> getAuthorities() {
        return Stream.concat(
                Stream.of(new SimpleGrantedAuthority("ROLE_" + name)),
                permissions.stream()
                        .map(p -> new SimpleGrantedAuthority(p.getName()))
        ).collect(Collectors.toSet());
    }

}
