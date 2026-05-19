package com.aspectjump.programming.examples.program2;

import java.util.Optional;

public class Person {

	private String name;
	private int age = 18;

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

	public static void main(String[] args) {
		Optional<Person> p = Optional.empty();
		//		p.setName("Aspect");
		//		p.setAge(25);
		//		System.out.println(p.getName() + " : " + p.getAge());
		//		int number = 100;
		//		double decimal = 100.99;
		
		if(!p.isPresent()) {
			p = Optional.of(new Person());
			p.get().sampleSwitch("D");
			p.get().sampleSwitchInt(1);	
			
			System.out.println(5 < 3);
			
			boolean isTrue = true;
			System.out.println(isTrue);
			
			p.get().setAge(20);
			if (p.get().getAge() > 19) {
				p.get().setName("Aspect");
				System.out.println(p.get().getName());
			} else if (p.get().getName().equals("Aspect")) {
				// logic (code block)
			} else if (p.get().getName().length() > 5 ) {
				// logic (code block)
			} else {
				// logic (code block)
			}
			
			isTrue = p.get().getAge() > 19 ? true : false;
		}
		
		//System.out.println(p.newSwitch("SAT"));
		
		
	}

	private void sampleSwitch(String option) {

		switch (option) {

		case "A":
			System.out.println("Option A!");
			break;
		case "B":
			System.out.println("Option B!");
			break;
		case "C":
			System.out.println("Option C!");
			break;
		}
	}
	
	private void sampleSwitchInt(int option) {

		switch (option) {

		case 1:
			System.out.println("Option 1!");
			break;
		case 2:
			System.out.println("Option 2!");
			break;
		case 3:
			System.out.println("Option 3!");
			break;
		}
	}

	private String newSwitch(String day) {
		String result = switch (day) {
		case "MONDAY" -> "Start of the week";
		case "WEDNESDAY" -> "Mid of the week";
		case "FRIDAY" -> "TGIF!";
		default -> throw new IllegalArgumentException("Unexpected value: " + day);
		};
		return result;
	}

}
