package data;

public enum Direction {
    VERT(1, 0),
    HORI(0, 1),
    DIAG(1, 1),
    ANDI(-1, 1);

    public final int down;
    public final int right;

    Direction(int down, int right) {
        this.down = down;
        this.right = right;
    }
}
