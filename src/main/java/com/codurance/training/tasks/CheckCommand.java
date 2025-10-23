package com.codurance.training.tasks;


import java.util.Map;

class CheckCommand implements Command {
    private final Projects projects;

    public CheckCommand(Projects projects) {
        this.projects = projects;
    }

    @Override
    public void execute(String arguments) {
        setDone(arguments, true);
    }

    private void setDone(String idString, boolean done) {
        int id = Integer.parseInt(idString);
        for (Map.Entry<String, Tasks> project : projects.entrySet()) {
            for (Task task : project.getValue()) {
                if (task.getId() == id) {
                    task.setDone(done);
                    return;
                }
            }
        }
        System.out.printf("Could not find a task with an ID of %d.%n", id);
    }
}


