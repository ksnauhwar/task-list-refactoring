package com.codurance.training.tasks;

public interface Command {
    void execute(String args) throws Exception;
}
