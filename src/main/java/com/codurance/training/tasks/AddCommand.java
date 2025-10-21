package com.codurance.training.tasks;

public class AddCommand implements Command{

    private final TaskList taskList;

    public AddCommand(TaskList taskList){
        this.taskList = taskList;
    }
    public void execute(String args) {
        String[] tokens = args.split(" ", 2);
        String name = tokens[0];
        if (name.equals("project")) {
            taskList.addProject(tokens[1]);
        } else if (name.equals("task")) {
            String[] projectTask = tokens[1].split(" ", 2);
            taskList.addTask(projectTask[0], projectTask[1]);
        }
    }
}
