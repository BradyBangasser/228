package edu.iastate.cs2280.hw2;

import java.io.FileNotFoundException;
import java.lang.NumberFormatException; 
import java.lang.IllegalArgumentException; 
import java.util.InputMismatchException;

/**
 *  
 * @author Brady Bangasser
 *
 */

/**
 * 
 * This class implements the mergesort algorithm.   
 *
 */

public class MergeSorter extends AbstractSorter
{
	// Other private instance variables if needed
	
	/** 
	 * Constructor takes an array of points.  It invokes the superclass constructor, and also 
	 * set the instance variables algorithm in the superclass.
	 *  
	 * @param pts   input array of integers
	 */
	public MergeSorter(Point[] pts) 
	{
		super(pts);
		super.algorithm = "MergeSort";
	}


	/**
	 * Perform mergesort on the array points[] of the parent class AbstractSorter. 
	 * 
	 */
	@Override 
	public void sort()
	{
		mergeSortRec(points);
	}

	
	/**
	 * This is a recursive method that carries out mergesort on an array pts[] of points. One 
	 * way is to make copies of the two halves of pts[], recursively call mergeSort on them, 
	 * and merge the two sorted subarrays into pts[].   
	 * 
	 * @param pts	point array 
	 */
	private void mergeSortRec(Point[] pts)
	{
		// No need to check if pts is null, because it is only called in sort, which will only provide non null values
		if (pts.length <= 1) return;

		int half = pts.length / 2, i, j;

		Point pts0[] = new Point[half];
		Point pts1[] = new Point[pts.length - half];

		for (i = 0; i < half; i++) {
			pts0[i] = pts[i];
		}

		for (; i < pts.length; i++) {
			pts1[i - half] = pts[i];
		}

		mergeSortRec(pts0);
		mergeSortRec(pts1);

		j = 0;
		i = 0;

		while (j < pts0.length || i < pts1.length) {
			if (j >= pts0.length) {
				pts[j + i] = pts1[i++];
			} else if (i >= pts1.length) {
				pts[i + j] = pts0[j++];
			} else {
				pts[j + i] = (pointComparator.compare(pts0[j], pts1[i]) < 0) ? pts0[j++] : pts1[i++];
			}
		}
	}
}