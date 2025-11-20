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
 * This class implements selection sort.   
 *
 */

public class SelectionSorter extends AbstractSorter
{
	// Other private instance variables if you need ... 
	
	/**
	 * Constructor takes an array of points.  It invokes the superclass constructor, and also 
	 * set the instance variables algorithm in the superclass.
	 *  
	 * @param pts  
	 */
	public SelectionSorter(Point[] pts)  
	{
		super(pts);
		super.algorithm = "SelectionSort";
	}	

	
	/** 
	 * Apply selection sort on the array points[] of the parent class AbstractSorter.  
	 * 
	 */
	@Override 
	public void sort()
	{
		// Selection sort
		int i, j, lowi;
		Point tmp;

		for (i = 0; i < points.length; i++) {
			lowi = i;

			for (j = i + 1; j < points.length; j++) {
				if (this.pointComparator.compare(points[lowi], points[j]) > 0) {
					lowi = j;
				}
			}

			if (lowi != i) {
				tmp = points[lowi];
				points[lowi] = points[i];
				points[i] = tmp;
			}
		}
	}
}
