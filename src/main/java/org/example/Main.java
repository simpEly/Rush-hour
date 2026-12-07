package org.example;

import java.util.Scanner;
import org.example.database.PlayerRepository;
import org.example.model.SavedGame;
import org.example.service.Game;
import org.example.service.LevelSelector;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Starts the console application and coordinates initial player and level selection. */
public class Main {
  private static final Logger logger = LoggerFactory.getLogger(Main.class);

  /** Runs one game session using standard input. */
  public static void main(String[] args) {
    logger.info("Application starting");
    try {
      Scanner scanner = new Scanner(System.in);

      PlayerRepository repository = new PlayerRepository();
      repository.createTable();

      System.out.print("Enter your name: ");
      String playerName = "";
      while (scanner.hasNextLine()) {
        playerName = scanner.nextLine().trim();
        if (!playerName.isEmpty()) {
          break;
        }
        System.out.print("Name cannot be empty. Enter your name: ");
      }
      if (playerName.isEmpty()) {
        logger.info("Input ended before a player name was entered");
        return;
      }

      repository.showHighScores();

      SavedGame savedGame = LevelSelector.selectGame(scanner);
      if (savedGame == null) {
        return;
      }

      Game game = new Game(savedGame, scanner, playerName, repository);
      game.start();
    } finally {
      logger.info("Application shutting down");
    }
  }
}
