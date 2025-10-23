package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class Projects extends LinkedHashMap<String,Tasks>{

    Map<String, List<Task>> projects;
    void formatProject(Writer writer) throws IOException {
        for (Map.Entry<String, Tasks> task:this.entrySet()) {
            writer.write(task.getKey());
            writer.write("\n");
            task.getValue().format(writer);
        }
    }

}
