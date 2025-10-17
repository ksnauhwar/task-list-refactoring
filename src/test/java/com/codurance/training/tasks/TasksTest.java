package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.IOException;
import java.io.StringWriter;
import java.util.List;

public class TasksTest extends TestCase {

    private final String NL = System.lineSeparator();

    public void testFormat_singleIncompleteTask() throws IOException {
        List<Task> tasks = List.of(
                new Task(1, "Draft proposal", false)
        );

        StringWriter writer = new StringWriter();
        Tasks.format(tasks, writer);
        String actualOutput = writer.toString();

        String expectedOutput = "[ ] 1: Draft proposal" + NL;
        assertEquals("Incomplete task must be marked with '[ ]'.", expectedOutput, actualOutput);
    }

    @Test
    public void testFormat_singleCompleteTask() throws Exception{
        List<Task> tasks = List.of(
                new Task(42, "Finalize report", true)
        );
        StringWriter writer = new StringWriter();
        Tasks.format(tasks, writer);
        String actualOutput = writer.toString();

        String expectedOutput = "[x] 42: Finalize report" + NL;
        assertEquals("Completed task must be marked with '[x]'.", expectedOutput, actualOutput);
    }
}