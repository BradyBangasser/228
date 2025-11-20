package edu.iastate.cs2280.hw1;

/**
 * @author Brady Bangasser
 * This class represents a Reseller in the grid
 */
public class Reseller extends TownCell {
    // The character representing the state of the cell
    public static final char c = 'R';
    public Reseller(Town p, int r, int c) {
        super(p, r, c);
    }
    @Override
    public State who() {
        return State.RESELLER;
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
