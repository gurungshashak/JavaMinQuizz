package com.time;

import java.util.Scanner;
import java.util.concurrent.*;

public class TimeStop {

    private static Scanner input = new Scanner(System.in);

    public static String timeOut(int seconds) {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<String> inputTask = () -> input.nextLine();

        Future<String> result = executor.submit(inputTask);

        try{
            return result.get(seconds, TimeUnit.SECONDS);
        }catch (TimeoutException e){
            return null;
        }catch (Exception e){
            return null;
        }finally {
            executor.shutdown();
        }
    }
}
