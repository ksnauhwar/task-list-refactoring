package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.StringWriter;
import java.util.LinkedHashMap;
import java.util.Map;

public class ProjectsTest extends TestCase {
    private Projects project;

    @Test
    public void testAddProject_ShouldCreateNewProjectEntry() {
        project = new Projects();
        project.addProject("Backend", new java.util.ArrayList<>());

        assertNotNull("Project should be created", project.getTask("Backend"));
        assertTrue("Projects map should contain 'Backend'", project.getAll().containsKey("Backend"));
    }

    @Test
    public void testGetTask_ShouldReturnTasksObject() {
        project = new Projects();
        project.addProject("Frontend", new java.util.ArrayList<>());

        Tasks tasks = project.getTask("Frontend");

        assertNotNull("Should return non-null Tasks object for valid project", tasks);
        assertEquals("New project should have 0 tasks initially", 0, tasks.size());
    }

    @Test
    public void testGetAll_ShouldReturnAllProjects() {
        project = new Projects();
        project.addProject("ProjectA", new java.util.ArrayList<>());
        project.addProject("ProjectB", new java.util.ArrayList<>());

        Map<String, Tasks> all = project.getAll();

        assertEquals("Should contain both added projects", 2, all.size());
        assertTrue(all.containsKey("ProjectA"));
        assertTrue(all.containsKey("ProjectB"));
    }

    @Test
    public void testFormatProjects_ShouldWriteFormattedOutput() throws Exception {
        project = new Projects();
        project.addProject("UI", new java.util.ArrayList<>());
        Tasks uiTasks = project.getTask("UI");
        uiTasks.add(new Task(1, "Build login screen", false));
        uiTasks.add(new Task(2, "Add validation", true));

        StringWriter writer = new StringWriter();

        project.formatProjects(writer);
        String output = writer.toString().trim();

        assertTrue("Output should contain project name", output.contains("UI"));
        assertTrue("Output should contain first task", output.contains("1: Build login screen"));
        assertTrue("Output should contain second task", output.contains("2: Add validation"));
    }

    @Test
    public void testGetTaskForUnknownProject_ShouldReturnNull() {
        project = new Projects();
        assertNull("Should return null for unknown project", project.getTask("NonExistent"));
    }
}