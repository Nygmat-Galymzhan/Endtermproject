package com.example.libraryfinall.patterns.singleton;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class LibraryLogger {

    private static LibraryLogger instance;
    private static final String LOG_FILE = "application_log.txt";


    private LibraryLogger() {}


    public static synchronized LibraryLogger getInstance() {
        if (instance == null) {
            instance = new LibraryLogger();
        }
        return instance;
    }


    public void info(String message) {
        String logMessage = LocalDateTime.now() + " [INFO]: " + message;
        System.out.println(logMessage);
        writeToFile(logMessage);
    }

    public void error(String message) {
        String logMessage = LocalDateTime.now() + " [ERROR]: " + message;
        System.err.println(logMessage);
        writeToFile(logMessage);
    }

    private void writeToFile(String message) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            writer.println(message);
        } catch (IOException e) {
            System.err.println("Could not write to log file:" + e.getMessage());
        }
    }
}
