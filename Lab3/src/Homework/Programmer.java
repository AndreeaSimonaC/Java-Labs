package Homework;
/**
 * Programmer Person in the social network
 * Programmer extends Person:
 * inherits: id, name, city, birthdate, relationship
 * specific property: favoriteLanguage
 * Equality and identity are inherited from Person
 */
public class Programmer extends Person {
    private String favoriteLanguage;
    /**
     * Constructor for Programmer
     * super(...) to initialize inherited fields from Person
     * @param name designer's name
     * @param id unique identifier, inherited identity
     * @param city city where designer lives
     * @param birthDate designer's birthday
     * @param favoriteLanguage preferred programming programming
     */
    public Programmer(String name, int id, String city, String birthDate, String favoriteLanguage) {
        super(name, id, city, birthDate);
        this.favoriteLanguage = favoriteLanguage;
    }
    /**
     * Returns Programmer's programming programming
     * @return fav language
     */
    public String getFavoriteLanguage() {
        return favoriteLanguage;
    }
    /**
     * Updates a Programmer's fav programming programming
     * @param favoriteLanguage sets the name of the language
     */
    public void setFavoriteLanguage(String favoriteLanguage) {
        this.favoriteLanguage = favoriteLanguage;
    }
    /**
     * String representation of a Programmer object
     * Calls super.toString() to use inherited Person's information
     * adds the specific property
     * @return string representation of a Programmer
     */
    @Override
    public String toString() {
        return super.toString() +
                "favoriteLanguage='" + favoriteLanguage + '\'';
    }
}
