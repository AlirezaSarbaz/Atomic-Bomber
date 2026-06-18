package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import model.App;
import model.Game;
import model.User;
import view.GameLauncher;
import view.MainMenu;
import view.ProfileMenu;
import view.SignUpMenu;

public class SignInMenuController {
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;

    public void signIn(MouseEvent mouseEvent) throws Exception {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        User user = App.getUserByUsername(username.getText().trim());
        if (username.getText().equals("")) {
            alert.setTitle("Atomic Bomber");
            alert.setContentText("Please enter your username.");
            alert.showAndWait();
        } else if (!username.getText().equals("") && !password.getText().equals("") &&  user == null) {
            alert.setTitle("Atomic Bomber");
            alert.setContentText("There is no existing account with this username.");
            alert.showAndWait();
            username.clear();
            password.clear();
        } else if (!username.getText().equals("") && password.getText().equals("")) {
            alert.setTitle("Atomic Bomber");
            alert.setContentText("Please enter your password.");
            alert.showAndWait();
        } else if (user != null && !user.getPassword().equals(password.getText())) {
            alert.setTitle("Atomic Bomber");
            alert.setContentText("Password is incorrect.");
            alert.showAndWait();
            password.clear();
        } else {
            App.setLoggedInUser(user);
            new MainMenu().start(App.getStage());
        }
    }

    public void signUp(MouseEvent mouseEvent) throws Exception {
        new SignUpMenu().start(App.getStage());
    }

    public void playAsAGuest(MouseEvent mouseEvent) throws Exception{
        User guestUser = new User("random", "ehem", true);
        App.addNewUser(guestUser);
        App.setLoggedInUser(guestUser);
        Game newGame = new Game(App.getLoggedInUser().getSetting());
        newGame.startGame();
        App.getLoggedInUser().setCurrentGame(newGame);
        GameLauncher gameLauncher = new GameLauncher();
        gameLauncher.start(App.getStage());
    }
}
