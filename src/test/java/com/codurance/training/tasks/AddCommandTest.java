package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.StringWriter;

public class AddCommandTest extends TestCase {

    private TaskList taskList;
    private StringWriter writer;
    private AddCommand addCommand;

    @Test
    public void testExecute_AddProject_ShouldShowProjectName() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        addCommand = new AddCommand(taskList);

        addCommand.execute("project Office");

        taskList.show();
        String output = writer.toString();

        assertTrue("Output should contain the project name", output.contains("Office"));
    }

    @Test
    public void testExecute_AddTask_ShouldShowTaskUnderProject() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        addCommand = new AddCommand(taskList);

        addCommand.execute("project Office");
        addCommand.execute("task Office Prepare report");

        taskList.show();
        String output = writer.toString();

        assertTrue("Output should contain project name", output.contains("Office"));
        assertTrue("Output should contain task description", output.contains("Prepare report"));
        assertTrue("Output should show task as not done", output.contains("[ ] 1: Prepare report"));
    }

    @Test
    public void testExecute_AddMultipleTasks_ShouldShowAllTasks() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        addCommand = new AddCommand(taskList);

        addCommand.execute("project Office");
        addCommand.execute("task Office Task1");
        addCommand.execute("task Office Task2");

        taskList.show();
        String output = writer.toString();

        assertTrue("Output should contain Task1", output.contains("[ ] 1: Task1"));
        assertTrue("Output should contain Task2", output.contains("[ ] 2: Task2"));
    }

    @Test
    public void testExecute_AddTaskToUnknownProject_ShouldNotCrash() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        addCommand = new AddCommand(taskList);

        try {
            addCommand.execute("task UnknownProject Do something");
        } catch (IllegalArgumentException e) {
            // Expected exception
            return;
        }
        // Fail if no exception
        throw new AssertionError("Expected IllegalArgumentException for unknown project");
    }
}