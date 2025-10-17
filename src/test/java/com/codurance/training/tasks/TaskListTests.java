package com.codurance.training.tasks;

import org.junit.Test;

import java.io.StringWriter;

import static org.junit.Assert.assertEquals;

public class TaskListTests {

    @Test
    public void testExecuteWithAdditionOfAProjectContainingOneTask() throws Exception {
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project caizin");
        taskList.execute("add task caizin Task1");
        taskList.execute("show");

        String expected = "caizin\n" + "[ ] 1: Task1" + "\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testExecuteWithAdditionOfAProjectContainingACoupleOfTasks() throws Exception {
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project caizin");
        taskList.execute("add task caizin Task1");
        taskList.execute("add task caizin Task2");
        taskList.execute("show");

        String expected = "caizin\n" + "[ ] 1: Task1" + "\n" + "[ ] 2: Task2" + "\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testExecuteCheckMarksTaskAsDone() throws Exception{
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project office");
        taskList.execute("add task office Prepare report");
        taskList.execute("check 1");
        writer.getBuffer().setLength(0);
        taskList.execute("show");

        String expected = "office\n" + "[x] 1: Prepare report" + "\n";
        assertEquals("Task should be marked as done after 'check'.", expected, writer.toString());
    }

    @Test
    public void testExecuteCheckOnAlreadyDoneTaskIsIdempotent() throws Exception{
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project office");
        taskList.execute("add task office deploy");
        taskList.execute("check 1");
        taskList.execute("check 1");
        writer.getBuffer().setLength(0);
        taskList.execute("show");

        String expected = "office\n" + "[x] 1: deploy" + "\n";
        assertEquals("Checking an already done task should keep it done", expected, writer.toString());
    }

    @Test
    public void testExecuteUncheckMarksTaskAsUndone() throws Exception{
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project office");
        taskList.execute("add task office Pay bills");
        taskList.execute("check 1"); //mark as done first
        writer.getBuffer().setLength(0);
        taskList.execute("uncheck 1"); //uncheck the task
        taskList.execute("show");

        String expected = "office\n" + "[ ] 1: Pay bills" + "\n";
        assertEquals("Task should be marked as undone after 'uncheck'.", expected, writer.toString());
    }

    @Test
    public void testExecuteUncheckOnAlreadyUndoneTaskIsIdempotent() throws Exception{
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project office");
        taskList.execute("add task office code");
        taskList.execute("uncheck 1"); //mark as done first
        taskList.execute("uncheck 1"); //mark as done first
        writer.getBuffer().setLength(0);
        taskList.execute("uncheck 1"); //uncheck the task
        taskList.execute("show");

        String expected = "office\n" + "[ ] 1: code" + "\n";
        assertEquals("Unchecking an already undone task should keep it undone", expected, writer.toString());
    }

    @Test
    public void testExecuteCheckWithNonExistentId() throws Exception{
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project office");
        taskList.execute("add task office task3");
        taskList.execute("check 157"); //mark as done first
        writer.getBuffer().setLength(0);
        taskList.execute("show");

        String expected = "office\n" + "[ ] 1: task3" + "\n";
        assertEquals("State of list should be unchanged after attempting to check non-existent ID.", expected, writer.toString());
    }

    @Test
    public void testExecuteCheckWithIdZero() throws Exception{
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project office");
        taskList.execute("add task office task4");
        taskList.execute("check 0"); //mark as done first
        writer.getBuffer().setLength(0);
        taskList.execute("show");

        String expected = "office\n" + "[ ] 1: task4" + "\n";
        assertEquals("State of list should be unchanged when checking ID 0.", expected, writer.toString());
    }
}