package org.taskitem.testdaugioss10.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.taskitem.testdaugioss10.modal.TaskItem;
import org.taskitem.testdaugioss10.validation.TaskItemValidator;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private static final List<TaskItem> taskList = new ArrayList<>();
    private static int nextId = 3;
    private final TaskItemValidator validator;
    static {
        if (taskList.isEmpty()) {
            taskList.add(new TaskItem("1", "Learn Spring Boot", LocalDate.now().plusDays(2), "HIGH"));
            taskList.add(new TaskItem("2", "Build Todo App", LocalDate.now().plusDays(5), "MEDIUM"));
        }
    }

    public TaskController(TaskItemValidator validator) {
        this.validator = validator;
    }

    @InitBinder("taskItem")
    protected void initBinder(WebDataBinder binder) {
        binder.addValidators(validator);
    }

    @GetMapping
    public String showList(Model model) {
        model.addAttribute("tasks", taskList);
        if (!model.containsAttribute("taskItem")) {
            model.addAttribute("taskItem", new TaskItem());
        }
        return "task-list";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("taskItem") TaskItem taskItem,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            model.addAttribute("tasks", taskList);
            model.addAttribute("openModal", true);
            return "task-list";
        }
        taskItem.setId(String.valueOf(nextId++));

        taskList.add(taskItem);
        return "redirect:/tasks";
    }
}