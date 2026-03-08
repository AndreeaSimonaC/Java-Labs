package Homework;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Represents te Social Network
 * This class:
 * - stores all profiles (Person, Programmer, Designer, Company)
 * - calculated the importance of each profile
 * - prints profiles ordered by importance
 * The importance is defined as:
 * - the number of relationships a profile has with other profiles
 */
public class Network {
    /**
     * List containing all the profiles in the network
     * it can store objects of: Person, Programmer, Designer, Company
     */
    private List<Profile> profiles = new ArrayList<>();

    /**
     * Constructor: initializes the list of profiles
     */
    public Network() {
        this.profiles = new ArrayList<>();
    }

    /**
     * Returns the list of profiles
     * @return list of profiles
     */
    public List<Profile> getProfiles() {
        return profiles;
    }

    /**
     * Can replace current list of profile
     * and set new list of profiles
     * @param profiles set new list of profiles
     */
    public void setProfiles(List<Profile> profiles) {
        this.profiles = profiles;
    }

    /**
     * Adds a profile to the network
     * @param profile: the profile to be added
     */
    public void addProfile(Profile profile) {
        profiles.add(profile);
    }

    /**
     * Calculates the importance of a profile
     * Importance is defined as:
     * - number of outgoing relationships (if the profile is a Person)
     * - plus number of incoming relationships from other persons
     * Companies don't have relationships,
     * but they can appear in other Person's relationship maps
     * @param profile the profile of whom we calculate the importance
     * @return number of relationships connected to the profile
     */
    public int computeImportance(Profile profile) {

        int importance = 0;
        /**
         * Counting outgoing relationships
         * only for Person
         */
        if (profile instanceof Person) {
            Person person = (Person) profile;
            importance += person.getRelationships().size();
        }
        /**
         * Counting incoming relationships
         * for other profiles
         */
        for (Profile p : profiles) {
            if (p instanceof Person) {
                Person person = (Person) p;
                if (person.getRelationships().containsKey(profile)) {
                    importance++;
                }
            }
        }

        return importance;
    }

    /**
     * Prints the network ordered by importance, descending
     * Uses Comparator method reference: this::computeImportance
     * The profiles are sorted: most important is first
     */
    public void printNetwork() {
        /**
         * Sorts profiles by importance in descending order
         */
        profiles.sort(Comparator.comparingInt(this::computeImportance).reversed());
        /**
         * Prints each profile with its importance value
         */
        for (Profile profile : profiles) {
            System.out.println(profile +
                    " | importance=" + computeImportance(profile));
        }
    }
}

