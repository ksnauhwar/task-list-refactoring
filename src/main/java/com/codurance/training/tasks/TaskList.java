package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.*;

import static java.lang.System.lineSeparator;
import static java.lang.System.out;

public final class TaskList {

    private final Projects project = new Projects();
    private final Writer writer;
    private long lastId = 0;
    private final CommandFactory commandFactory;

    public TaskList(Writer writer) {
        this.writer = writer;
        this.commandFactory = new CommandFactory(this, project, writer);
    }

    public void execute(String input) throws Exception {
        String[] tokens = input.split(" ", 2);
        String commandName = tokens[0];
        String args = tokens.length > 1 ? tokens[1] : "";

        Command command = commandFactory.getCommand(commandName);
        command.execute(args);
    }

     void show() throws IOException {
        project.formatProjects(writer);

    }

    void addProject(String name) {
        project.addProject(name, new ArrayList<>());
    }

    void addTask(String projectName, String description) {
        Tasks projectTasks = project.getTask(projectName);
        if (projectTasks == null) {
            throw new IllegalArgumentException("Unknown project: " + projectName);
        }
        projectTasks.add(new Task(nextId(), description, false));
    }

    void check(String idString) {
        setDone(idString, true, project.getAll().entrySet());
    }

    void uncheck(String idString) {
        setDone(idString, false, project.getAll().entrySet());
    }

    private void setDone(String idString, boolean done, Set<Map.Entry<String, Tasks>> tasks) {
        int id = Integer.parseInt(idString);
        for (Map.Entry<String, Tasks> projectEntry : tasks) {
            for (Task task :projectEntry.getValue()) {
                if (task.getId() == id) {
                    task.setDone(done);
                    return;
                }
            }
        }
        out.printf("Could not find a task with an ID of %d.", id);
        out.println();
    }

    private long nextId() {
        return ++lastId;
    }
}