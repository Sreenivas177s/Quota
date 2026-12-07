package com.quota.backend.resource;

import com.quota.backend.common.api.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.ZoneId;
import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
public final class Resource extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @ToString.Include
    private Long id;

    @ToString.Include
    private String name;

    @Enumerated(EnumType.STRING)
    @ToString.Include
    private ResourceType type;

    @ToString.Include
    private ZoneId zoneID;

}