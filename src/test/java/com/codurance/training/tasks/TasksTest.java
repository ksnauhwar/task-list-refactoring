package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TasksTest extends TestCase {

    @Test
    public void testFormat_withTaskListOnly() throws Exception {
        Tasks tasks = new Tasks();
        tasks.add(new Task(1, "Read a book", false));
        tasks.add(new Task(2, "Write a test", true));

        StringWriter writer = new StringWriter();
        tasks.format(writer);

        String expected = "[ ] 1: Read a book\n[x] 2: Write a test\n";
        assertEquals(expected, writer.toString());
    }

    @Test
    public void testFormat_withEmptyTasks() throws Exception {
        Tasks tasks = new Tasks();

        StringWriter writer = new StringWriter();
        tasks.format(writer);

        String expected = "";
        assertEquals(expected, writer.toString());
    }
}