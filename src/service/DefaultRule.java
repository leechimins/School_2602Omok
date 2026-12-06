package service;

import data.Board;
import data.Direction;
import data.Location;
import data.Stone;

public class DefaultRule implements Rule {
    @Override
    public boolean isWin(Board board, Location loc, Stone stone) {
        for (Direction d : Direction.values()) {
            if (board.countLine(loc, d, stone) >= 5){
                return true;
            }
        }
        return false;
    }
}
