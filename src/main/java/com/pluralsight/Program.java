package com.pluralsight;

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

        List<Person> matches = people.stream()
                .filter(person -> person.getFirstName().equalsIgnoreCase(searchName)
                        || person.getLastName().equalsIgnoreCase(searchName))
                .toList();

        if (matches.isEmpty()) {
            System.out.println("No matches found.");
        }

        matches.forEach(person ->
                System.out.println(person.getFirstName() + " " + person.getLastName()));

        double averageAge = people.stream()
                .mapToInt(Person::getAge)
                .average()
                .orElse(0.0);

        int oldest = people.stream()
                .mapToInt(Person::getAge)
                .max()
                .orElse(0);

        int youngest = people.stream()
                .mapToInt(Person::getAge)
                .min()
                .orElse(0);

        System.out.printf("Average age: %.2f%n", averageAge);
        System.out.println("Oldest age: " + oldest);
        System.out.println("Youngest age: " + youngest);
    }
}