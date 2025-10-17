package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TasksTest extends TestCase {

    @Test
    public void testFormatProject_withSingleProjectAndSingleTask() throws Exception {
        Map<String, List<Task>> projects = new LinkedHashMap<>();
        projects.put("ProjectA", List.of(new Task(1, "Do something", false)));

        StringWriter writer = new StringWriter();
        Tasks tasks = new Tasks();
        tasks.formatProject(projects, writer);

        String expected = "ProjectA\n[ ] 1: Do something\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testFormatProject_withMultipleTasks() throws Exception {
        Map<String, List<Task>> projects = new LinkedHashMap<>();
        List<Task> taskList = Arrays.asList(
                new Task(1, "First task", false),
                new Task(2, "Second task", true)
        );
        projects.put("Work", taskList);

        StringWriter writer = new StringWriter();
        Tasks tasks = new Tasks();
        tasks.formatProject(projects, writer);

        String expected = "Work\n[ ] 1: First task\n[x] 2: Second task\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testFormatProject_withMultipleProjects() throws Exception {
        Map<String, List<Task>> projects = new LinkedHashMap<>();
        projects.put("Home", List.of(new Task(1, "Clean room", false)));
        projects.put("Work", List.of(new Task(2, "Write code", true)));

        StringWriter writer = new StringWriter();
        Tasks tasks = new Tasks();
        tasks.formatProject(projects, writer);

        String expected = "Home\n[ ] 1: Clean room\nWork\n[x] 2: Write code\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testFormatProject_withEmptyProjectList() throws Exception {
        Map<String, List<Task>> projects = new LinkedHashMap<>();

        StringWriter writer = new StringWriter();
        Tasks tasks = new Tasks();
        tasks.formatProject(projects, writer);

        String expected = "";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testFormat_withTaskListOnly() throws Exception {
        Tasks tasks = new Tasks();
        tasks.add(new Task(1, "Read a book", false));
        tasks.add(new Task(2, "Write a test", true));

        StringWriter writer = new StringWriter();
        tasks.format(writer);

        String expected = "[ ] 1: Read a book\n[x] 2: Write a test\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testFormat_withEmptyTasks() throws Exception {
        Tasks tasks = new Tasks();

        StringWriter writer = new StringWriter();
        tasks.format(writer);

        String expected = "";
        assertEquals(expected, writer.toString());
    }
}