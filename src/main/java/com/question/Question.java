package com.question;

public class Question {

    private String text;
    public String[] question;
    private String answer;

    public Question(String text, String[] question, String answer) {
        this.text = text;
        this.question = question;
        this.answer = answer;
    }
    public String getText() {
        return text;
    }

    public String[] getQuestion() {
        return question;
    }
    public String getAnswer() {
        return answer;
    }

}
