package edu.iastate.cs2280.hw2;

/**
 *  
 * @author Brady Bangasser
 *
 */

/**
 * 
 * This class executes four sorting algorithms: selection sort, insertion sort, mergesort, and
 * quicksort, over randomly generated integers as well integers from a file input. It compares the 
 * execution times of these algorithms on the same input. 
 *
 */

import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class CompareSorters 
{
	/**
	 * Repeatedly take integer sequences either randomly generated or read from files. 
	 * Use them as coordinates to construct points.  Scan these points with respect to their 
	 * median coordinate point four times, each time using a different sorting algorithm.  
	 * 
	 * @param args
	 **/
	public static void main(String[] args) throws FileNotFoundException {

		Scanner in = new Scanner(System.in);
		PointScanner[] scanners = new PointScanner[4];
		int input, i, len, tn = 0;
		String inFile;

		System.out.println("keys: 1 (random integers) 2 (file input) 3 (exit)");

		while (true) {
			System.out.printf("Trial %d: ", tn);
			try {
				input = in.nextInt();
			} catch (InputMismatchException err) {
				System.out.println("Invalid input");
				in.next();
				continue;
			}


			if (input > 3) {
				System.out.printf("'%d' is not a valid option\n", input);
				continue;
			}

			if (input == 3) {
				break;
			}

			while (true) {
				if (input == 1) {
					System.out.print("Enter number of random points: ");
					try {
						len = in.nextInt();
					} catch (InputMismatchException err) {
						System.out.println("Invalid input");
						in.next();
						continue;
					}

					System.out.println();

					if (len <= 0) {
						System.out.println("The Number of random points cannot be less than or equal to 0");
						continue;
					}

					Random rand = new Random();
					Point pts[] = CompareSorters.generateRandomPoints(len, rand);

					i = 0;
					while (i < Algorithm.values().length) {
						scanners[i] = new PointScanner(pts, Algorithm.values()[i]);
						scanners[i++].scan();
					}

					break;
				} else {
					System.out.print("File name: ");
					inFile = in.next();

					try {
						i = 0;

						while (i < Algorithm.values().length) {
							scanners[i] = new PointScanner(inFile, Algorithm.values()[i]);
							scanners[i++].scan();
						}

						break;
					} catch (FileNotFoundException err) {
						System.out.println("Error: " + err.getMessage());
					} catch (IllegalArgumentException err) {
						System.out.println("Invalid Input: " + err.getMessage());
					} catch (InputMismatchException err) {
						System.out.println("Invalid Input: " + err.getMessage());
					}
				}
			}

			System.out.println("\nalgorithm   size  time (ns)");
			System.out.println("----------------------------------");

			i = 0;
			while (i < Algorithm.values().length) {
				System.out.println(scanners[i++].stats());
			}

			System.out.println("----------------------------------\n");
			tn++;
		}
	}
	
	/**
	 * This method generates a given number of random points.
	 * The coordinates of these points are pseudo-random numbers within the range 
	 * [-50,50] � [-50,50]. Please refer to Section 3 on how such points can be generated.
	 * 
	 * @param numPts  	number of points
	 * @param rand      Random object to allow seeding of the random number generator
	 * @throws IllegalArgumentException if numPts < 1
	 */
	private static Point[] generateRandomPoints(int numPts, Random rand) throws IllegalArgumentException
	{
		int i;
		if (numPts < 1) {
			throw new IllegalArgumentException("numPts cannot be less than 1");
		}

		Point pts[] = new Point[numPts];

		for (i = 0; i < pts.length; i++) {
			pts[i] = new Point(rand.nextInt(101) - 50, rand.nextInt(101) - 50);
		}

		return pts;
	}
	
}
