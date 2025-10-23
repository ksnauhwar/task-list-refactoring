package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringWriter;

public class UncheckCommandTest extends TestCase {
    private Projects projects;
    private UncheckCommand uncheckCommand;

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    @Test
    public void testExecute_ShouldMarkTaskAsUndone() {
        System.setOut(new PrintStream(outputStream));
        projects = new Projects();
        uncheckCommand = new UncheckCommand(projects);

        // Create project and add some tasks
        projects.addProject("Office", new Tasks());
        Tasks officeTasks = projects.getTask("Office");
        officeTasks.add(new Task(1, "Prepare report", true));
        officeTasks.add(new Task(2, "Pay bills", true));
        // Before uncheck, both are done
        assertTrue(projects.getTask("Office").get(0).isDone());
        assertTrue(projects.getTask("Office").get(1).isDone());

        uncheckCommand.execute("1");

        // Task 1 should now be undone
        assertFalse("Task 1 should be marked as undone.", projects.getTask("Office").get(0).isDone());
        // Task 2 remains done
        assertTrue("Task 2 should remain done.", projects.getTask("Office").get(1).isDone());
    }

    @Test
    public void testExecute_ShouldDoNothingForUnknownTaskId() {
        System.setOut(new PrintStream(outputStream));
        projects = new Projects();
        uncheckCommand = new UncheckCommand(projects);

        // Create project and add some tasks
        projects.addProject("Office", new Tasks());
        Tasks officeTasks = projects.getTask("Office");
        officeTasks.add(new Task(1, "Prepare report", true));
        officeTasks.add(new Task(2, "Pay bills", true));
        uncheckCommand.execute("99"); // ID not found

        String output = outputStream.toString().trim();
        assertTrue(output.contains("Could not find a task with an ID of 99"));

        // Ensure nothing changes
        assertTrue(projects.getTask("Office").get(0).isDone());
        assertTrue(projects.getTask("Office").get(1).isDone());
    }

    @Test
    public void testExecute_ShouldHandleMultipleUncheckCallsGracefully() {
        System.setOut(new PrintStream(outputStream));
        projects = new Projects();
        uncheckCommand = new UncheckCommand(projects);

        // Create project and add some tasks
        projects.addProject("Office", new Tasks());
        Tasks officeTasks = projects.getTask("Office");
        officeTasks.add(new Task(1, "Prepare report", true));
        officeTasks.add(new Task(2, "Pay bills", true));
        uncheckCommand.execute("1");
        uncheckCommand.execute("1"); // Repeat
        uncheckCommand.execute("1"); // Repeat again

        assertFalse("Repeated uncheck should keep task undone.", projects.getTask("Office").get(0).isDone());
    }

    @Test
    public void testExecute_ShouldNotAffectOtherProjects() {
        System.setOut(new PrintStream(outputStream));
        projects = new Projects();
        uncheckCommand = new UncheckCommand(projects);

        // Create project and add some tasks
        projects.addProject("Office", new Tasks());
        Tasks officeTasks = projects.getTask("Office");
        officeTasks.add(new Task(1, "Prepare report", true));
        officeTasks.add(new Task(2, "Pay bills", true));
        // Add a second project
        projects.addProject("Home", new Tasks());
        projects.getTask("Home").add(new Task(3, "Clean room", true));

        // Uncheck a task in Office project
        uncheckCommand.execute("1");

        assertFalse("Task 1 (Office) should be undone.", projects.getTask("Office").get(0).isDone());
        assertTrue("Task 3 (Home) should remain done.", projects.getTask("Home").get(0).isDone());
    }
}