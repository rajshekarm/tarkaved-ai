package com.tarkaved;

public final class ConsoleLogger {

    // Custom RGB color palette
    private static final String RESET = "\u001B[0m";

    private static final String ORANGE =
            "\u001B[38;2;255;165;0m";

    private static final String CYAN2 =
            "\u001B[38;2;137;220;235m";

    private static final String CYAN3 =
            "\u001B[38;2;25;214;255m";

    private static final String PEACH =
            "\u001B[38;2;250;179;135m";

    private static final String MINT =
            "\u001B[38;2;166;227;161m";

    private static final String BLUE =
            "\u001B[38;2;67;102;178m";

    private static final String GRAY =
            "\u001B[38;2;147;153;178m";

    private static final String RED =
            "\u001B[38;2;243;139;168m";


    public static void judge(String message) {
        log(ORANGE, "JUDGE", message);
    }
    private static final String GREEN =
            "\u001B[38;2;128;224;128m";

    private static final String CYAN =
            "\u001B[38;2;100;224;208m";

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

    public static void separator() {
        System.out.println(
                GRAY +
                        "------------------------------------------------------------"
                        + RESET
        );
    }

    public static void caseOverview(String facts) {

        separator();

        System.out.println(CYAN + "CASE OVERVIEW" + RESET);

        separator();

        System.out.println(facts);

        separator();
    }

    public static void speaker(String role, String message) {
        switch (role) {
            case "JUDGE" -> judge(message);
            case "PROSECUTION" -> prosecution(message);
            case "DEFENSE" -> defense(message);
            default -> system(message);
        }
    }

    private static void log(String color,
                            String role,
                            String message) {

        System.out.println(
                color + "[" + role + "] " + RESET + message
        );
    }
}