package edu.iastate.cs2280.hw1;

/**
 * @author Brady Bangasser
 * This class represents an empty space in the grid
 */
public class Empty extends TownCell {
    // The character representing the State
    public static final char c = 'E';
    public Empty(Town p, int r, int c) {
        super(p, r, c);
    }
    @Override
    public State who() {
        return State.EMPTY;
    }

    @Override
    public TownCell next(Town tNew) {
        return ISPBusiness.next(tNew, this);
    }

    @Override
    public char getChar() {
        return c;
    }
}
