package Homework;
import java.util.Objects;
/**
 * Class, represents a Company profile in the Network
 * A company: implements a Profile (name, id)
 * and implements Comparable (natural ordering by name).
 * A company has: unique id, name and headquarterCountry.
 * Two companies are equal only if they have the same id.
 */
public class Company implements Profile, Comparable<Company> {
    /**
     * A company object has: a name, an id, a headquarterCountry
     */
    private String name;
    private final int id;
    private String headquarterCountry;
    /**
     * Constructor used to initialize a Company object:
     * @param name: name of the company
     * @param id: unique identifier of the company
     * @param headquarterCountry: country of the company's office
     */
    public Company(String name, int id, String headquarterCountry) {
        this.id = id;
        this.name = name;
        this.headquarterCountry = headquarterCountry;
    }
    /**
     * Returns the name of the company.
     * @return company name
     */
    @Override
    public String getName() {
        return name;
    }
    /**
     * Setter for name: allows setting the company's name
     * @param name set company name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the headquarters country
     * @return headquarter country
     */
    public String getHeadquarterCountry() {
        return headquarterCountry;
    }

    /**
     * Setter for country: allows setting the country
     * @param headquarterCountry set company's country
     */
    public void setHeadquarterCountry(String headquarterCountry) {
        this.headquarterCountry = headquarterCountry;
    }

    /**
     * Getter for id of the company
     * @return id of company
     */
    @Override
    public int getId() {
        return id;
    }

    /**
     * Defines the equality between Company objects:
     * equal if they have the same id
     * @param o the reference object with which to compare.
     * @return true if both companies have the same id
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Company)) return false;
        Company company = (Company) o;
        return id == company.id;
    }

    /**
     * HashCode based on id (just as equals)
     * @return hashcode from id
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * String representation of a company
     * @return string with company's details
     */
    @Override
    public String toString() {
        return "Company{" +
                "name='" + name + '\'' +
                ", headquarterCountry='" + headquarterCountry + '\'' +
                ", id=" + id +
                '}';
    }
    /**
     * Defines natural ordering of Company objects
     * Ordered alphabetically by name.
     * Used for sorting collections of Company
     * @param other the object to be compared.
     * @return negative if this < other, zero if equal, positive if this > other
     */
    @Override
    public int compareTo(Company other) {
        return this.name.compareTo(other.name);
    }
}
