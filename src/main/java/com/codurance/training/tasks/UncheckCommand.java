package com.codurance.training.tasks;


import java.util.Map;

class UncheckCommand implements Command {
    private final Projects projects;

    public UncheckCommand(Projects projects) {
        this.projects = projects;
    }

    @Override
    public void execute(String arguments) {
        int id = Integer.parseInt(arguments);
        for (Map.Entry<String, Tasks> project : projects.entrySet()) {
            for (Task task : project.getValue()) {
                if (task.getId() == id) {
                    task.setDone(false);
                    return;
                }
            }
        }
        System.out.printf("Could not find a task with an ID of %d.%n", id);
    }
}


