package service;

import data.Board;
import data.Location;
import data.Stone;

public class AIPlayer extends Player {
    public AIPlayer(String name, Stone color) {
        super(name, color);
    }

    @Override
    public boolean isHuman() {
        return false;
    }

    @Override
    public Location chooseMove(Board board) {
        // TODO
        return null;
    }
}
