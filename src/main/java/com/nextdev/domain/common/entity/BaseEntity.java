package com.nextdev.domain.common.entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@MappedSuperclass // 이 필드들을 자식 Entity 들이 컬럼처럼 물려받음
@EntityListeners(AuditingEntityListener.class) // 이 Entity 가 저장/수정될 때 감시자가 자동으로 날짜를 넣게 함
public abstract class BaseEntity { // BaseEntity 는 독립적인 도메인 객체가 아니라 공통 필드를 제공하는 부모 클래스니까 abstract 로 설정

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private EntityStatus status;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        if (this.status == null) {
            this.status = EntityStatus.ACTIVE;
        }
    }
}
