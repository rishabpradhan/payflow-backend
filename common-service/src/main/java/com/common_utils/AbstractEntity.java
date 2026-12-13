package com.common_utils;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;

import java.time.LocalDateTime;
import java.time.ZoneId;

@MappedSuperclass
@Getter
@Setter
public class AbstractEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "created_by", updatable = false)
    @CreatedBy
    private String createdBy;

    @Column(name = "last_modified_at")
    private LocalDateTime lastModifiedAt;


    @Column(name = "last_modified_by", updatable = false)
    private String lastModifiedBy;

    @PreUpdate
    void onUpdate(){
        this.lastModifiedAt = LocalDateTime.now(ZoneId.of("Asia/kathmandu"));
    }

    @PrePersist
    void onCreate(){
        this.createdAt = LocalDateTime.now(ZoneId.of("Asia/Kathmandu"));
    }
}
