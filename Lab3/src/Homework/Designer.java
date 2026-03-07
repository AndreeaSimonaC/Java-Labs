package Homework;
/**
 * Designer Person in the social network
 * Designer extends Person:
 * inherits: id, name, city, birthdate, relationship
 * specific property: favoriteAdobeApp
 * Equality and identity are inherited from Person
 */
public class Designer extends Person {
    private String favoriteAdobeApp;

    /**
     * Constructor for Designer
     * super(...) to initialize inherited fields from Person
     * @param name designer's name
     * @param id unique identifier, inherited identity
     * @param city city where designer lives
     * @param birthDate designer's birthday
     * @param favoriteAdobeApp preferred Adobe App
     */
    public Designer(String name, int id, String city, String birthDate, String favoriteAdobeApp) {
        super(name, id, city, birthDate);
        this.favoriteAdobeApp = favoriteAdobeApp;
    }

    /**
     * Returns designer's fav Adobe app
     * @return fav app
     */
    public String getFavoriteAdobeApp() {
        return favoriteAdobeApp;
    }

    /**
     * Updates a designer's fav app
     * @param favoriteAdobeApp sets the name of the app
     */
    public void setFavoriteAdobeApp(String favoriteAdobeApp) {
        this.favoriteAdobeApp = favoriteAdobeApp;
    }

    /**
     * String representation of a Designer object
     * Calls super.toString() to use inherited Person's information
     * adds the specific property
     * @return string representation of a designer
     */
    @Override
    public String toString() {
        return super.toString() +
                ", favoriteAdobeApp='" + favoriteAdobeApp + '\'';
    }
}
