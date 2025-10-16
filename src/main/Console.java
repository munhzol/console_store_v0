package main;

public class Console {
    public static String boldText(String text) {
        return "\u001B[1m" + text + "\u001B[0m";
    }

    public static String colorText(String text, String color) {

        switch (color.toLowerCase()) {
            case "red"     -> { return "\u001B[31m" + text + "\u001B[0m"; }
            case "green"   -> { return "\u001B[32m" + text + "\u001B[0m"; }
            case "yellow"  -> { return "\u001B[33m" + text + "\u001B[0m"; }
            case "blue"    -> { return "\u001B[34m" + text + "\u001B[0m"; }
            case "magenta" -> { return "\u001B[35m" + text + "\u001B[0m"; }
            case "cyan"    -> { return "\u001B[36m" + text + "\u001B[0m"; }
            case "white"   -> { return "\u001B[37m" + text + "\u001B[0m"; }
            default        -> { throw new AssertionError(); }
        }

    }

    public static String underlineText(String text) {
        return "\u001B[4m" + text + "\u001B[0m";
    }

    public static String resetText(String text) {
        return "\u001B[0m" + text;
    }

    public static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void clearLine() {
        System.out.print("\033[2K");
        System.out.flush();
    }

    public static void moveCursorUp(int lines) {
        System.out.print("\033[" + lines + "A");
        System.out.flush();
    }

    public static void print(String text) {
        System.out.print(text);
    }

    public static void println(String text) {
        System.out.println(text);
    }

    public static void newLine() {
        System.out.println();
    }

    public static void printTable(String[][] data) {
        int i = 0;
        for (String[] row : data) {
            for (String cell : row) {
                if (i == 0) {
                    System.out.print(boldText(cell) + "\t");
                } else {
                    System.out.print(cell + "\t");
                }
                // System.out.print(cell + "\t");
            }
            i++;
            System.out.println();
        }
    }

    public static void seperate(char sepChar, int length) {
        for (int i = 0; i < length; i++) {
            System.out.print(sepChar);
        }
        System.out.println();
    }

    public static char getChar() throws Exception {
        return (char) System.in.read();
    }

    public static String getString() throws Exception {
        StringBuilder input = new StringBuilder();
        int ch;
        while ((ch = System.in.read()) != '\n' && ch != -1) {
            input.append((char) ch);
        }
        return input.toString().trim();
    }


    public static void main(String[] args) {
        clear();
        println(boldText("Hello, World!"));
        println(colorText("Hello, World!", "green"));
        println(underlineText("Hello, World!"));
        println(resetText("Hello, World!"));

        seperate('-', 40);

        newLine();
        printTable(new String[][] {
                { "Header 1", "Header 2", "Header 3" },
                { "Row 1 Col 1", "Row 1 Col 2", "Row 1 Col 3" },
                { "Row 2 Col 1", "Row 2 Col 2", "Row 2 Col 3" },
                { "Row 3 Col 1", "Row 3 Col 2", "Row 3 Col 3" }
        });
        newLine();

        try {
            System.out.println("Press any key to continue...");
            char input = getChar();

            System.out.println("You pressed: " + input);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // moveCursorUp(1);
        // clearLine();
        // print("Line cleared above");

    }
}
