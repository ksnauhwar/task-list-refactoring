package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.StringWriter;

public class CommandFactoryTest extends TestCase {

    private StringWriter writer;
    private TaskList taskList;
    private Projects projects;
    private CommandFactory factory;

    @Test
    public void testGetCommand_ShowCommand() {
        writer = new StringWriter();
        projects = new Projects();
        taskList = new TaskList(writer);
        factory = new CommandFactory(taskList, projects, writer);

        Command command = factory.getCommand("show");
        assertTrue("Should return ShowCommand instance", command instanceof ShowCommand);
    }

    @Test
    public void testGetCommand_AddCommand() {
        writer = new StringWriter();
        projects = new Projects();
        taskList = new TaskList(writer);
        factory = new CommandFactory(taskList, projects, writer);

        Command command = factory.getCommand("add");
        assertTrue("Should return AddCommand instance", command instanceof AddCommand);
    }

    @Test
    public void testGetCommand_CheckCommand() {
        writer = new StringWriter();
        projects = new Projects();
        taskList = new TaskList(writer);
        factory = new CommandFactory(taskList, projects, writer);

        Command command = factory.getCommand("check");
        assertTrue("Should return CheckCommand instance", command instanceof CheckCommand);
    }

    @Test
    public void testGetCommand_UncheckCommand() {
        writer = new StringWriter();
        projects = new Projects();
        taskList = new TaskList(writer);
        factory = new CommandFactory(taskList, projects, writer);

        Command command = factory.getCommand("uncheck");
        assertTrue("Should return UncheckCommand instance", command instanceof UncheckCommand);
    }

    @Test
    public void testGetCommand_UnknownCommand_ShouldThrow() {
        writer = new StringWriter();
        projects = new Projects();
        taskList = new TaskList(writer);
        factory = new CommandFactory(taskList, projects, writer);

        try {
            factory.getCommand("delete"); // invalid command
            fail("Expected IllegalArgumentException for unknown command");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }
    }


}