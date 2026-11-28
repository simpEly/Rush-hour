package org.example.service;

import java.io.IOException;
import java.util.Scanner;
import org.example.engine.GameFactory;
import org.example.model.SavedGame;
import org.example.model.Turn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Handles console selection of built-in levels and named saves. */
public class LevelSelector {
  private static final Logger logger = LoggerFactory.getLogger(LevelSelector.class);

  /** Returns the selected game, or null if input ends before a selection is made. */
  public static SavedGame selectGame(Scanner scanner) {
    int levelCount = 9;
    SavedGame savedGame = null;

    while (savedGame == null) {
      System.out.print("Choose a level (1-" + levelCount + "), or 0 to load saved game: ");

      if (!scanner.hasNextLine()) {
        logger.info("Input ended at level selection");
        return null;
      }
      int level;

      try {
        level = Integer.parseInt(scanner.nextLine().trim());
      } catch (NumberFormatException e) {
        logger.debug("Level selection was not an integer");
        System.out.println("Please enter a valid number.");
        continue;
      }

      if (level < 0 || level > levelCount) {
        logger.debug("Level selection out of range: {}", level);
        System.out.println("Invalid level. Please try again.");
        continue;
      }

      if (level == 0) {
        logger.debug("Player chose to load a named save");
        System.out.print("Enter saved game name: ");
        if (!scanner.hasNextLine()) {
          logger.info("Input ended before a saved game name was entered");
          return null;
        }
        String name = scanner.nextLine().trim();

        if (!name.matches("[a-zA-Z0-9_-]+")) {
          logger.debug("Rejected invalid save name");
          System.out.println("Invalid save name.");
          continue;
        }

        String path = "saves/" + name + ".txt";

        try {
          savedGame = GameFactory.loadGameFromFile(path);
        } catch (IOException | IllegalArgumentException e) {
          logger.warn("Could not load named save from {}", path, e);
          System.out.println("Cannot load saved game: " + e.getMessage());
        }
      } else {
        savedGame = handleLoadLevel(level);
        if (savedGame == null) {
          String choice = readFallbackChoice(scanner);
          if (choice == null) {
            logger.info("Input ended after level {} failed to load", level);
            return null;
          }
          if (choice.equals("1")) {
            logger.info("Playing the default board after level {} failed to load", level);
            return new SavedGame(GameFactory.createDefaultBoard(), Turn.HUMAN);
          }
          logger.debug("Returning to level selection after level {} failed to load", level);
        }
      }
    }

    return savedGame;
  }

  private static SavedGame handleLoadLevel(int level) {
    logger.debug("Player selected level {}", level);
    String path = "List of level/level" + level + ".txt";

    try {
      return GameFactory.loadGameFromFile(path);
    } catch (IOException | IllegalArgumentException e) {
      logger.warn("Could not load level {}", level, e);
      System.out.println("Cannot load level: " + e.getMessage());
      return null;
    }
  }

  private static String readFallbackChoice(Scanner scanner) {
    while (true) {
      System.out.println("1. Play default level");
      System.out.println("2. Choose another level");
      System.out.print("Your choice: ");

      if (!scanner.hasNextLine()) {
        return null;
      }
      String choice = scanner.nextLine().trim();

      if (choice.equals("1") || choice.equals("2")) {
        return choice;
      }

      logger.debug("Rejected invalid level fallback choice");
      System.out.println("Invalid choice.");
    }
  }
}
