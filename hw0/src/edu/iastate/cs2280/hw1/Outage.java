package edu.iastate.cs2280.hw1;

/**
 * @author Brady Bangasser
 * This class represents an outage in the grid
 */
public class Outage extends TownCell {
    // The character representing the state
    public static final char c = 'O';
    public Outage(Town p, int r, int c) {
        super(p, r, c);
    }
    @Override
    public State who() {
        return State.OUTAGE;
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
