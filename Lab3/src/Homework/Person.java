package Homework;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Class that represents a Person in the social network
 * Person implements:
 * - Profile (must have name and id)
 * - Comparable<Person> (natural ordering by name)
 * A person: has id, name, city, birthdate,
 * and stores relationships with other profiles
 * Is the parent class for: Programmer, Designer
 */
public class Person implements Profile, Comparable<Person> {
    /**
     * Name of the person, id, city, birthdate
     * Map of relationships: Key: Another profile, Value: type of relationships
     */
    private String name;
    private Map<Profile, String> relationships = new HashMap<>();
    private final int id;
    private String city;
    private String birthDate;

    /**
     * Class Constructor to initialize a Person object
     * @param name name of the Person
     * @param id id of person
     * @param city city of person
     * @param birthDate birthdate of person
     */
    public Person(String name, int id, String city, String birthDate) {
        this.name = name;
        this.relationships = new HashMap<>();
        this.id = id;
        this.city = city;
        this.birthDate = birthDate;
    }

    /**
     * Sets the relationship in the map
     * @param relationships sets new relationship in map
     */
    public void setRelationships(Map<Profile, String> relationships) {
        this.relationships = relationships;
    }

    /**
     * Returns the city of the person
     * @return city
     */
    public String getCity() {
        return city;
    }

    /**
     * Returns the dof of the person
     * @return birthdate
     */
    public String getBirthDate() {
        return birthDate;
    }

    /**
     * Updates the city name
     * @param city new city
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Updates the dod
     * @param birthDate new birth date
     */
    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    /**
     * Updates the name
     * @param name new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the name
     * Required by Profile interface
     * @return name
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Returns all relationships of the person
     * @return map of relationships
     */
    public Map<Profile, String> getRelationships() {
        return relationships;
    }

    /**
     * Returns id of the person
     * @return id
     */
    @Override
    public int getId() {
        return id;
    }

    /**
     * Adds a new relationship
     * @param p the related profile
     * @param value type of relationship
     */
    public void addRelationship(Profile p, String value) {
        relationships.put(p, value);
    }

    /**
     * Removes a relationship
     * @param profile profile to remove
     */
    public void removeRelationship(Profile profile) {
        relationships.remove(profile);
    }

    /**
     * Returns a string representation
     * @return string representation
     */
    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", city='" + city + '\'' +
                '}';
    }

    /**
     * Equality between Person objects:
     * equal if they have the same id
     * @param o   the reference object with which to compare.
     * @return true if ids are equal
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return id == person.id;
    }

    /**
     * Returns hashcode, consistent with equals().
     * So it also uses only id
     * @return hash value
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Natural ordering of Person objects
     * Syntax for comparing Strings
     * Alphabetically by name
     * @param other the object to be compared.
     * @return negative, zero or positive if they are not equal, equal, or different
     */
    @Override
    public int compareTo(Person other) {
        return this.name.compareTo(other.name);
    }
}
