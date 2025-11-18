package com.codurance.training.tasks;

import java.util.List;

public class AddCommand implements Command {
    private final TaskList taskList;

    public AddCommand(TaskList taskList) {
        this.taskList = taskList;
    }

    @Override
    public void execute(String args) {
        String[] subcommandRest = args.split(" ", 2);
        String subcommand = subcommandRest[0];

        if (subcommand.equals("project")) {
            addProject(subcommandRest[1]);
        } else if (subcommand.equals("task")) {
            String[] projectTask = subcommandRest[1].split(" ", 2);
            addTask(projectTask[0], projectTask[1]);
        }
    }

    private void addProject(String name) {
        taskList.getProjects().put(name, new Tasks());
    }

    private void addTask(String project, String description) {
        List<Task> projectTasks = taskList.getProjects().get(project);
        if (projectTasks == null) {
            throw new IllegalArgumentException("Unknown project: " + project);
        }
        projectTasks.add(new Task(taskList.nextId(), description, false));
    }
}