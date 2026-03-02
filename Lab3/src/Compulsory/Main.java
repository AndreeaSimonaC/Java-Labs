package Compulsory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/*
Problem:
Social network contains: persons, companies
Persons, companies identifiable by unique profile ID
Relationships in network:
    - P2P (if they know each other - we need a method to decide this
    - P2C (if a person works for the company, a person has a position in the company
"Specialized" persons = programmers or designers

COMPULSORY:
Classes: Person, Company
         - implement Comparable Interface (natural order of objects is given by their names)
         - implement Profile Interface
Interface: Profile (Methods implemented by Person and Company)
A list that contains persons and companies and sort it using a comparator
 */
public class Main {
    public static void main(String[] args) {
        Person p1 = new Person("Maria", 1);
        Person p2 = new Person("Ana", 2);

        Company c1 = new Company("IBM", 10);
        Company c2 = new Company("Apple", 20);

        List<Profile> profiles = new ArrayList<>();
        profiles.add(p1);
        profiles.add(p2);
        profiles.add(c1);
        profiles.add(c2);

        System.out.println("Profiles before sort:");
        for(Profile p : profiles) {
            System.out.println(p);
        }
        profiles.sort(Comparator.comparing(Profile::getName));
        System.out.println("Profiles after sort:");
        for(Profile p : profiles) {
            System.out.println(p);
        }

    }
}