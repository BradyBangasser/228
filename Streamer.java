package edu.iastate.cs2280.hw1;

public class Streamer extends TownCell {
    public Streamer(Town p, int r, int c) {
        super(p, r, c);
    }

    @Override
    public State who() {
        return State.STREAMER;
    }

    @Override
    public TownCell next(Town tNew) {
        throw new Exception("Not done yet");
        return null;
    }
}
