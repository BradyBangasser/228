package edu.iastate.cs2280.hw1;

/**
 * @author Brady Bangasser
 */
public class Streamer extends TownCell {
    public static final char c = 'S';
    public Streamer(Town p, int r, int c) {
        super(p, r, c);
    }

    @Override
    public State who() {
        return State.STREAMER;
    }

    public char getChar() { return Streamer.c; }

    @Override
    public TownCell next(Town tNew) {
        return ISPBusiness.next(tNew, this);
    }
}
