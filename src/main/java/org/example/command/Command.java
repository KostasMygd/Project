package org.example.command;

import org.example.engine.GameState;

public interface Command {
    void execute(GameState state, String[] args);
}