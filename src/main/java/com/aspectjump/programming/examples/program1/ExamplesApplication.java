package com.aspectjump.programming.examples.program1;

import java.io.IOException;
import java.util.Scanner;

public class ExamplesApplication {

	final static String[] ONES = {
			"",
			"One","Two","Three","Four","Five","Six","Seven","Eight", "Nine", "Ten",
			"Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen",
			"Eighteen","Nineteen"
	};

	final static String[] TENS = {
			"","",
			"Twenty","Thirty","Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
	};

	public static void main(String[] args) throws IOException {
		
		ExamplesApplication examplesApplication = new ExamplesApplication();
		examplesApplication.getIputFromUser(examplesApplication);
		
	}
	
	private void getIputFromUser(ExamplesApplication examplesApplication) {
		int number;
		try (Scanner scanner = new Scanner(System.in)) {
			while(true ) {
				System.out.print("Enter a numer from (0-9999) [0 to exit]:");
				number = scanner.nextInt();

				System.out.println("The number: " + number);

				if (number == 0) {
					System.out.println("Program will exit. Bye!");
					break;
				}

				if (number < 0 || number > 9999) {
					System.out.println("Please enter a number between 0 to 9999.");
					continue;
				}

				String result = examplesApplication.convertDigitToWords(number);
				System.out.println("Result: " + result);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String convertDigitToWords(int number) {
		
		StringBuilder builder = new StringBuilder();

		//handle thousand
		if (number >= 1000) {
			builder.append(ONES[number / 1000]).append(" Thousand ");
			number %= 1000;
		}

		//handle hundreds
		if (number >= 100) {
			builder.append(ONES[number / 100]).append(" Hundred ");
			number %= 100;
		}

		//handle tens and ones
		if (number >= 20) {
			builder.append(TENS[number / 10]).append(" ");
			if (number % 10 > 0) {
				builder.append(ONES[number % 10]);
			}
		} else if (number > 0) {
			builder.append(ONES[number]);
		}

		return builder.toString();
	}

}


