package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import model.App;
import model.User;
import view.MainMenu;
import view.ProfileMenu;
import view.SignInMenu;

public class SignUpMenuController {
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;

    public void backToSignInMenu(MouseEvent mouseEvent) throws Exception {
        new SignInMenu().start(App.getStage());
    }

    public void signUp(MouseEvent mouseEvent) throws Exception {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        User user = App.getUserByUsername(username.getText());
        if (username.getText().equals("")) {
            alert.setContentText("Please enter username.");
            alert.showAndWait();
        } else if (user != null) {
            alert.setContentText("Username already exist.");
            alert.showAndWait();
            username.clear();
            password.clear();
        } else if (password.getText().equals("")) {
            alert.setContentText("Please enter password.");
            alert.showAndWait();
        } else {
            User loggedInUser = new User(username.getText().trim(), password.getText(), false);
            App.addNewUser(loggedInUser);
            App.setLoggedInUser(loggedInUser);
            new MainMenu().start(App.getStage());
        }
    }
}
