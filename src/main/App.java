package main;

import java.sql.ResultSet;
import java.util.Scanner;
import store.*;

public class App {
    static String cmd = "";
    static Db db = new Db("store");
    static User currentUser = null;

    static String msg = "";
    static String msgType = ""; // Info, Error, Warning

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {

            switch (cmd) {
                case "login" -> login();
                case "register" -> register();
                case "products" -> products();
                case "exit" -> {
                    exit();
                    exit = true;
                }
                case "logout" -> {
                    currentUser = null;
                    mainMenu();
                }
                default -> mainMenu();
            }

            cmd = scanner.nextLine().toLowerCase();

            if (cmd.equals("exit")) {
                exit = true;
                System.out.println("Bye!!");
            }

        }

    }

    public static void mainMenu() {
        Console.clear();

        System.out.println("Welcome to the Store Management System");
        System.out.println("--------------------------------------");

        if (currentUser != null) {
            System.out.println(Console.colorText("Logged in as: " + currentUser.getName(), "blue"));
            Console.newLine();
            System.out.println("- Logout user (logout)");
            System.out.println("--------------------------------------");
        }

        System.out.println("- Products List (products)");

        if (currentUser == null) {
            System.out.println("- Login user (login)");
            System.out.println("- Register user (register)");
        } else

        if (currentUser.getType().equals("admin")) {
            System.out.println("- Manage products (manage products)");
            System.out.println("- Manage user (manage users)");
        } else if (currentUser.getType().equals("user")) {
            System.out.println("- My Cart (my cart)");
        }

        showMsg();

        System.out.println();
        System.out.println("- Exit App (exit)");
        Console.newLine();
        System.out.print("Type an option / Ex: exit /: ");

    }

    public static void login() {

        Scanner scanner = new Scanner(System.in);

        Console.clear();
        System.out.println("Login user");
        System.out.println("--------------------------------------");
        System.out.print("username: ");
        String username = scanner.nextLine();
        System.out.print("password: ");
        String password = scanner.nextLine();

        try {
            ResultSet ds = db.query("SELECT * FROM user WHERE username='" + username + "'");
            if (ds.next()) {

                String dbPassword = ds.getString("password");

                if (dbPassword.equals(password)) {
                    System.out.println("Login successful!");

                    setMsg("success", "Successfuly logged in!");

                    currentUser = new User(
                            ds.getInt("id"),
                            ds.getString("name"),
                            ds.getString("username"),
                            ds.getString("type"));
                    mainMenu();
                } else {
                    loginFalied();
                }

            } else {
                loginFalied();
            }

        } catch (Exception e) {
            System.out.println("Error querying database: " + e.getMessage());
        }

    }

    public static void loginFalied() {
        setMsg("error", "Login failed!");
        showMsg();
        System.out.println("Try again? (y/n)");
        Scanner scanner = new Scanner(System.in);
        String choice = scanner.nextLine();
        if (choice.toLowerCase().equals("y")) {
            login();
        } else {
            cmd = "";
            mainMenu();
        }
    }

    public static void register() {

        Scanner scanner = new Scanner(System.in);

        Console.clear();
        System.out.println("Register userz");
        System.out.println("--------------------------------------");

        System.out.print("name: ");
        String name = scanner.nextLine();
        System.out.print("username: ");
        String username = scanner.nextLine();
        System.out.print("password: ");
        String password = scanner.nextLine();

        try {
            int ar = db.execute(
                    "INSERT INTO user (name, username, password, type) VALUES ('" + name + "', '" + username + "', '"
                            + password + "', 'user')");
            if (ar > 0) {
                setMsg("success", "Registration successful!");

                currentUser = new User(
                        null,
                        name,
                        username,
                        "user");

            } else {
                setMsg("error", "Registration failed!");
            }
        } catch (Exception e) {
            setMsg("error", "Registration failed!");
        }

        cmd = "";
        mainMenu();
    }

    public static void products() {

        Scanner scanner = new Scanner(System.in);

        Console.clear();
        System.out.println("Welcome to the Store Management System");
        System.out.println("--------------------------------------");
        System.out.println("- Register user -");
        System.out.print("name: ");
        String name = scanner.nextLine();
        System.out.print("username: ");
        String username = scanner.nextLine();
        System.out.print("password: ");
        String password = scanner.nextLine();

        System.out.println("Registration successful!");

        cmd = "";
        mainMenu();
    }

    public static void exit() {
        System.out.println("Bye!!");
    }

    public static void setMsg(String newMsgType, String newMsg) {
        msg = newMsg;
        msgType = newMsgType;
    }

    public static void showMsg() {

        if (!msg.equals("")) {

            Console.newLine();

            if (msgType.equals("success")) {
                System.out.println(Console.colorText(msg, "green"));
            }
            if (msgType.equals("error")) {
                System.out.println(Console.colorText(msg, "red"));
            }
            if (msgType.equals("warning")) {
                System.out.println(Console.colorText(msg, "yellow"));
            }
            if (msgType.equals("info")) {
                System.out.println(Console.colorText(msg, "blue"));
            }

            msgType = "";
            msg = "";
        }
    }

}
