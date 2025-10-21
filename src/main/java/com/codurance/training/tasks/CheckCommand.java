package com.codurance.training.tasks;

public class CheckCommand implements Command{

    private final TaskList taskList;

    public CheckCommand(TaskList taskList){
        this.taskList = taskList;
    }

    @Override
    public void execute(String args){
        taskList.check(args);
    }
}
