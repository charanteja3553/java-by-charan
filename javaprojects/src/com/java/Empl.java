package com.java;

public class Empl {

	int salary = 20000;
	static String company = "TCS";

	void display() {
		System.out.println(salary);
		System.out.println(company);
	}

	public static void main(String[] args) {

		Empl e = new Empl();
		Empl e1 = new Empl();

		e.display();
		company = "Infosys";
		e.salary = 30000;
		System.out.println("udated values");
		e.display();
		e1.display();

	}

}
