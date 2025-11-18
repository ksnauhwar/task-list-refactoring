package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CheckCommandTest extends TestCase {

    private Projects projects;
    private CheckCommand checkCommand;

    @Test
    public void testShouldMarkCorrectTaskAsDone() {
        projects = new Projects();
        checkCommand = new CheckCommand(projects);

        // Setup: create one project with two undone tasks
        projects.addProject("Office", new Tasks());
        projects.getTask("Office").add(new Task(1, "Prepare report", false));
        projects.getTask("Office").add(new Task(2, "Send emails", false));

        // Act
        checkCommand.execute("1");

        // Assert
        Tasks officeTasks = projects.getTask("Office");
        Task firstTask = officeTasks.get(0);
        Task secondTask = officeTasks.get(1);

        assertTrue("Task with ID 1 should be marked as done", firstTask.isDone());
        assertFalse("Other tasks should remain undone", secondTask.isDone());
    }

    @Test
    public void testShouldDoNothingIfTaskIdNotFound() {
        projects = new Projects();
        checkCommand = new CheckCommand(projects);

        // Setup: create one project with two undone tasks
        projects.addProject("Office", new Tasks());
        projects.getTask("Office").add(new Task(1, "Prepare report", false));
        projects.getTask("Office").add(new Task(2, "Send emails", false));

        // Capture initial states
        Tasks officeTasks = projects.getTask("Office");
        boolean[] beforeStates = new boolean[officeTasks.size()];
        for (int i = 0; i < officeTasks.size(); i++) {
            beforeStates[i] = officeTasks.get(i).isDone();
        }

        // Act (nonexistent ID)
        assertDoesNotThrow(() -> checkCommand.execute("999"));

        // Assert: all states unchanged
        int i = 0;
        for (Task task : officeTasks) {
            assertEquals("Nonexistent ID should not alter any task state", beforeStates[i++], task.isDone());
        }
    }

    @Test
    public void testShouldHandleInvalidIdInputGracefully() {
        projects = new Projects();
        checkCommand = new CheckCommand(projects);

        // Setup: create one project with two undone tasks
        projects.addProject("Office", new Tasks());
        projects.getTask("Office").add(new Task(1, "Prepare report", false));
        projects.getTask("Office").add(new Task(2, "Send emails", false));

        assertThrows(NumberFormatException.class, () -> checkCommand.execute("abc"),
                "Invalid input should throw NumberFormatException");
    }

    @Test
    public void testShouldHandleZeroOrNegativeIdsGracefully() {
        projects = new Projects();
        checkCommand = new CheckCommand(projects);

        // Setup: create one project with two undone tasks
        projects.addProject("Office", new Tasks());
        projects.getTask("Office").add(new Task(1, "Prepare report", false));
        projects.getTask("Office").add(new Task(2, "Send emails", false));

        assertDoesNotThrow(() -> checkCommand.execute("0"));
        assertDoesNotThrow(() -> checkCommand.execute("-5"));
    }
}