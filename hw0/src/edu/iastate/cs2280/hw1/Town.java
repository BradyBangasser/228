package edu.iastate.cs2280.hw1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


/**
 *  @author Brady Bangasser
 *	This class repressents an internet grid of a town
 */
public class Town {
	
	private int length, width;  //Row and col (first and second indices)
	public TownCell[][] grid;
	
	/**
	 * Constructor to be used when user wants to generate grid randomly, with the given seed.
	 * This constructor does not populate each cell of the grid (but should assign a 2D array to it).
	 * @param length
	 * @param width
	 */
	public Town(int length, int width) {
		grid = new TownCell[length][width];
		this.length = length;
		this.width = width;
	}
	
	/**
	 * Constructor to be used when user wants to populate grid based on a file.
	 * Please see that it simple throws FileNotFoundException exception instead of catching it.
	 * Ensure that you close any resources (like file or scanner) which is opened in this function.
	 * @param inputFileName The name of the file
	 * @throws FileNotFoundException if the file is not found
	 * @throws Exception if fromChar fails
	 */
	public Town(String inputFileName) throws FileNotFoundException, Exception {
		int i, j;
		File inputFile = new File(inputFileName);
		Scanner scrn = new Scanner(inputFile);

		// "You need not worry about validating the values of rows and columns input by the user.
		//	We are assuming that user is only providing positive integers for these."
		length = scrn.nextInt();
		width = scrn.nextInt();

		grid = new TownCell[length][width];

        scrn.nextLine();

		// This could be better
        for (i = 0; i < length; i++) {
            String line[] = scrn.nextLine().split(" ");
			for (j = 0; j < line.length; j++) {
				grid[i][j] = TownCell.fromChar(this, i, j, line[j].charAt(0));
			}
        }

		scrn.close();
    }

    /**
     * Returns width of the grid.
     * @return
	 */
	public int getWidth() {
		return width;
	}
	
	/**
	 * Returns length of the grid.
	 * @return
	 */
	public int getLength() {
		return length;
	}

	/**
	 * Initialize the grid by randomly assigning cell with one of the following class object:
	 * Casual, Empty, Outage, Reseller OR Streamer
	 */
	public void randomInit(int seed) {
		int i, j;
		Random rand = new Random(seed);

		for (i = 0; i < length; i++) {
			for (j = 0; j < width; j++) {
				this.grid[i][j] = TownCell.fromState(this, i, j, State.values()[rand.nextInt(5)]);
			}
		}
	}

	/**
	 * This method gets the next town based on the current state
	 * @return New Town
	 */
	public Town next() {
		int i, j;
		Town newTown = new Town(length, width);
		for (i = 0; i < length; i++) {
			for (j = 0; j < width; j++) {
				newTown.grid[i][j] = this.grid[i][j].next(newTown);
			}
		}

		return newTown;
	}

	/**
	 * Gets all the neighbors of the cell specified
	 *
	 * @param townCell The cell
	 * @return Array of neighboring TownCells
	 * @throws NullPointerException if townCell is null
	 */
	public TownCell[] getCellNeighbors(TownCell townCell) {
		if (townCell == null) throw new NullPointerException("getCellNeighbors: townCell mustn't be null");
		int i, j, columnStart, columnEnd;
		ArrayList<TownCell> neighbors = new ArrayList<TownCell>();

		columnStart = (townCell.col >= 1) ? townCell.col - 1 : 0;
		columnEnd = (townCell.col + 1 >= this.width) ? this.width - 1 : townCell.col + 1;

		// This algorithm can be improved moving the row out of bounds calculation outside the loop, but that's a project for a different day
		for (i = -1; i < 2; i++) {
			if (townCell.row + i < 0 || townCell.row + i > (this.length - 1)) {
				continue;
			}

			for (j = columnStart; j < columnEnd + 1; j++) {
				if (townCell.col == j && i == 0) continue;
				neighbors.add(this.grid[townCell.row + i][j]);
			}
		}

		return neighbors.toArray(new TownCell[0]);
	}
	
	/**
	 * Output the town grid. For each square, output the first letter of the cell type.
	 * Each letter should be separated either by a single space or a tab.
	 * And each row should be in a new line. There should not be any extra line between 
	 * the rows.
	 */
	@Override
	public String toString() {
        StringBuilder strBuilder = new StringBuilder();

        for (TownCell[] cells : grid) {
            for (TownCell cell : cells) {
                strBuilder.append(cell.getChar());
                strBuilder.append(' ');
            }
            strBuilder.append('\n');
        }
        
		return strBuilder.toString();
	}
}
