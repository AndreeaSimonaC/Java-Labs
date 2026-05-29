package entity;
import jakarta.persistence.*;
//marcheaza clasa ca entitate JPA
@Entity
//numele tabelului din baza de date cu fields: id, text, optiuni si raspuns corect
@Table(name = "questions")

public class Question {
    //cheie primara
    @Id
    //id generat automat
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //textul intrebarii
    @Column(nullable = false, length = 1000)
    private String text;
    //varianta A
    @Column(nullable = false)
    private String optionA;
    //varianta B
    @Column(nullable = false)
    private String optionB;
    //varianta C
    @Column(nullable = false)
    private String optionC;
    //varianta D
    @Column(nullable = false)
    private String optionD;
    //raspunsul corect
    @Column(nullable = false)
    private String correctAnswer;
    //constructor gol pentru JPA
    public Question() {}
    //constructor cu parametri
    public Question(String text, String optionA, String optionB, String optionC, String optionD, String correctAnswer) {
        this.text = text;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
    }
    //getteri si setteri
    public Long getId() {return id;}
    public String getText() {return text;}
    public void setText(String text) {this.text = text;}
    public String getOptionA() {return optionA;}
    public void setOptionA(String optionA) {this.optionA = optionA;}
    public String getOptionB() {return optionB;}
    public void setOptionB(String optionB) {this.optionB = optionB;}
    public String getOptionC() {return optionC;}
    public void setOptionC(String optionC) {this.optionC = optionC;}
    public String getOptionD() {return optionD;}
    public void setOptionD(String optionD) {this.optionD = optionD;}
    public String getCorrectAnswer() {return correctAnswer;}
    public void setCorrectAnswer(String correctAnswer) {this.correctAnswer = correctAnswer;}
    @Override
    public String toString() {return "Question{" + "id=" + id + ", text='" + text + '\'' + ", correctAnswer='" + correctAnswer + '\'' + '}';}
}