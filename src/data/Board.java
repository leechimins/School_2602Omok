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
        return isInBounds(loc.row, loc.col);
    }

    private boolean isInBounds(int row, int col) {
        return (0 <= row && row < SIZE && 0 <= col && col < SIZE);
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

    public int countLine(Location from, Direction dir, Stone stone) {
        int result = 1;
        int r = from.row + dir.down;
        int c = from.col + dir.right;

        while (isInBounds(r, c)) {
            if (grid[r][c] != stone) {
                break;
            }
            result++;
            r += dir.down;
            c += dir.right;
        }

        r = from.row - dir.down;
        c = from.col - dir.right;

        while (isInBounds(r, c)) {
            if (grid[r][c] != stone) {
                break;
            }
            result++;
            r -= dir.down;
            c -= dir.right;
        }

        return result;
    }
}
