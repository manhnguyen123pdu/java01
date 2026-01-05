package demo2;

public class Student {
	String id;
	String name;
	int age;
	String major;
	
	Student(){
		this.id="001";
		this.name="";
		this.age= 0;
		this.major="";
	}
	Student(String id, String name, int age, String major){
		this.id=id;
		this.name =name;
		this.age= age;
		this.major = major;
	}
	
	void study() {
		System.out.println(name + "is study");
	}
	void takeExam(String subject) {
		System.out.println(name + "is take exam " + subject);
	}
}
