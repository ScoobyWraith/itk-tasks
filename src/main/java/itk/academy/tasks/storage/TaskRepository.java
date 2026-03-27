package itk.academy.tasks.storage;

import itk.academy.tasks.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Set;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    @Query("SELECT t FROM Task t WHERE " +
            "(:assigners IS NULL OR t.assigner.id IN :assigners) AND " +
            "(:statuses IS NULL OR t.status IN :statuses)")
    Page<Task> filterTasks(@Param("assigners") Set<Integer> assigners,
                           @Param("statuses") Set<Task.Status> statuses,
                           Pageable pageable);
}
