package com.codurance.training.tasks;

import java.io.Writer;

public class CommandFactory {

    private final TaskList taskList;
    private final Projects projects;
    private final Writer writer;

    public CommandFactory(TaskList taskList, Projects projects, Writer writer){
        this.taskList = taskList;
        this.projects = projects;
        this.writer = writer;
    }

    public Command getCommand(String commandName){
        return switch(commandName){
            case "show" -> new ShowCommand(projects, writer);
            case "add" -> new AddCommand(taskList);
            case "check" -> new CheckCommand(taskList);
            case "uncheck" -> new UncheckCommand(taskList);
            default -> throw new IllegalArgumentException("Unknown command : " + commandName);

        };
    }
}
