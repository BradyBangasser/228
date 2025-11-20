 package edu.iastate.cs2280.hw2;

 import java.util.Comparator;

 /**
 *  
 * @author Brady Bangasser
 *
 */

public class Point implements Comparable<Point>
{
	private int x; 
	private int y;
	
	public static boolean xORy;  // compare x coordinates if xORy == true and y coordinates otherwise 
	                             // To set its value, use Point.xORy = true or false. 
	
	public Point()  // default constructor
	{
		// x and y get default value 0
		x = 0;
		y = 0;
		xORy = true;
	}
	
	public Point(int x, int y)
	{
		this.x = x;  
		this.y = y;
		xORy = true;
	}
	
	public Point(Point p) { // copy constructor
		x = p.getX();
		y = p.getY();
		xORy = true;
	}

	public int getX()   
	{
		return x;
	}
	
	public int getY()
	{
		return y;
	}
	
	/** 
	 * Set the value of the static instance variable xORy. 
	 * @param xORy
	 */
	public static void setXorY(boolean xORy)
	{
		Point.xORy = xORy;
	}
	
	
	@Override
	public boolean equals(Object obj)
	{
		if (obj == null || obj.getClass() != this.getClass())
		{
			return false;
		}
    
		Point other = (Point) obj;
		return x == other.x && y == other.y;   
	}

	/**
	 * Compare this point with a second point q depending on the value of the static variable xORy 
	 * @param 	q 
	 * @return  -1  if (xORy == true && (this.x < q.x || (this.x == q.x && this.y < q.y))) 
	 *                || (xORy == false && (this.y < q.y || (this.y == q.y && this.x < q.x)))
	 * 		    0   if this.x == q.x && this.y == q.y)  
	 * 			1	otherwise 
	 */
	public int compareTo(Point q)
	{
		// What to do if point is null
		if ((xORy && (this.x < q.x || (this.x == q.x && this.y < q.y))) || ((!xORy && (this.y < q.y || (this.y == q.y && this.x < q.x))))) {
			return -1;
		} else if (this.x == q.x && this.y == q.y) {
			return 0;
		} else {
			return 1;
		}
	}
	
	
	/**
	 * Output a point in the standard form (x, y). 
	 */
	@Override
    public String toString() 
	{
		return String.format("(%d, %d)", this.x, this.y);
	}
}

 /**
  * X Comparator, compares the X coords of points
  */
 class PointXComparator implements Comparator<Point> {
	 /**
	  * Compares the x coord of o1 to the x coord of o2
	  * @param o1 the first object to be compared.
	  * @param o2 the second object to be compared.
	  * @return int
	  */
	@Override
	public int compare(Point o1, Point o2) {
		if (o1 == null || o2 == null) {
			throw new NullPointerException("o1 or o2 is null");
		}

		Point.setXorY(true);
		return o1.compareTo(o2);
	}
}

 /**
  * Y Comparator, compares the Y coords of points
  */
 class PointYComparator implements Comparator<Point> {
	 /**
	  * Compares the y coord of o1 to the y coord of o2
	  * @param o1 the first object to be compared.
	  * @param o2 the second object to be compared.
	  * @return int
	  */
	 @Override
	 public int compare(Point o1, Point o2) {
		 if (o1 == null || o2 == null) {
			 throw new NullPointerException("o1 or o2 is null");
		 }

		 Point.setXorY(false);
		 return o1.compareTo(o2);
	 }
 }