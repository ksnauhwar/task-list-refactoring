package com.codurance.training.tasks;

import java.util.Map;
import java.util.Set;

import static java.lang.System.out;

public class CheckCommand implements Command{

    private final Projects projects;

    public CheckCommand(Projects projects){
        this.projects = projects;
    }

    @Override
    public void execute(String args){
        setDone(args, true);
    }

    private void setDone(String idString, boolean done) {
        int id = Integer.parseInt(idString);
        for (Map.Entry<String, Tasks> projectEntry : projects.getAll().entrySet()) {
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
}
