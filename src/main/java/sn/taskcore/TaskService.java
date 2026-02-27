package sn.taskcore;

import org.springframework.stereotype.Service;
import sn.taskcore.repository.TaskRepository;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    // 🔹 Création d’une nouvelle tâche
    public Task createTask(String title, String description) {
        Task task = new Task(title, description, TaskStatus.TODO);
        return repository.save(task);
    }

    // 🔹 Liste des tâches avec leurs statuts
    public List<Task> listTasks() {
        return repository.findAll();
    }

    // 🔹 Mise à jour du statut d’une tâche
    public Task updateStatus(Long id, TaskStatus newStatus) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task non trouvée avec id " + id));
        task.setStatus(newStatus);
        return repository.save(task);
    }

    // 🔹 Calcul du nombre de tâches terminées (status DONE)
    public long countCompletedTasks() {
        return repository.findAll().stream()
                .filter(task -> task.getStatus() == TaskStatus.DONE)
                .count();
    }






}
