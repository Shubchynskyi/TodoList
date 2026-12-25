package com.example.todolist.service;

import com.example.todolist.dao.TaskDAO;
import com.example.todolist.entity.Status;
import com.example.todolist.entity.Task;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Returns the public demo to its initial tasks on a schedule.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DemoDataResetService {

    private final TaskDAO taskDAO;

    @Scheduled(cron = "${todo.demo-reset.cron}")
    @Transactional
    public void resetToInitialTasks() {
        taskDAO.deleteAllInBatch();
        List<Task> tasks = taskDAO.saveAll(initialTasks());
        log.info("Demo data was reset to {} initial tasks", tasks.size());
    }

    /**
     * The same tasks as in db/changelog/2023/06/10-02-test-data.xml.
     */
    private static List<Task> initialTasks() {
        return List.of(
                newTask("Buy groceries", Status.IN_PROGRESS),
                newTask("Pay bills", Status.DONE),
                newTask("Schedule a doctor's appointment", Status.PAUSED),
                newTask("Clean the house", Status.IN_PROGRESS),
                newTask("Go for a run", Status.DONE),
                newTask("Finish work presentation", Status.PAUSED),
                newTask("Call a friend", Status.IN_PROGRESS),
                newTask("Read a book", Status.DONE),
                newTask("Organize files", Status.PAUSED),
                newTask("Cook dinner", Status.IN_PROGRESS),
                newTask("Write a blog post", Status.DONE),
                newTask("Do laundry", Status.PAUSED),
                newTask("Plan a vacation", Status.IN_PROGRESS),
                newTask("Fix a leaky faucet", Status.DONE),
                newTask("Attend a meeting", Status.PAUSED),
                newTask("Learn a new language", Status.IN_PROGRESS),
                newTask("Take the dog for a walk", Status.DONE),
                newTask("Start a new project", Status.PAUSED),
                newTask("Volunteer at a local charity", Status.IN_PROGRESS),
                newTask("Research a new topic", Status.DONE),
                newTask("Attend a yoga class", Status.PAUSED),
                newTask("Update resume", Status.IN_PROGRESS),
                newTask("Paint a picture", Status.DONE),
                newTask("Practice a musical instrument", Status.PAUSED),
                newTask("Relax and unwind", Status.IN_PROGRESS)
        );
    }

    private static Task newTask(String description, Status status) {
        return Task.builder().description(description).status(status).build();
    }
}
