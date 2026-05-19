package com.aspectjump.programming.examples.program2;

public class LoopingExample {
	
	public static void main(String[] args) {
		
		int i = 0;
		while(i < 5) {
			
			if (i == 3) {
				break;
			}
			System.out.println("loop: " + i);
			i++;
		}
		
		do {
			System.out.println("loop: " + i);
			i++;
		} while(i < 5);
	}

}
