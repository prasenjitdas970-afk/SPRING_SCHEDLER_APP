package com.example.schedulerdemo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

@Component
public class ScheduledTasks {

    private static final Logger logger = LoggerFactory.getLogger(ScheduledTasks.class);
    private int counter = 0;
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Scheduled(fixedRate =2000)
    public void scheduledException(){
        try{
            String myString = null;
            System.out.println(myString.length());
        }
        catch (Exception e) {
            // Catching the NullPointerException
            System.out.println("Caught NullPointerException: " + e.getMessage());
            // e.printStackTrace();
        }
    }
}
