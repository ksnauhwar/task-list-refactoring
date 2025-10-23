package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;

public class Tasks extends ArrayList<Task> {

    void format(Writer writer) throws IOException {
        for (Task t : this) {
            writer.write(String.format("[%c] %d: %s%n", (t.isDone() ? 'x' : ' '), t.getId(), t.getDescription()));
        }
    }
}
