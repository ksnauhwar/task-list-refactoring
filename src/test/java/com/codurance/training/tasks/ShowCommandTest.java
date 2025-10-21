package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.StringWriter;

public class ShowCommandTest extends TestCase {

    private Projects projects;
    private StringWriter writer;
    private ShowCommand showCommand;

    @Test
    public void testExecute_WithNoProjects_ShouldWriteNothing() throws Exception {
        projects = new Projects();
        writer = new StringWriter();
        showCommand = new ShowCommand(projects, writer);

        showCommand.execute("");
        assertEquals("", writer.toString());
    }

    @Test
    public void testExecute_WithSingleProjectNoTasks_ShouldWriteProjectNameOnly() throws Exception {
        projects = new Projects();
        writer = new StringWriter();
        showCommand = new ShowCommand(projects, writer);

        projects.addProject("Backend", null);
        showCommand.execute("");

        String expected = "Backend\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testExecute_WithSingleProjectWithTasks_ShouldWriteProjectAndTasks() throws Exception {
        projects = new Projects();
        writer = new StringWriter();
        showCommand = new ShowCommand(projects, writer);

        projects.addProject("Backend", null);
        Tasks tasks = projects.getTask("Backend");
        tasks.add(new Task(1, "Implement login", false));
        tasks.add(new Task(2, "Add tests", true));

        showCommand.execute("");

        String expected = "Backend\n" +
                "[ ] 1: Implement login\n" +
                "[x] 2: Add tests\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testExecute_WithMultipleProjects_ShouldWriteAllProjectsAndTasks() throws Exception {
        projects = new Projects();
        writer = new StringWriter();
        showCommand = new ShowCommand(projects, writer);

        projects.addProject("Backend", null);
        projects.addProject("Frontend", null);

        Tasks backendTasks = projects.getTask("Backend");
        backendTasks.add(new Task(1, "Implement login", false));

        Tasks frontendTasks = projects.getTask("Frontend");
        frontendTasks.add(new Task(2, "Design homepage", false));

        showCommand.execute("");

        String expected = "Backend\n" +
                "[ ] 1: Implement login\n" +
                "Frontend\n" +
                "[ ] 2: Design homepage\n";

        assertEquals(expected, writer.toString());
    }

}