package com.codurance.training.tasks;

import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

public final class TaskList {

    private final Projects projects = new Projects();
    private final Writer writer;
    private long lastId = 0;
    private final Map<String, Command> commands;

    public TaskList(Writer writer) {
        this.writer = writer;
        this.commands = initializeCommands();
    }

    private Map<String, Command> initializeCommands() {
        Map<String, Command> cmds = new HashMap<>();
        cmds.put("show", new ShowCommand(writer, this));
        cmds.put("add", new AddCommand(this));
        cmds.put("check", new CheckCommand(true, this));
        cmds.put("uncheck", new CheckCommand(false, this));
        return cmds;
    }

    public void execute(String commandLine) throws Exception {
        String[] commandRest = commandLine.split(" ", 2);
        String command = commandRest[0];
        String args = commandRest.length > 1 ? commandRest[1] : "";

        Command cmd = commands.get(command);
        if (cmd == null) {
            throw new IllegalArgumentException("Unknown command: " + command);
        }
        cmd.execute(args);
    }

    long nextId() {
        return ++lastId;
    }

    Projects getProjects() {
        return projects;
    }
}