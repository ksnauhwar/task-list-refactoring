package com.codurance.training.tasks;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class AddCommandTest {

    private TaskList taskList;
    private Projects projects;
    private AddCommand addCommand;

    @Test
    public void shouldAddNewProject() {
        projects = new Projects();
        taskList = new TaskList(null); // pass null Writer since AddCommand doesn't write
        addCommand = new AddCommand(taskList, projects);

        addCommand.execute("project Office");

        // Project should exist
        Tasks officeTasks = projects.getTask("Office");
        assertNotNull("Project 'Office' should be created", officeTasks);
        assertEquals("New project should have 0 tasks initially", 0, officeTasks.size());
    }

    @Test
    public void shouldAddTaskToExistingProject() {
        projects = new Projects();
        taskList = new TaskList(null); // pass null Writer since AddCommand doesn't write
        addCommand = new AddCommand(taskList, projects);

        addCommand.execute("project Office");
        addCommand.execute("task Office Prepare report");

        Tasks officeTasks = projects.getTask("Office");
        assertEquals(1, officeTasks.size());

        Task task = officeTasks.get(0);
        assertEquals("Prepare report", task.getDescription());
        assertFalse("New task should not be done", task.isDone());
        assertEquals(1, task.getId());
    }

    @Test
    public void shouldAddMultipleTasksToProject() {
        projects = new Projects();
        taskList = new TaskList(null); // pass null Writer since AddCommand doesn't write
        addCommand = new AddCommand(taskList, projects);

        addCommand.execute("project Office");
        addCommand.execute("task Office Prepare report");
        addCommand.execute("task Office Send emails");

        Tasks officeTasks = projects.getTask("Office");
        assertEquals(2, officeTasks.size());

        assertEquals("Prepare report", officeTasks.get(0).getDescription());
        assertEquals("Send emails", officeTasks.get(1).getDescription());

        assertEquals(1, officeTasks.get(0).getId());
        assertEquals(2, officeTasks.get(1).getId());
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldThrowExceptionWhenAddingTaskToUnknownProject() {
        projects = new Projects();
        taskList = new TaskList(null); // pass null Writer since AddCommand doesn't write
        addCommand = new AddCommand(taskList, projects);

        addCommand.execute("task NonExistentProject Do something");
    }

    @Test
    public void taskIdsShouldIncrementGlobally() {
        projects = new Projects();
        taskList = new TaskList(null); // pass null Writer since AddCommand doesn't write
        addCommand = new AddCommand(taskList, projects);

        addCommand.execute("project Office");
        addCommand.execute("project Home");

        addCommand.execute("task Office Task1");
        addCommand.execute("task Home Task2");

        Task task1 = projects.getTask("Office").get(0);
        Task task2 = projects.getTask("Home").get(0);

        assertEquals(1, task1.getId());
        assertEquals(2, task2.getId());
    }
}
