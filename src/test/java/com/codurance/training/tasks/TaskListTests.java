package com.codurance.training.tasks;

import org.junit.Test;

import java.io.StringWriter;

import static junit.framework.TestCase.assertTrue;
import static org.junit.Assert.assertEquals;

public class TaskListTests {

    private TaskList taskList;
    private StringWriter writer;

    @Test
    public void testAddProjectAndShow_ShouldDisplayProject() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);

        taskList.execute("add project Office");
        taskList.execute("show");

        String output = writer.toString();
        assertTrue("Output should contain project name", output.contains("Office"));
    }

    @Test
    public void testAddTaskAndShow_ShouldDisplayTask() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);

        taskList.execute("add project Office");
        taskList.execute("add task Office Prepare report");
        taskList.execute("show");

        String output = writer.toString();
        assertTrue("Output should contain task description", output.contains("Prepare report"));
        assertTrue("Output should show task as not done", output.contains("[ ] 1: Prepare report"));
    }

    @Test
    public void testAddMultipleTasks_ShouldDisplayAllTasks() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);

        taskList.execute("add project Office");
        taskList.execute("add task Office Task1");
        taskList.execute("add task Office Task2");
        taskList.execute("show");

        String output = writer.toString();
        assertTrue("Output should contain Task1", output.contains("[ ] 1: Task1"));
        assertTrue("Output should contain Task2", output.contains("[ ] 2: Task2"));
    }

    @Test
    public void testCheckTask_ShouldMarkTaskAsDone() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);

        taskList.execute("add project Office");
        taskList.execute("add task Office Task1");
        taskList.execute("check 1");
        writer.getBuffer().setLength(0); // clear buffer
        taskList.execute("show");

        String output = writer.toString();
        assertTrue("Task should be marked done", output.contains("[x] 1: Task1"));
    }

    @Test
    public void testUncheckTask_ShouldMarkTaskAsUndone() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);

        taskList.execute("add project Office");
        taskList.execute("add task Office Task1");
        taskList.execute("check 1");
        taskList.execute("uncheck 1");
        writer.getBuffer().setLength(0); // clear buffer
        taskList.execute("show");

        String output = writer.toString();
        assertTrue("Task should be marked undone", output.contains("[ ] 1: Task1"));
    }

    @Test
    public void testCheckNonExistentTask_ShouldNotChangeTasks() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);

        taskList.execute("add project Office");
        taskList.execute("add task Office Task1");
        taskList.execute("check 99"); // invalid ID
        writer.getBuffer().setLength(0);
        taskList.execute("show");

        String output = writer.toString();
        assertTrue("Task should remain unchecked", output.contains("[ ] 1: Task1"));
    }

    @Test
    public void testUncheckNonExistentTask_ShouldNotChangeTasks() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);

        taskList.execute("add project Office");
        taskList.execute("add task Office Task1");
        taskList.execute("uncheck 99"); // invalid ID
        writer.getBuffer().setLength(0);
        taskList.execute("show");

        String output = writer.toString();
        assertTrue("Task should remain unchecked", output.contains("[ ] 1: Task1"));
    }

    @Test
    public void testAddTaskToUnknownProject_ShouldThrowException() {
        writer = new StringWriter();
        taskList = new TaskList(writer);

        try {
            taskList.execute("add task UnknownProject DoSomething");
        } catch (Exception e) {
            assertTrue(e instanceof IllegalArgumentException);
            assertTrue(e.getMessage().contains("Unknown project"));
        }
    }
}