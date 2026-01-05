package QLDSSV;

public class Student {
	private String id;
	private String name;
	private int age;
	private double gpa;

	public Student(String id, String name, int age, double gpa) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.gpa = gpa;
	}

	public void display() {
		System.out.printf("%-10s %-20s %-5d %-5.2f\n", id, name, age, gpa);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getId() {
		return id;
	}

	public double getGpa() {
		return gpa;
	}
	


}
