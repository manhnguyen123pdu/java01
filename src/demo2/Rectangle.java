package demo2;

public class Rectangle {
	double width;
	double height;

	public Rectangle() {
		this.width = 0;
		this.height = 0;
	}

	public Rectangle(double width, double height) {
		this.width = width;
		this.height = height;
	}

	void getArea() {
		System.out.println("diện tích là: " + width * height);
	}

	void getPerimeter() {
		System.out.println(width + " " + height);
	}

}
