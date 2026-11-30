package data;

public class Board {
    public static final int SIZE = 15;
    private Stone[][] grid;

    public Board() {
        this.grid = new Stone[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                this.grid[i][j] = Stone.EMPTY;
            }
        }
    }

    /* 시그니처 초안
    public Stone getStone(Location);
    public boolean isInBounds(Location);
    public boolean canPlace(Location);
    public boolean place(Location, Stone);
    public boolean isFull();
    public int countLine(방향enum);
    */
}
