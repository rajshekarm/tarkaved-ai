package com.tarkaved;

public final class ConsoleLogger {

    private static final String RESET = "\u001B[0m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String GREEN = "\u001B[32m";
    private static final String GRAY = "\u001B[90m";
    private static final String RED = "\u001B[31m";
    private static final String CYAN   = "\u001B[96m";
    private static final String GREEN2  = "\u001B[92m";



    public static void speaker(String role, String message) {
        switch (role) {
            case "JUDGE" -> judge(message);
            case "PROSECUTION" -> prosecution(message);
            case "DEFENSE" -> defense(message);
            default -> system(message);
        }
    }
    public static void separator() {
        System.out.println(
                GRAY + "----------------------------------------" + RESET
        );
    }
    public static void judge(String message) {
        log(YELLOW, "JUDGE", message);
    }

    public static void prosecution(String message) {
        log(CYAN, "PROSECUTION", message);
    }

    public static void defense(String message) {
        log(GREEN, "DEFENSE", message);
    }

    public static void system(String message) {
        log(GRAY, "SYSTEM", message);
    }

    public static void error(String message) {
        log(RED, "ERROR", message);
    }

    private static void log(String color,
                            String role,
                            String message) {
        System.out.println(
                color + "[" + role + "] " + RESET + message
        );
    }
}