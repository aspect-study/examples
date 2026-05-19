package com.aspectjump.programming.examples.program3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = 
				Arrays.asList(1,2,3,4,5,6);
		var squareNums = new ArrayList<>();
		numbers.forEach(n -> {
			if (n%2==0) {
				squareNums.add(n * n);
			}
		});
		System.out.println(squareNums);

		System.out.println(squareEvenNumbers(numbers));

		var listOfSqrNums = numbers
				.stream()
				.filter(n -> n % 2 == 0)
				.map(n -> n * n)
				.toList();
		System.out.println(listOfSqrNums);

		var sum = numbers
				.stream()
				.reduce(0, Integer::sum);
		System.out.println(sum);

		record Product(String name, double price, int quantity) {}

		List<Product> products = List.of(
				new Product("Apple", 0.5, 10),
				new Product("Orange", 0.6, 5),
				new Product("Banana", 0.4, 8)
				);

		// Calculate total inventory value
		double totalValue = products.stream()
				.reduce(0.0,
						(runningTotal, product) -> runningTotal + (product.price() * product.quantity()),
						Double::sum);
		System.out.println(totalValue);

		IntStream.range(0, 20).forEach(i -> {
			System.out.println(i);
		});

	}

	// Create a function that takes a list of numbers and returns the squares of even numbers
	public static List<Integer> squareEvenNumbers(List<Integer> numbers) {
		return numbers
				.stream()
				.filter(n -> n % 2 == 0)
				.map(n -> n * n)
				.toList();
	}
}
