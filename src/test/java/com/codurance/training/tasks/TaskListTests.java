package com.codurance.training.tasks;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.StringWriter;
import static org.junit.jupiter.api.Assertions.*;

public class TaskListTests {
    private StringWriter writer;
    private TaskList taskList;

    @BeforeEach
    public void setUp() {
        writer = new StringWriter();
        taskList = new TaskList(writer);
    }

    @Test
    public void shouldAddProject() throws Exception {
        taskList.execute("add project ProjectA");
        taskList.execute("show");

        assertTrue(writer.toString().contains("ProjectA"));
    }

    @Test
    public void shouldAddTaskToProject() throws Exception {
        taskList.execute("add project ProjectA");
        taskList.execute("add task ProjectA Task1");
        taskList.execute("show");

        String output = writer.toString();
        assertTrue(output.contains("ProjectA"));
        assertTrue(output.contains("Task1"));
    }

    @Test
    public void shouldCheckTask() throws Exception {
        taskList.execute("add project ProjectA");
        taskList.execute("add task ProjectA Task2");
        taskList.execute("check 2");
        taskList.execute("show");

        assertFalse(writer.toString().contains("[x] 1: Task2"));
    }

    @Test
    public void shouldUncheckTask() throws Exception {
        taskList.execute("add project ProjectA");
        taskList.execute("add task ProjectA Task1");
        taskList.execute("check 1");
        taskList.execute("uncheck 1");
        taskList.execute("show");

        assertTrue(writer.toString().contains("[ ] 1: Task1"));
    }

    @Test
    public void shouldShowMultipleProjects() throws Exception {
        taskList.execute("add project ProjectA");
        taskList.execute("add project ProjectB");
        taskList.execute("add task ProjectA Task1");
        taskList.execute("add task ProjectB Task2");
        taskList.execute("show");

        String output = writer.toString();
        assertTrue(output.contains("ProjectA"));
        assertTrue(output.contains("ProjectB"));
        assertTrue(output.contains("Task1"));
        assertTrue(output.contains("Task2"));
    }

    @Test
    public void shouldThrowExceptionForUnknownCommand() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            taskList.execute("unknown command");
        });

        assertEquals("Unknown command: unknown", exception.getMessage());
    }

    @Test
    public void shouldThrowExceptionWhenAddingTaskToNonExistentProject() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            taskList.execute("add task NonExistent Task1");
        });

        assertEquals("Unknown project: NonExistent", exception.getMessage());
    }

    @Test
    public void shouldHandleMultipleTasksInSameProject() throws Exception {
        taskList.execute("add project ProjectA");
        taskList.execute("add task ProjectA Task1");
        taskList.execute("add task ProjectA Task2");
        taskList.execute("add task ProjectA Task3");
        taskList.execute("show");

        String output = writer.toString();
        assertTrue(output.contains("Task1"));
        assertTrue(output.contains("Task2"));
        assertTrue(output.contains("Task3"));
    }

    @Test
    public void shouldAssignIncrementalIds() throws Exception {
        taskList.execute("add project ProjectA");
        taskList.execute("add task ProjectA Task1");
        taskList.execute("add task ProjectA Task2");
        taskList.execute("show");

        String output = writer.toString();
        assertTrue(output.contains("1: Task1"));
        assertTrue(output.contains("2: Task2"));
    }

    @Test
    public void shouldShowEmptyProjectWithNoTasks() throws Exception {
        taskList.execute("add project EmptyProject");
        taskList.execute("show");

        assertTrue(writer.toString().contains("EmptyProject"));
    }

    @Test
    public void shouldCheckTaskInSecondProject() throws Exception {
        taskList.execute("add project ProjectA");
        taskList.execute("add project ProjectB");
        taskList.execute("add task ProjectA Task1");
        taskList.execute("add task ProjectB Task2");
        taskList.execute("check 2");
        taskList.execute("show");

        String output = writer.toString();
        assertTrue(output.contains("[ ] 1: Task1"));
        assertTrue(output.contains("[x] 2: Task2"));
    }

    @Test
    public void shouldHandleTaskDescriptionsWithSpaces() throws Exception {
        taskList.execute("add project ProjectA");
        taskList.execute("add task ProjectA This is a long task description");
        taskList.execute("show");

        assertTrue(writer.toString().contains("This is a long task description"));
    }
}