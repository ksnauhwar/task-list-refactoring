package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.*;

import static java.lang.System.lineSeparator;
import static java.lang.System.out;

public final class TaskList {

    private final Projects projects = new Projects();
    private final Writer writer;
    private final CommandFactory commandFactory;
    private long lastId = 0;

    public TaskList(Writer writer) {
        this.writer = writer;
        this.commandFactory = new CommandFactory(this, projects, writer);
    }

    public void execute(String input) throws Exception {
        String[] tokens = input.split(" ", 2);
        String commandName = tokens[0];
        String args = tokens.length > 1 ? tokens[1] : "";

        Command command = commandFactory.getCommand(commandName);
        command.execute(args);
    }

     void show() throws IOException {
        projects.formatProjects(writer);

    }

    public long nextId() {
        return ++lastId;
    }

    public Projects getProject(){
        return projects;
    }
}