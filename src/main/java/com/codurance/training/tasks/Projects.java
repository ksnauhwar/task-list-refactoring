package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Projects extends HashMap<String, Task> {

    private Map<String, Tasks> project = new LinkedHashMap<>();

    public Projects(Map<String, Tasks> project){
        this.project = project;
    }

    void formatProjects(Writer writer) throws IOException {
        for (Map.Entry<String, Tasks> projectEntry : this.project.entrySet()) {
            writer.write(projectEntry.getKey());
            writer.write("\n");

            projectEntry.getValue().format(writer);
        }
    }
}
