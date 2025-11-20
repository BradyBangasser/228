package edu.iastate.cs2280.hw1;

/**
 * 
 * @author Brady Bangasser
 *	Also provide appropriate comments for this class
 *  The TownCell class represents one cell of an Internet grid of a Town
 */
public abstract class TownCell {
	/**
	 * The town it represents
	 */
	protected Town plain;
	/**
	 * Row in the town grid
	 */
	protected int row;
	/**
	 * Column in town grid
	 */
	protected int col;
	
	// constants to be used as indices.
	protected static final int RESELLER = 0;
	protected static final int EMPTY = 1;
	protected static final int CASUAL = 2;
	protected static final int OUTAGE = 3;
	protected static final int STREAMER = 4;
	
	public static final int NUM_CELL_TYPE = 5;
	
	//Use this static array to take census.
	public static final int[] nCensus = new int[NUM_CELL_TYPE];

	/**
	 * Constructor for cell
	 * @param p The Town it's apart of
	 * @param r The row it's in
	 * @param c The Column it's in
	 */
	public TownCell(Town p, int r, int c) {
		plain = p;
		row = r;
		col = c;
	}
	
	/**
	 * Checks all neigborhood cell types in the neighborhood.
	 * Refer to homework pdf for neighbor definitions (all adjacent
	 * neighbors excluding the center cell).
	 * Use who() method to get who is present in the neighborhood
	 *  
	 * @param counts of all customers
	 */
	public void census(int nCensus[]) {
		// zero the counts of all customers
		nCensus[RESELLER] = 0; 
		nCensus[EMPTY] = 0; 
		nCensus[CASUAL] = 0; 
		nCensus[OUTAGE] = 0; 
		nCensus[STREAMER] = 0; 

		for (TownCell cell : this.plain.getCellNeighbors(this)) {
			nCensus[cell.who().ordinal()]++;
		}
	}

	/**
	 * Gets the identity of the cell.
	 * 
	 * @return State
	 */
	public abstract State who();

	/**
	 * Determines the cell type in the next cycle.
	 * 
	 * @param tNew: town of the next cycle
	 * @return TownCell
	 */
	public abstract TownCell next(Town tNew);

    /**
     * Creates a TownCell from a character
     * @param p: The Town
     * @param r: The row
     * @param c: The column
     * @param cc: The character
     * @return TownCell or null if not a valid character (not handled due to specifications)
     */
    public static TownCell fromChar(Town p, int r, int c, char cc) {
        return switch (cc) {
            case Streamer.c -> new Streamer(p, r, c);
            case Casual.c -> new Casual(p, r, c);
            case Outage.c -> new Outage(p, r, c);
            case Empty.c -> new Empty(p, r, c);
            case Reseller.c -> new Reseller(p, r, c);
            default -> null;
        };

    }

	/**
	 * Gets the character that represents the state of the cell
	 * @returns char that represents the state of the cell
	 */
	public abstract char getChar();

	/**
	 * Create a TownCell from a State
	 * @param p The Town it's apart of
	 * @param r The Row it's in
	 * @param c The Column it's in
	 * @param state The State of the Cell
	 * @return The respective TownCell descendant
	 */
    public static TownCell fromState(Town p, int r, int c, State state) {
        return switch (state) {
            case State.STREAMER -> new Streamer(p, r, c);
            case State.CASUAL -> new Casual(p, r, c);
            case State.RESELLER -> new Reseller(p, r, c);
            case State.OUTAGE -> new Outage(p, r, c);
            case State.EMPTY -> new Empty(p, r, c);
        };

    }
}
