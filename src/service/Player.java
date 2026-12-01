package service;

import data.Location;
import data.Stone;

public abstract class Player {
    public final String name;
    public final Stone color;

    public Player(String name, Stone color) {
        this.name = name;
        this.color = color;
    }
}
