package server;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class QuestionManager {

    private List<Question> questions;
    public QuestionManager(String fileName) {
        questions = new ArrayList<>();
        loadQuestions(fileName);
    }
    private void loadQuestions(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            String questionText = null;
            Map<String, String> options = new LinkedHashMap<>();
            String correctAnswer = null;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("QUESTION|")) {
                    questionText = line.split("\\|", 2)[1];
                    options = new LinkedHashMap<>();
                } else if (line.startsWith("OPTION|")) {
                    String[] parts = line.split("\\|");
                    String key = parts[1];
                    String value = parts[2];
                    options.put(key, value);
                } else if (line.startsWith("ANSWER|")) {
                    correctAnswer = line.split("\\|")[1];

                    Question question = new Question(questionText, options, correctAnswer);
                    questions.add(question);
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading questions.");
            e.printStackTrace();
        }
    }

    public List<Question> getQuestions() { return questions; }

    public Question getRandomQuestion() {
        Random random = new Random();
        return questions.get(random.nextInt(questions.size()));
    }
}