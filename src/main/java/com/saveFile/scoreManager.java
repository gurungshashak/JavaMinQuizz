package com.saveFile;

import com.student.Student;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class scoreManager {

    private static final String FILE_NAME = "score.txt";

    static{
        try{
            java.io.File file = new java.io.File(FILE_NAME);
            if(!file.exists() || file.length() == 0){
                BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true));
                bw.write(String.format("Name, Score, Date/Time\n"));
                bw.close();
            }
        }catch(Exception e){ }
    }

    public static void save(Student student){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            bw.write(String.format(student.getName() + "," + student.getScore() + "," + time + "\n"));

        }catch(Exception e){
            System.out.println("Error in saving score");
        }
    }
}
