package org.example.model;

/** A sliding vehicle with a fixed orientation and length. */
public class Vehicle {
  private final String id;
  private final int length;
  private final Orientation orientation;
  private Position position;
  private final boolean hero;

  /** Creates a vehicle at its initial position, with a length of at least two cells. */
  public Vehicle(String id, int length, Orientation orientation, Position position, boolean hero) {
    if (id == null || !id.matches("\\S+")) {
      throw new IllegalArgumentException("Vehicle ID must not be empty or contain whitespace");
    }
    if (length <= 1) {
      throw new IllegalArgumentException("Vehicle length must be longer than 1");
    }
    if (orientation == null || position == null) {
      throw new IllegalArgumentException("Vehicle orientation and position are required");
    }
    this.id = id;
    this.length = length;
    this.orientation = orientation;
    this.position = position;
    this.hero = hero;
  }

  public String getId() {
    return id;
  }

  public int getLength() {
    return length;
  }

  public Orientation getOrientation() {
    return orientation;
  }

  public Position getPosition() {
    return position;
  }

  public boolean isHero() {
    return hero;
  }

  /** Updates the position after the board has validated a move. */
  public void setPosition(Position position) {
    if (position == null) {
      throw new IllegalArgumentException("Vehicle position is required");
    }
    this.position = position;
  }
}
