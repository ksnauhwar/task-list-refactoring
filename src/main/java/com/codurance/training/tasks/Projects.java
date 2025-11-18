package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.*;

public class Projects extends LinkedHashMap<String,Tasks>{


    void formatProjects(Writer writerProject) throws IOException {
        for (Map.Entry<String, Tasks> task : this.entrySet()) {
            writerProject.write(task.getKey());
            writerProject.write("\n");
            task.getValue().format(writerProject);
        }
    }
}
