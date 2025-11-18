package com.codurance.training.tasks;

import org.junit.Test;

import java.io.StringWriter;

import static org.junit.Assert.assertEquals;

public class TasksTests {

    @Test
    public void testExecuteWithAdditionOfAProjectContainingOneTask() throws Exception {
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project caizin");
        taskList.execute("add task caizin Task1");
        taskList.execute("show");

        String expected = "caizin\n" +
                "[ ] 1: Task1\n";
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

        String expected = "caizin\n" +
                "[ ] 1: Task1\n" +
                "[ ] 2: Task2\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testExecuteWithMultipleProjectsAndTasks() throws Exception {
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project work");
        taskList.execute("add task work Write report");
        taskList.execute("add project home");
        taskList.execute("add task home Clean room");
        taskList.execute("add task home Do laundry");
        taskList.execute("show");

        String expected = "work\n" +
                "[ ] 1: Write report\n" +
                "home\n" +
                "[ ] 2: Clean room\n" +
                "[ ] 3: Do laundry\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testExecuteWithTaskCompletionAndUncompletion() throws Exception {
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project school");
        taskList.execute("add task school Finish homework");
        taskList.execute("check 1");
        taskList.execute("show");

        String expected = "school\n" +
                "[x] 1: Finish homework\n";
        assertEquals(expected, writer.toString());


        writer.getBuffer().setLength(0);
        taskList.execute("uncheck 1");
        taskList.execute("show");

        expected = "school\n" +
                "[ ] 1: Finish homework\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testExecuteWithUnknownProjectWhenAddingTask() throws Exception {
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);

        try {
            taskList.execute("add task unknownProject Something");
        } catch (IllegalArgumentException e) {
            assertEquals("Unknown project: unknownProject", e.getMessage());
        }
    }



    @Test
    public void testExecuteCheckInvalidTaskId() throws Exception {
        StringWriter writer = new StringWriter();
        TaskList taskList = new TaskList(writer);
        taskList.execute("add project test");
        taskList.execute("add task test First task");


        taskList.execute("check 99");

        String expected = "test\n" +
                "[ ] 1: First task\n";
        taskList.execute("show");
        assertEquals(expected, writer.toString());
    }
}
