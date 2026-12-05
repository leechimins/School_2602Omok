package data;

public enum Stone {
    EMPTY,
    WHITE,
    BLACK;

    public boolean isEmpty() {
        return this == EMPTY;
    }

    public Stone other() {
        switch (this) {
            case WHITE:
                return BLACK;
            case BLACK:
                return WHITE;
            default:
                return EMPTY;
        }
    }
}

