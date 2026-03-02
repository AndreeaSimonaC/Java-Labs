package Compulsory;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Person implements Profile, Comparable<Person> {
    private String name;
    private Map<Profile, String> relationships = new HashMap<>();
    private final int id;

    public Person(String name, int id) {
        this.name = name;
        this.relationships = new HashMap<>();
        this.id = id;
    }
/* setters: nume da (poate schimba numele)
            id nu (identificabil cu id, nu se poate schimba)
            relationship nu (folosim addRelationship, eventual removeRelationship) */
    public void setName(String name) {
        this.name = name;
    }
/* getters: nume da (comparam, afisam, sortam, avem nevoie sa obtinem numele)
            id da (ca sa identificam obiectul)
            relationship da (ca sa afisam prietenii) */
    @Override
    public String getName() {
        return name;
    }
    public Map<Profile, String> getRelationships() {
        return relationships;
    }
    @Override
    public int getId() {
        return id;
    }
    public void addRelationship(Profile p, String value) {
        relationships.put(p, value);
    }

    @Override
    //toString fara relationship (e continut in Profile deja)
    public String toString() {
        return "Person{" +
                ", id=" + id +
                ", name=" + name + '\'' +
                '}';
    }

    // equals = verifica daca doua obiecte person sunt la fel (aka au acelasi id)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return id == person.id;
    }

    /*hashCode se foloseste in HashMap/Set/Tabel
     obiect pus in HashMap = calcul hashCode, decide bucketul unde se pune
     si apoi comparam cu equals()
    */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    //compareTo pentru Stringuri
    @Override
    public int compareTo(Person other) {
        return this.name.compareTo(other.name);
    }
}
