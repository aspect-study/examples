package com.aspectjump.programming.examples.program4;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Streams().example3();
	}
	
    private void example2()
    {
        List<Integer> numbers = Arrays.asList(1, 2, 3);
        List<Integer> numbers2 = Arrays.asList(4, 5, 6);
        List<Integer> numbers3 = Arrays.asList(7, 8, 9);

        List<List<Integer>> list = Arrays.asList(numbers, numbers2, numbers3);
        List<Integer> mergedList = list.stream().flatMap(Collection::stream).collect(Collectors.toList());
        System.out.println("============ EXAMPLE 2 ============");
        System.out.println("before merge: " + list);
        System.out.println("after merge: " + mergedList);
        System.out.println("============ EXAMPLE 2 ============");
    }

    private void example3()
    {
        Map<String, String> map1 = new HashMap<>();
        Map<String, String> map2 = new HashMap<>();

        map1.put("map1_key_1", "map1_value_1");
        map1.put("map1_key_2", "map1_value_2");

        map2.put("map2_key_1", "map2_value_1");
        map2.put("map2_key_2", "map2_value_2");

        System.out.println("============ EXAMPLE 3 ============");
        Stream.of(map1, map2).map(Map::entrySet).flatMap(Collection::stream).forEach(entry -> System.out.println(entry.getKey() + "=" + entry.getValue()));
        System.out.println("============ EXAMPLE 3 ============");
    }
}
