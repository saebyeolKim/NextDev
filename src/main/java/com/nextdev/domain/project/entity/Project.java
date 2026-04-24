package com.nextdev.domain.project.entity;

import com.nextdev.domain.common.entity.BaseEntity;
import com.nextdev.domain.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // 기본 생성자, 외부 생성 보호
@Entity
@Table(
    name = "projects",
    uniqueConstraints = {
            @UniqueConstraint(name = "uk_projects_project_uuid", columnNames = "project_uuid")
    }
)
public class Project extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id", nullable = false)
    private Long projectId;

    @Column(name = "project_uuid", nullable = false, updatable = false)
    private UUID projectUuid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_user_id", nullable = false)
    private User owner;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "visibility", nullable = false, length = 20)
    private ProjectVisibility visibility;

    @PrePersist
    private void prePersistProject() {
        if (projectUuid == null) {
            this.projectUuid = UUID.randomUUID();
        }
        if (visibility == null) {
            this.visibility = ProjectVisibility.PRIVATE;
        }
    }

}
