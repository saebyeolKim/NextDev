package com.nextdev.domain.task.entity;

import com.nextdev.domain.common.entity.BaseEntity;
import com.nextdev.domain.project.entity.Project;
import com.nextdev.domain.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(
    name = "tasks",
    uniqueConstraints = {
            @UniqueConstraint(name = "uk_tasks_task_uuid", columnNames = "task_uuid")
    }
)
public class Task extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "task_id", nullable = false)
    private Long taskId;

    @Column(name = "task_uuid", nullable = false, updatable = false)
    private UUID taskUuid;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) // optional : Task 는 반드시 Project 에 속하기 때문에 넣어줌
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignee_user_id", nullable = false)
    private User assigneeUserId;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "description", length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "task_status", nullable = false, length = 20)
    private TaskStatus taskStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false, length = 20)
    private TaskPriority priority;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(name = "display_order")
    private Integer displayOrder;

    @PrePersist
    public void prePersistTask() {
        if (taskUuid == null) {
            this.taskUuid = UUID.randomUUID();
        }
        if (taskStatus == null) {
            this.taskStatus = TaskStatus.TODO;
        }
    }
}
