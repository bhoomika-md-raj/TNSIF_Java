package org.tnsif.cg.c2tc.practice;

import java.util.List;

public class StreamApiPractice {
	
	record Employee(String name , String department, double salary, List<String> skills) {};

	public static void main(String[] args) {
		List<Employee> employees = List.of(
				new Employee("Aarav", "Engineering", 85000, List.of("Java", "Spring")),
				new Employee("Diya", "Engineering", 67000, List.of("Java", "HTML" )),
				new Employee("Shreya", "Marketing", 78000, List.of("SEO", "Content")),
				new Employee("Arjun", "HR", 55000, List.of("Recruiting")));
				
		List<String> HighEarners = employees.stream()
				
				//.filter(e -> e.department().equals("Engineering"))
				.filter(e -> e.salary() > 50000)   // used record here so, name(), department() we need to use () -> compiler considers as a method
				//.map(Employee :: name)
				.map(e -> e.name() + " - "+ e.salary)
				.sorted()
				.toList();
		
		System.out.println(HighEarners);
						
						
	}

}
