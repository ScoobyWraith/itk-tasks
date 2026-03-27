package itk.academy.tasks.entity;

import itk.academy.tasks.dto.AssignerDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tasks")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Task {
    @Id
    @Column(name = "task_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    @NotBlank
    @Size(max = 255)
    @Column(name = "name", nullable = false)
    String name;

    @ManyToOne
    @JoinColumn(name = "assigner_id")
    User assigner;

    @NotBlank
    @Size(max = 500)
    @Column(name = "description", nullable = false)
    String description;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    Status status = Status.NEW;

    public enum Status {
        NEW,
        IN_PROGRESS,
        REVIEW,
        QA,
        MERGE,
        DONE
    }
}
