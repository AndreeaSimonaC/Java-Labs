package server;

import java.util.Map;

public class Question {

    private String text;
    private Map<String, String> options;
    private String correctAnswer;

    public Question(String text, Map<String, String> options, String correctAnswer) {
        this.text = text;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public String getText() { return text;}

    public Map<String, String> getOptions() { return options; }

    public String getCorrectAnswer() { return correctAnswer;}

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(text).append("\n");
        for (Map.Entry<String, String> entry : options.entrySet()) {
            sb.append(entry.getKey()).append(") ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }
}