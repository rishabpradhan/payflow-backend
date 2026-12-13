package com.infrastructure.entity;


import com.common_utils.AbstractEntity;
import com.domain.enums.Permissions;
import com.domain.enums.Roles;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "roles")
public class RolesDetails extends AbstractEntity {

    @Column(name = "name")
    @Enumerated(EnumType.STRING)
    private Roles name;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "roles_permission",
            joinColumns = @JoinColumn(name = "role_id")
    )
    @Enumerated(EnumType.STRING)
    private Set<Permissions> permissions;
}
