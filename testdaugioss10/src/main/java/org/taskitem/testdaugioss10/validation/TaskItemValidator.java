package org.taskitem.testdaugioss10.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import org.taskitem.testdaugioss10.modal.TaskItem;

import java.time.LocalDate;
import java.util.List;

@Component
public class TaskItemValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return TaskItem.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        TaskItem task = (TaskItem) target;
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            errors.rejectValue("title", "", "Không được để trống");
        } else if (task.getTitle().length() < 5) {
            errors.rejectValue("title", "", "Tối thiểu 5 ký tự");
        }
        if (task.getDeadline() == null) {
            errors.rejectValue("deadline", "", "Phải nhập deadline");
        } else if (!task.getDeadline().isAfter(LocalDate.now())) {
            errors.rejectValue("deadline", "", "Phải là ngày tương lai");
        }
        List<String> valid = List.of("HIGH", "MEDIUM", "LOW");

        if (task.getPriority() == null ||
                !valid.contains(task.getPriority())) {

            errors.rejectValue(
                    "priority",
                    "",
                    "Chỉ HIGH / MEDIUM / LOW"
            );
        }
    }
}