package com.pluralsight.loops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        List<Person> people = List.of(
                new Person("Dana", "Wyatt", 63),
                new Person("Zachary", "Westly", 31),
                new Person("Elisha", "Aslan", 14),
                new Person("Ian", "Auston", 16),
                new Person("Zephaniah", "Hughes", 9),
                new Person("Ezra", "Aiden", 17),
                new Person("Maya", "Reed", 22),
                new Person("Omar", "Reed", 24),
                new Person("Nora", "Brooks", 29),
                new Person("Adam", "Rivera", 35)
        );

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a first or last name: ");
        String searchName = scanner.nextLine().trim();

        List<Person> matches = new ArrayList<>();

        for (Person person : people) {
            if (person.getFirstName().equalsIgnoreCase(searchName)
                    || person.getLastName().equalsIgnoreCase(searchName)) {
                matches.add(person);
            }
        }

        if (matches.isEmpty()) {
            System.out.println("No matches found.");
        }

        for (Person person : matches) {
            System.out.println(person.getFirstName() + " " + person.getLastName());
        }

        int totalAge = 0;
        int oldest = people.get(0).getAge();
        int youngest = oldest;

        for (Person person : people) {
            int age = person.getAge();
            totalAge += age;
            oldest = Math.max(oldest, age);
            youngest = Math.min(youngest, age);
        }

        double averageAge = (double) totalAge / people.size();

        System.out.printf("Average age: %.2f%n", averageAge);
        System.out.println("Oldest age: " + oldest);
        System.out.println("Youngest age: " + youngest);
    }
}