package org.example.engine;

import org.example.command.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class GameEngine {

    private GameState state;
    private Map<String, Command> commands = new HashMap<>();

    public GameEngine(GameState state) {
        this.state = state;

        commands.put("look", new LookCommand());
        commands.put("go", new GoCommand());
        commands.put("goto", new GoCommand());
        commands.put("take", new TakeCommand());

        commands.put("inventory", new InventoryCommand());
        commands.put("inv", new InventoryCommand());
        commands.put("i", new InventoryCommand());

        commands.put("unlock", new UnlockCommand());

        // Εντολή Βοήθειας

        commands.put("help", new HelpCommand());
        commands.put("commands", new HelpCommand());
        commands.put("?", new HelpCommand());
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the game!");
        System.out.println(state.getCurrentRoom().getDescription());

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            if (input.isEmpty()) {
                continue;
            }

            String[] parts = input.split(" ");
            String commandName = parts[0].toLowerCase();

            String[] args = new String[parts.length - 1];
            for (int i = 1; i < parts.length; i++) {
                args[i - 1] = parts[i];
            }

            Command command = commands.get(commandName);

            if (command != null) {
                command.execute(state, args);
            } else {
                System.out.println("Unknown command.");
            }
        }
    }
}