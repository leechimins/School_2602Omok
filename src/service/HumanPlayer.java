package service;

import data.Board;
import data.Location;
import data.Stone;

public class HumanPlayer extends Player {
    public HumanPlayer(String name, Stone color) {
        super(name, color);
    }

    @Override
    public boolean isHuman() {
        return true;
    }

    @Override
    public Location chooseMove(Board board) {
        throw new UnsupportedOperationException("사람은 이 함수를 쓰지 않습니다.");
    }
}
