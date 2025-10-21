package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.*;

import static java.lang.System.out;

public final class TaskList {

    private final Projects project = new Projects();
    private final Writer writer;
    private long lastId = 0;

    public TaskList(Writer writer) {
        this.writer = writer;
    }

    public void execute(String commandLine) throws Exception {
        String[] commandRest = commandLine.split(" ", 2);
        String command = commandRest[0];
        switch (command) {
            case "show":
                show();
                break;
            case "add":
                add(commandRest[1]);
                break;
            case "check":
                check(commandRest[1]);
                break;
            case "uncheck":
                uncheck(commandRest[1]);
                break;
            default:
                throw new IllegalArgumentException("Unknown command: " + command);
        }
    }

    private void show() throws IOException {
        project.formatProjects(writer);

    }

    //bad name
    private void add(String input) {
        String[] tokens = input.split(" ", 2);
        String name = tokens[0];
        if (name.equals("project")) {
            addProject(tokens[1]);
        } else if (name.equals("task")) {
            String[] projectTask = tokens[1].split(" ", 2);
            addTask(projectTask[0], projectTask[1]);
        }
    }

    private void addProject(String name) {
        project.addProject(name, new ArrayList<>());
    }

    private void addTask(String projectName, String description) {
        Tasks projectTasks = project.getTask(projectName);
        if (projectTasks == null) {
            throw new IllegalArgumentException("Unknown project: " + projectName);
        }
        projectTasks.add(new Task(nextId(), description, false));
    }

    private void check(String idString) {
        setDone(idString, true, project.getAll().entrySet());
    }

    private void uncheck(String idString) {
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