package com.codurance.training.tasks;

public class UncheckCommand implements Command{

    private final TaskList taskList;

    public UncheckCommand(TaskList taskList){
        this.taskList = taskList;
    }

    @Override
    public void execute(String args){
        taskList.uncheck(args);
    }
}
