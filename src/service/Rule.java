package service;

import data.Board;
import data.Location;
import data.Stone;

public interface Rule {
    public boolean isWin(Board board, Location loc, Stone stone);
}
