package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.StringWriter;

public class UncheckCommandTest extends TestCase {

    private StringWriter writer;
    private TaskList taskList;
    private AddCommand addCommand;
    private CheckCommand checkCommand;
    private UncheckCommand uncheckCommand;

    @Test
    public void testExecute_UncheckTask_ShouldMarkTaskAsUndone() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        addCommand = new AddCommand(taskList);
        checkCommand = new CheckCommand(taskList);
        uncheckCommand = new UncheckCommand(taskList);

        addCommand.execute("project Office");
        addCommand.execute("task Office Pay bills");

        checkCommand.execute("1");        // mark task as done
        uncheckCommand.execute("1");      // then uncheck

        taskList.show();
        String output = writer.toString();

        assertTrue("Task should be marked as undone", output.contains("[ ] 1: Pay bills"));
    }

    @Test
    public void testExecute_UncheckTaskTwice_ShouldRemainUndone() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        addCommand = new AddCommand(taskList);
        checkCommand = new CheckCommand(taskList);
        uncheckCommand = new UncheckCommand(taskList);

        addCommand.execute("project Office");
        addCommand.execute("task Office Code feature");

        uncheckCommand.execute("1");      // first uncheck
        uncheckCommand.execute("1");      // second uncheck (idempotent)

        taskList.show();
        String output = writer.toString();

        assertTrue("Task should remain undone after unchecking again", output.contains("[ ] 1: Code feature"));
    }

    @Test
    public void testExecute_UncheckNonExistentTask_ShouldNotChangeAnything() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        addCommand = new AddCommand(taskList);
        checkCommand = new CheckCommand(taskList);
        uncheckCommand = new UncheckCommand(taskList);

        addCommand.execute("project Office");
        addCommand.execute("task Office Task1");

        uncheckCommand.execute("99");     // non-existent ID

        taskList.show();
        String output = writer.toString();

        assertTrue("Task should remain unchanged if ID doesn't exist", output.contains("[ ] 1: Task1"));
    }

    @Test
    public void testExecute_UncheckWithIdZero_ShouldNotChangeAnything() throws Exception {
        writer = new StringWriter();
        taskList = new TaskList(writer);
        addCommand = new AddCommand(taskList);
        checkCommand = new CheckCommand(taskList);
        uncheckCommand = new UncheckCommand(taskList);

        addCommand.execute("project Office");
        addCommand.execute("task Office TaskZero");

        uncheckCommand.execute("0");      // invalid ID

        taskList.show();
        String output = writer.toString();

        assertTrue("Task should remain undone for ID 0", output.contains("[ ] 1: TaskZero"));
    }
}