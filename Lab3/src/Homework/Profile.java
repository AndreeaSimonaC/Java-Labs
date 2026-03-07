package Homework;

/**
 * Profile: represents an entity in the social network
 * Implemented by Person, Programmer, Designer, Company
 * Allows different types to be treated inside collections
 * like List<Profile>
 * A profile must have: a name, an id
 *  all common properties for all network entities
 */
public interface Profile {
    /**
     * Returns the name of the profile
     * Used for: displaying profile info, sorts profile alphabetically
     * @return name of the profile
     */
    String getName();

    /**
     * Returns the id of the profile
     * id is the identity of the object in the social network
     * @return unique profile id
     */
    int getId();

}
