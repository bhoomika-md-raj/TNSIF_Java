package org.tnsif.cg.c2tc.statickeyworddemonstration;

//College Admission
class Student
{
	static String collegeName = "TNSIf";
	static int totalStudent = 0;
	String name;

	Student(String name){
		this.name = name;
		totalStudent++;
	}
 
	void show() {
		System.out.println("Name : "+name+" " + "& College Name : " + collegeName);
	}
}

public class StaticOnVariable {

	public static void main(String[] args) {
		Student student1 = new Student("Ravi");
		Student student2 = new Student("Meena");
		
		student1.show();
		student2.show();
		System.out.println("TotalStudents : " + student1.totalStudent);
		System.out.println("TotalStudents : " + Student.totalStudent); //to access static keyword we need to use class name
	}
	

}
