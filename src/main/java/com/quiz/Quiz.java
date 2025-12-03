package com.quiz;

import com.StartQuiz;
import com.color.Color;
import com.saveFile.scoreManager;
import com.student.Student;

import static com.saveFile.scoreManager.save;

public class Quiz implements StartQuiz {

    private Student student;

    private final String[] posMsg = {
        "Great Job!", "Awesome!", "Keep Going!", "Excellent!", "You're Doing Amazing!"
    };

    private final String[] negMsg = {
      "Don't Give UP!", "Keep Trying!", "You Can Do This!", "Stay Focused!"
    };


    @Override
    public void startQuiz() {


    }

    private void endQuiz() {

        System.out.println(Color.Purple +
                "\n=======================================" +
                "\n=             QUIZ COMPLETE           =" +
                "\n=======================================" +
                Color.reset);

        System.out.println("Student: " + student.getName());
        System.out.println("Score: " + student.getScore() + "/20");

        save(student);

        System.out.println(Color.Green +
                "\nYour Score Has Been Saved!!" +
                Color.reset);
    }
}
