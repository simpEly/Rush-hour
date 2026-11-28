package org.example.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.example.model.Board;
import org.example.model.Move;
import org.example.model.Orientation;
import org.example.model.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Chooses moves randomly from the legal options on the board. */
public class ComputerPlayer {
  private static final Logger logger = LoggerFactory.getLogger(ComputerPlayer.class);

  private final Random random;

  public ComputerPlayer() {
    this(new Random());
  }

  public ComputerPlayer(Random random) {
    this.random = random;
  }

  /** Chooses a movable vehicle and a legal step count, or returns null if blocked. */
  public Move chooseMove(Board board) {
    List<Vehicle> movableVehicles = new ArrayList<>();
    for (Vehicle vehicle : board.getVehicles()) {
      if (!findLegalSteps(board, vehicle).isEmpty()) {
        movableVehicles.add(vehicle);
      }
    }
    if (movableVehicles.isEmpty()) {
      logger.debug("Computer found no legal move");
      return null;
    }

    Vehicle vehicle = movableVehicles.get(random.nextInt(movableVehicles.size()));
    List<Integer> steps = findLegalSteps(board, vehicle);
    int chosenSteps = steps.get(random.nextInt(steps.size()));
    logger.debug(
        "Computer selected {} by {} steps from {} movable vehicles and {} legal steps for that"
            + " vehicle",
        vehicle.getId(),
        chosenSteps,
        movableVehicles.size(),
        steps.size());
    return new Move(vehicle, chosenSteps);
  }

  /** Checks whether any vehicle has a legal move. */
  public boolean hasLegalMove(Board board) {
    for (Vehicle vehicle : board.getVehicles()) {
      if (!findLegalSteps(board, vehicle).isEmpty()) {
        return true;
      }
    }
    return false;
  }

  private List<Integer> findLegalSteps(Board board, Vehicle vehicle) {
    List<Integer> steps = new ArrayList<>();
    boolean vertical = vehicle.getOrientation() == Orientation.vertical;
    int start = vertical ? vehicle.getPosition().getRow() : vehicle.getPosition().getColumn();
    int limit = vertical ? board.getRow() : board.getColumn();
    // Include exactly enough movement to exit completely on either side.
    for (int step = -start - vehicle.getLength(); step <= limit - start; step++) {
      if (board.canMoveVehicle(vehicle, step)) {
        steps.add(step);
      }
    }
    return steps;
  }
}
