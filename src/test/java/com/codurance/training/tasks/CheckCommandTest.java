package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.StringWriter;

public class CheckCommandTest extends TestCase {

    private TaskList taskList;
    private CheckCommand checkCommand;
    private AddCommand addCommand;
    private StringWriter writer;

    @Test
    public void testExecute_CheckTask_ShouldMarkTaskAsDone() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        checkCommand = new CheckCommand(taskList);
        addCommand = new AddCommand(taskList);

        addCommand.execute("project Office");
        addCommand.execute("task Office Prepare report");

        checkCommand.execute("1"); // mark task 1 as done

        taskList.show();
        String output = writer.toString();

        assertTrue("Output should contain the task marked as done", output.contains("[x] 1: Prepare report"));
    }

    @Test
    public void testExecute_CheckTaskTwice_ShouldRemainDone() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        checkCommand = new CheckCommand(taskList);
        addCommand = new AddCommand(taskList);

        addCommand.execute("project Office");
        addCommand.execute("task Office Deploy system");

        checkCommand.execute("1");
        checkCommand.execute("1"); // idempotent check

        taskList.show();
        String output = writer.toString();

        assertTrue("Task should remain done after checking again", output.contains("[x] 1: Deploy system"));
    }

    @Test
    public void testExecute_CheckNonExistentTask_ShouldNotChangeAnything() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        checkCommand = new CheckCommand(taskList);
        addCommand = new AddCommand(taskList);

        addCommand.execute("project Office");
        addCommand.execute("task Office Task1");

        checkCommand.execute("99"); // non-existent ID

        taskList.show();
        String output = writer.toString();

        // Task should remain unchecked
        assertTrue("Task should remain unchecked if ID doesn't exist", output.contains("[ ] 1: Task1"));
    }

    @Test
    public void testExecute_CheckWithIdZero_ShouldNotChangeAnything() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        checkCommand = new CheckCommand(taskList);
        addCommand = new AddCommand(taskList);

        addCommand.execute("project Office");
        addCommand.execute("task Office TaskZero");

        checkCommand.execute("0");

        taskList.show();
        String output = writer.toString();

        assertTrue("Task should remain unchecked for ID 0", output.contains("[ ] 1: TaskZero"));
    }

}