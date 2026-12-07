package org.example.model;

/** The board state and the side due to move next. */
public record SavedGame(Board board, Turn turn) {}
