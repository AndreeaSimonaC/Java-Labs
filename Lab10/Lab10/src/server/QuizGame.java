package server;

import java.io.*;
import java.util.*;

public class QuizGame {

    // lista tuturor intrebarilor
    private List<Question> questions =
            new ArrayList<>();

    // constructor
    public QuizGame(String fileName) {

        // incarca intrebarile din fisier
        loadQuestions(fileName);
    }

    // citeste intrebarile din fisier
    private void loadQuestions(String fileName) {

        try (
                BufferedReader br =new BufferedReader( new FileReader(fileName))
        ) {

            String line;

            // textul intrebarii
            String questionText = null;

            // raspunsul corect
            String answerText = null;

            // citeste fisierul linie cu linie
            while ((line = br.readLine()) != null) {

                line = line.trim();

                // verifica daca linia contine intrebare
                if (line.startsWith("QUESTION|")) {

                    questionText =line.substring("QUESTION|".length());
                }

                // verifica daca linia contine raspuns
                else if (line.startsWith("ANSWER|")) {

                    answerText =line.substring("ANSWER|".length());
                }
                // daca exista intrebare si raspuns
                if (questionText != null &&answerText != null) {
                    // adauga intrebarea in lista
                    questions.add(new Question(questionText, answerText));
                    // reseteaza valorile
                    questionText = null;
                    answerText = null;
                }
            }
        } catch (IOException e) {
            // afiseaza eroarea
            e.printStackTrace();
        }
    }
    // returneaza lista intrebarilor
    public List<Question> getQuestions() {

        return questions;
    }
}