package com.codurance.training.tasks;


import java.io.Writer;
import java.util.*;



public final class TaskList {

    private final Projects projects = new Projects();
    private final Map<String, Command> commands;
    private final Writer writer;
    private long lastId = 0;


    public TaskList(Writer writer) {
        this.writer = writer;
        this.commands = initializeCommands();
    }

    private Map<String, Command> initializeCommands() {
        Map<String, Command> commands = new HashMap<>();
        commands.put("show", new ShowCommand(projects, writer));
        commands.put("add", new AddCommand(projects, this));
        commands.put("check", new CheckCommand(projects));
        commands.put("uncheck", new UncheckCommand(projects));
        return commands;
    }


    public void execute(String commandLine) throws Exception {
        String[] commandRest = commandLine.split(" ", 2);
        String command = commandRest[0];
        String arguments = commandRest.length > 1 ? commandRest[1] : "";

        Command cmd = commands.get(command);
        if (cmd == null) {
            throw new IllegalArgumentException("Unknown command: " + command);
        }
        cmd.execute(arguments);
    }

    long nextId() {
        return ++lastId;
    }
}
