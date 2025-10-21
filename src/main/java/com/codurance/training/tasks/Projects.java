package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.*;

public class Projects{

    private final Map<String, Tasks> projects = new LinkedHashMap<>();

    void formatProjects(Writer writer) throws IOException {
        for (Map.Entry<String, Tasks> projectEntry : this.projects.entrySet()) {
            writer.write(projectEntry.getKey());
            writer.write("\n");

            projectEntry.getValue().format(writer);
        }
    }

    public void addProject(String name, ArrayList<Object> objects) {
        projects.put(name, new Tasks());
    }

    public Tasks getTask(String name){
        return projects.get(name);
    }

    public Map<String, Tasks> getAll(){
        return projects;
    }

}
