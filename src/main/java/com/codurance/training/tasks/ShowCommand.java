package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;

public class ShowCommand implements Command {
    private final Writer writer;
    private final TaskList taskList;

    public ShowCommand(Writer writer, TaskList taskList) {
        this.writer = writer;
        this.taskList = taskList;
    }

    @Override
    public void execute(String args) throws IOException {
        taskList.getProjects().formatProjects(writer);
    }
}