package edu.iastate.cs2280.hw1;

/**
 * @author Brady Bangasser
 * This class represents a casual customer in the grid
 */
public class Casual extends TownCell {
    // The character representing the state of the class
    public static final char c = 'C';
    public Casual(Town p, int r, int c) {
        super(p, r, c);
    }
    @Override
    public State who() {
        return State.CASUAL;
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
