package com.codurance.training.tasks;

import java.util.Map;

import static java.lang.System.out;

public class CheckCommand implements Command {
    private final boolean done;
    private final TaskList taskList;

    public CheckCommand(boolean done, TaskList taskList) {
        this.done = done;
        this.taskList = taskList;
    }

    @Override
    public void execute(String args) {
        int id = Integer.parseInt(args);

        for (Map.Entry<String, Tasks> project : taskList.getProjects().entrySet()) {
            for (Task task : project.getValue()) {
                if (task.getId() == id) {
                    task.setDone(done);
                    return;
                }
            }
        }
        out.printf("Could not find a task with an ID of %d.", id);
        out.println();
    }
}