package edu.iastate.cs2280.hw1;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * @author Brady Bangasser
 *
 * The ISPBusiness class performs simulation over a grid 
 * plain with cells occupied by different TownCell types.
 *
 */
public class ISPBusiness {

	static int inter = 0;
	
	/**
	 * Returns a new Town object with updated grid value for next billing cycle.
	 * @param tOld: old/current Town object.
	 * @return: New town object.
	 */
	public static Town updatePlain(Town tOld) {
		return tOld.next();
	}
	
	/**
	 * Returns the profit for the current state in the town grid.
	 * @param town
	 * @return
	 */
	public static int getProfit(Town town) {
		// could of done this with a nested loop but that's ok
		return Arrays.stream(town.grid).mapToInt(row -> Arrays.stream(row).mapToInt(cell -> cell.who() == State.CASUAL ? 1 : 0).sum()).sum();
	}

	/**
	 * This method gets the next State of a cell based on the rules specified in the HW1 Documentation
	 * @param newTown The next Town Object
	 * @param cell The current Town's cell
	 * @return The new cell
	 */
	public static TownCell next(Town newTown, TownCell cell) {
		int census[] = new int[5];
		cell.census(census);

		if (cell.who() != State.RESELLER && cell.who() != State.OUTAGE && census[State.EMPTY.ordinal()] + census[State.OUTAGE.ordinal()] <= 1) {
			return new Reseller(newTown, cell.row, cell.col);
		}

		switch (cell.who()) {
			case State.CASUAL: {
				if (census[State.RESELLER.ordinal()] > 0) return new Outage(newTown, cell.row, cell.col);
				if (census[State.STREAMER.ordinal()] > 0) return new Streamer(newTown, cell.row, cell.col);
				break;
			}

			case State.STREAMER: {
				if (census[State.RESELLER.ordinal()] > 0) return new Outage(newTown, cell.row, cell.col);
				if (census[State.OUTAGE.ordinal()] > 0) return new Outage(newTown, cell.row, cell.col);
				break;
			}

			case State.RESELLER: {
				if (census[State.CASUAL.ordinal()] <= 3 || census[State.EMPTY.ordinal()] >= 3) return new Empty(newTown, cell.row, cell.col);
				break;
			}

			case State.OUTAGE: {
				return new Empty(newTown, cell.row, cell.col);
			}

			case State.EMPTY: {
				return new Casual(newTown, cell.row, cell.col);
			}
		}

		if (census[State.CASUAL.ordinal()] >= 5) {
			return new Streamer(newTown, cell.row, cell.col);
		}

		return TownCell.fromState(newTown, cell.row, cell.col, cell.who());
	}
	

	/**
	 *  Main method. Interact with the user and ask if user wants to specify elements of grid
	 *  via an input file (option: 1) or wants to generate it randomly (option: 2).
	 *  
	 *  Depending on the user choice, create the Town object using respective constructor and
	 *  if user choice is to populate it randomly, then populate the grid here.
	 *  
	 *  Finally: For 12 billing cycle calculate the profit and update town object (for each cycle).
	 *  Print the final profit in terms of %. You should print the profit percentage
	 *  with two digits after the decimal point:  Example if profit is 35.5600004, your output
	 *  should be:
	 *
	 *	35.56%
	 *  
	 * Note that this method does not throw any exception, so you need to handle all the exceptions
	 * in it.
	 * 
	 * @param args
	 * 
	 */
	public static void main(String []args) {
		int opt = -1, i, periodProfit = 0, profit = 0, potentialProfit;
		Town town = null;
		Scanner scrn = new Scanner(System.in);
		while (true) {
			System.out.println("How to populate grid (type 1 or 2): 1: from a file. 2: randomly with seed");

			opt = scrn.nextInt();

			if (opt == 1) {
				// Clear stdin
				scrn.nextLine();
				while (true) {
					System.out.println("Please enter file path:");
					String path = scrn.nextLine();

					try {
						town = new Town(path);
						break;
					} catch (FileNotFoundException err) {
						System.out.println("That file doesn't exist!");
					} catch (Exception err) {
						System.out.print("Error: ");
						System.out.println(err.getMessage());
					}
				}

				break;
			} else if (opt == 2) {
				int rows, columns, seed;
				while (true) {
					System.out.println("Provide rows, cols and seed integer separated by spaces: ");

					try {
						rows = scrn.nextInt();
						columns = scrn.nextInt();
						seed = scrn.nextInt();

						town = new Town(rows, columns);
						town.randomInit(seed);
						break;
					} catch (InputMismatchException err) {
						System.out.println("Invalid input");
						scrn.nextLine();
					}
				}
				break;
			}
		}
		scrn.close();

		potentialProfit = town.getWidth() * town.getLength() * 12;

		periodProfit = ISPBusiness.getProfit(town);
		profit += periodProfit;

		for (i = 1; i < 12; i++) {
			town = town.next();
			periodProfit = ISPBusiness.getProfit(town);
			profit += periodProfit;
		}

		System.out.printf("%.02f%%\n", ((double) profit / potentialProfit) * 100);
	}
}
