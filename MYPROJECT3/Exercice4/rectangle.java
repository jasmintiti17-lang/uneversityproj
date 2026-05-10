package Exercice4;
	public class rectangle extends Shape {

	    private double length;
	    private double width;

	    public rectangle(double length, double width) {
	        this.length = length;
	        this.width = width;    }

	    public double area() {
	        return length * width;  }

	    public double perimeter() {   return 2 * (length + width);
	    }
}
