package Exercice4;
	public class circle extends Shape {
	    private double radius;
	    public circle(double radius) {
	        this.radius = radius; }

	    public double area() {  return Math.PI * radius * radius;   }

	    public double perimeter() {
	        return 2 * Math.PI * radius;
	    }
}
