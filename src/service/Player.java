package service;

import data.Board;
import data.Location;
import data.Stone;

public abstract class Player {
    public final String name;
    public final Stone color;

    public Player(String name, Stone color) {
        this.name = name;
        this.color = color;
    }

    public abstract boolean isHuman();
    // AI 전용, 추후 Human과 AI를 Player에 담기 위한 용도
    public abstract Location chooseMove(Board board);
}
