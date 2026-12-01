package data;

public enum Stone {
    EMPTY,
    WHITE,
    BLACK;

    public boolean isEmpty() {
        return this == EMPTY;
    }
}
