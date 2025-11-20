package edu.iastate.cs2280.hw2;

/**
 * 
 * @author Brady Bangasser
 *
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;


/**
 * 
 * This class sorts all the points in an array of 2D points to determine a reference point whose x and y 
 * coordinates are respectively the medians of the x and y coordinates of the original points. 
 * 
 * It records the employed sorting algorithm as well as the sorting time for comparison. 
 *
 */
public class PointScanner  
{
	private Point[] points; 
	
	private Point medianCoordinatePoint;  // point whose x and y coordinates are respectively the medians of 
	                                      // the x coordinates and y coordinates of those points in the array points[].
	private Algorithm sortingAlgorithm;    
	
		
	protected long scanTime; 	       // execution time in nanoseconds. 
	
	/**
	 * This constructor accepts an array of points and one of the four sorting algorithms as input. Copy 
	 * the points into the array points[].
	 * 
	 * @param  pts  input array of points 
	 * @throws IllegalArgumentException if pts == null or pts.length == 0.
	 */
	public PointScanner(Point[] pts, Algorithm algo) throws IllegalArgumentException
	{
		if (pts == null || pts.length == 0) {
			throw new IllegalArgumentException("The supplied points are invalid");
		}

		this.sortingAlgorithm = algo;
		this.points = pts;
	}

	
	/**
	 * This constructor reads points from a file. 
	 * 
	 * @param  inputFileName
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException   if the input file contains an odd number of integers
	 */
	public PointScanner(String inputFileName, Algorithm algo) throws FileNotFoundException, InputMismatchException
	{
		int i;
		this.sortingAlgorithm = algo;

		ArrayList<Integer> ints = new ArrayList<>();
		File f = new File(inputFileName);
		Scanner fscnr = new Scanner(f);

		while (fscnr.hasNextInt()) {
			ints.add(fscnr.nextInt());
		}

		if ((ints.size() & 0x1) == 0x1) {
			throw new InputMismatchException("File contains an odd amount of integers");
		}

		this.points = new Point[ints.size() / 2];

		for (i = 0; i < ints.size(); i += 2) {
			this.points[i / 2] = new Point(ints.get(i), ints.get(i + 1));
		}
	}

	
	/**
	 * Carry out two rounds of sorting using the algorithm designated by sortingAlgorithm as follows:  
	 *    
	 *     a) Sort points[] by the x-coordinate to get the median x-coordinate. 
	 *     b) Sort points[] again by the y-coordinate to get the median y-coordinate.
	 *     c) Construct medianCoordinatePoint using the obtained median x- and y-coordinates.     
	 *  
	 * Based on the value of sortingAlgorithm, create an object of SelectionSorter, InsertionSorter, MergeSorter,
	 * or QuickSorter to carry out sorting.
	 * @return
	 */
	public void scan()
	{
		int x, y;
		long totalNS;

		AbstractSorter aSorter = switch (this.sortingAlgorithm) {
			case MergeSort -> new MergeSorter(this.points);
			case QuickSort -> new QuickSorter(this.points);
			case InsertionSort -> new InsertionSorter(this.points);
			case SelectionSort -> new SelectionSorter(this.points);
		};

		aSorter.setComparator(0);
		totalNS = System.nanoTime();
		aSorter.sort();
		totalNS = System.nanoTime() - totalNS;
		x = aSorter.getMedian().getX();
		aSorter.setComparator(1);
		this.scanTime = System.nanoTime();
		aSorter.sort();
		this.scanTime = System.nanoTime() - this.scanTime;
		y = aSorter.getMedian().getY();

		medianCoordinatePoint = new Point(x, y);

		this.scanTime += totalNS;
	}
	
	
	/**
	 * Outputs performance statistics in the format: 
	 * 
	 * <sorting algorithm> <size>  <time>
	 * 
	 * For instance, 
	 * 
	 * selection sort   1000	  9200867
	 * 
	 * Use the spacing in the sample run in Section 2 of the project description. 
	 */
	public String stats()
	{
		return String.format("%-17s %d %d", this.sortingAlgorithm.toString(), this.points.length, this.scanTime);
	}
	
	
	/**
	 * Write MCP after a call to scan(),  in the format "MCP: (x, y)"   The x and y coordinates of the point are displayed on the same line with exactly one blank space 
	 * in between. 
	 */
	@Override
	public String toString()
	{
		if (medianCoordinatePoint != null) return String.format("MCP: (%d, %d)", medianCoordinatePoint.getX(), medianCoordinatePoint.getY());
		return "MCP: (unknown, unknown)";
	}

	
	/**
	 *  
	 * This method, called after scanning, writes point data into a file by outputFileName. The format 
	 * of data in the file is the same as printed out from toString().  The file can help you verify 
	 * the full correctness of a sorting result and debug the underlying algorithm. 
	 * 
	 * @throws FileNotFoundException
	 */
	public void writeMCPToFile(String outputFileName) throws FileNotFoundException
	{
		PrintWriter writer = new PrintWriter(outputFileName);
		writer.write(this.toString());
		writer.close();
	}

	public Point[] getPoints() {
		return points;
	}
}
