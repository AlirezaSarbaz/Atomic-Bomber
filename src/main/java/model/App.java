package model;

import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class App {
    private static final long serialVersionUID = 1L;

    private static transient Stage stage;
    private static ArrayList<User> allUsers = new ArrayList<>();
    private static User loggedInUser;
    public static User getUserByUsername(String username) {
        for (User user : allUsers) {
            if (user.getUsername().equals(username))
                return user;
        }
        return null;
    }
    public static void addNewUser(User user) {
        allUsers.add(user);
    }

    public static Stage getStage() {
        return stage;
    }

    public static void setStage(Stage stage) {
        App.stage = stage;
    }
    public static void setLoggedInUser(User user) {
        App.loggedInUser = user;
    }

    public static User getLoggedInUser() {
        return loggedInUser;
    }
    public static void removeUser(User user) {
        App.allUsers.remove(user);
        App.setLoggedInUser(null);
    }
    public static void saveAppState(String filename) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(new ArrayList<>(allUsers));
            out.writeObject(loggedInUser);
        }
    }

    public static void loadAppState(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            allUsers = (ArrayList<User>) in.readObject();
            loggedInUser = (User) in.readObject();
        }
    }

    public static ArrayList<UserScore> generateUserScores() {
        ArrayList<UserScore> result = new ArrayList<>();
        for (User user : allUsers) {
            UserScore userScore = new UserScore(user.getUsername(), user.getScore(), user.getLastWaveNumber(), user.getKills(), user.getKillsProductDifficulty(), user.getShoots());
            result.add(userScore);
        }
        return result;
    }
}
