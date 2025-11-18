package com.codurance.training.tasks;

import java.util.List;

class AddCommand implements Command {
    private final Projects projects;
    private final TaskList taskList;

    public AddCommand(Projects projects, TaskList taskList) {
        this.projects = projects;
        this.taskList = taskList;
    }

    @Override
    public void execute(String arguments) {
        String[] subcommandRest = arguments.split(" ", 2);
        String subcommand = subcommandRest[0];
        if (subcommand.equals("project")) {
            projects.put(subcommandRest[1], new Tasks());
        } else if (subcommand.equals("task")) {
            String[] projectTask = subcommandRest[1].split(" ", 2);
            List<Task> projectTasks = projects.get(projectTask[0]);
            if (projectTasks == null) {
                throw new IllegalArgumentException("Unknown project: " + projectTask[0]);
            }
            projectTasks.add(new Task(taskList.nextId(), projectTask[1], false));
        }
    }
}
