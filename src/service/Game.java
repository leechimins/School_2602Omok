package service;

import data.Board;
import data.Location;
import data.Stone;

public class Game {
    private final Board board;
    private final Player p1;
    private final Player p2;
    private final Rule rule;
    private Player current;
    private Location lastLoc;
    private State state;

    public Game(Player p1, Player p2) {
        board = new Board();
        this.p1 = p1;
        this.p2 = p2;
        rule = new DefaultRule();
        current = this.p1;
        lastLoc = null;
        state = State.PLAYING;
    }

    public State getState() {
        return state;
    }

    public Player getCurrent() {
        return current;
    }

    public Location getLastLoc() {
        return lastLoc;
    }

    public Stone getStone(Location loc) {
        return board.getStone(loc);
    }

    public void play(Location loc) throws InvalidMoveException {
        if (state != State.PLAYING) {
            throw new InvalidMoveException("이미 끝난 게임입니다.");
        }

        if (current.isAI()) {
            throw new InvalidMoveException("AI 차례입니다.");
        }

        if (!board.place(loc, current.color)) {
            throw new InvalidMoveException("놓을 수 없는 곳입니다.");
        }
        lastLoc = loc;

        if (rule.isWin(board, loc)) {
            state = switch (current.color) {
                case BLACK -> State.BLACK_WIN;
                case WHITE -> State.WHITE_WIN;
                default -> State.PLAYING;
            };
        }

        if (state == State.PLAYING && board.isFull()) {
            state = State.DRAW;
        }

        if (state == State.PLAYING) {
            current = (current == p1) ? p2 : p1;
        }
    }
}
