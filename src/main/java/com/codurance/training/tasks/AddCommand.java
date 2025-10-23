package com.codurance.training.tasks;

import java.util.ArrayList;

public class AddCommand implements Command{

    private final TaskList taskList;
    private final Projects projects;

    public AddCommand(TaskList taskList, Projects projects){
        this.taskList = taskList;
        this.projects = projects;
    }
    public void execute(String args) {
        String[] tokens = args.split(" ", 2);
        String name = tokens[0];
        if (name.equals("project")) {
            addProject(tokens[1]);
        } else if (name.equals("task")) {
            String[] projectTask = tokens[1].split(" ", 2);
            addTask(projectTask[0], projectTask[1]);
        }
    }

    void addProject(String name) {
        projects.addProject(name, new Tasks());
    }

    void addTask(String projectName, String description) {
        Tasks projectTasks = projects.getTask(projectName);
        if (projectTasks == null) {
            throw new IllegalArgumentException("Unknown project: " + projectName);
        }
        projectTasks.add(new Task(taskList.nextId(),
                description,
                false));
    }
}
