package com.pmns.Entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
@Entity
@Data   
@Table(name="tasks")
public class TaskEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private String assignedTo;
    public enum EntityStatus {
        SCHEDULED,
        COMPLETED,
        CANCELLED
    }
   @Enumerated(EnumType.STRING)
    private EntityStatus status;
    @PrePersist
    public void onCreate() {
        if (status == null) {
            status = EntityStatus.SCHEDULED;
        }
    }
}
