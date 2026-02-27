package sn.taskcore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.taskcore.Task; // ou sn.taskcore.model.Task si tu as mis Task dans model

public interface TaskRepository extends JpaRepository<Task, Long> {
    // Pas besoin de code ici, JpaRepository fournit save(), findAll(), etc.
}