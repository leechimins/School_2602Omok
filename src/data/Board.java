package data;

public class Board {
    public static final int SIZE = 15;
    private final Stone[][] grid;
    private int emptyCount;

    public Board() {
        this.emptyCount = SIZE * SIZE;
        this.grid = new Stone[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                this.grid[i][j] = Stone.EMPTY;
            }
        }
    }

    public Stone getStone(Location loc) {
        return grid[loc.row][loc.col];
    }

    public boolean isInBounds(Location loc) {
        return (0 <= loc.row && loc.row < SIZE && 0 <= loc.col && loc.col < SIZE);
    }

    public boolean canPlace(Location loc) {
        return (isInBounds(loc) && getStone(loc).isEmpty());
    }

    public boolean place(Location loc, Stone stone) {
        if (stone.isEmpty()){
            return false;
        }
        if (canPlace(loc)) {
            emptyCount--;
            grid[loc.row][loc.col] = stone;
            return true;
        }
        return false;
    }

    public boolean isFull() {
        return emptyCount == 0;
    }

    /* 시그니처 초안
    public int countLine(방향enum);
    */
}
