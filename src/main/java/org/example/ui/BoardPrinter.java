package org.example.ui;

import java.util.Locale;
import org.example.model.Board;
import org.example.model.Exit;
import org.example.model.Orientation;
import org.example.model.Position;
import org.example.model.Vehicle;

/** Renders a board and its exits as console text. */
public class BoardPrinter {
  /** Prints the exits followed by the numbered vehicle grid. */
  public void print(Board board) {
    for (Exit exit : board.getExits()) {
      String side = exit.getDirection().name().toLowerCase(Locale.ROOT);
      String coordinate =
              exit.getDirection().getOrientation() == Orientation.vertical
                      ? "column" : "row";

      System.out.println(
              "Exit "
                      + exit.getVehicleId()
                      + ": "
                      + coordinate
                      + " "
                      + exit.getCoordinate()
                      + " (starting at 0), "
                      + side);
    }

    // Print column numbers.
    System.out.print("    ");
    for (int column = 0; column < board.getColumn(); column++) {
      System.out.print(column + " ");
    }
    System.out.println();

    // Print row numbers and vehicle positions.
    for (int row = 0; row < board.getRow(); row++) {
      System.out.printf("%3d ", row);

      for (int column = 0; column < board.getColumn(); column++) {
        Vehicle vehicle = board.getVehicleAt(new Position(row, column));
        String cell = vehicle == null ? "." : vehicle.getId();

        System.out.print(cell);

        if (column < board.getColumn() - 1) {
          System.out.print(" ");
        }
      }

      System.out.println();
    }
  }
}
