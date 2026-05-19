package com.aspectjump.programming.examples.program2;

public class StringHandling {
	
	public static void main(String[] args) {
		//Let's try different Java String Handling.
		
		String name = "Aspect";
		String lastName = "Jump";
		int age = 25;
		
		//Using + operator
		String fullName = name + lastName;
		System.out.println(fullName);
		
//		String result = "";
//		for (int i = 0; i < 1000; i++) {
//			result += 1;
//			System.out.println(result);//Don't do this.
//		}
//		
//		//Recommended
//		StringBuilder sb = new StringBuilder();
//		for (int i = 0; i < 1000; i++) {
//			sb.append(i);
//		}
//		System.out.println(sb.toString());
		
//		String info = STR."Name: \{name}, Age: \{age}";
//		System.out.println(info);

	}

}
