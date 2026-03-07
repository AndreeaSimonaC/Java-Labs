package Homework;
/*
Model : Persons, Programmer, Designer, Company
Each person has a date of birth, a Map with relationships to other persons, or companies
Each class has one specific property that other don't have
    - Persons: city they live in
    - Programmer: favorite programming language
    - Designer: favorite adobe suite app
    - Company: country of headquarter
SocialNetwork Class with a list of profiles
Method in Profile: importance of a person or company: number of relationships with other persons or companies
- network object: contains persons, companies, relationships and prints it on scree.
    - when printing the network: sort profile in order of their importance
 */


public class Main {

    public static void main(String[] args) {

        Person p1 = new Person("Ana", 1, "Iasi", "01-01-2000");
        Programmer p2 = new Programmer("Mihai", 2, "Cluj", "12-03-1998", "Java");
        Designer p3 = new Designer("Maria", 3, "Bucuresti", "05-07-1999", "Photoshop");

        Company c1 = new Company("Google", 10, "USA");
        Company c2 = new Company("Adobe", 20, "USA");

        p1.addRelationship(p2, "friend");
        p1.addRelationship(c1, "employee");

        p2.addRelationship(c1, "employee");
        p2.addRelationship(p3, "colleague");

        p3.addRelationship(c2, "employee");

        Network network = new Network();

        network.addProfile(p1);
        network.addProfile(p2);
        network.addProfile(p3);
        network.addProfile(c1);
        network.addProfile(c2);

        network.printNetwork();
    }
}
