package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import model.App;
import view.AvatarMenu;
import view.MainMenu;
import view.SignInMenu;

public class ProfileMenuController {
    @FXML
    private TextField newUsername;
    @FXML
    private TextField newPassword;

    public void goToSignInMenu(MouseEvent mouseEvent) throws Exception {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("Are you Sure?");
        alert.showAndWait();
        if (alert.getResult() == ButtonType.OK) {
            App.setLoggedInUser(null);
            new SignInMenu().start(App.getStage());
        }
    }

    public void removeAccount(MouseEvent mouseEvent) throws Exception {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("Are you Sure?");
        alert.showAndWait();
        if (alert.getResult() == ButtonType.OK) {
            new SignInMenu().start(App.getStage());
            App.removeUser(App.getLoggedInUser());
        }
    }

    public void changeAvatar(MouseEvent mouseEvent) throws Exception {
        new AvatarMenu().start(App.getStage());
    }

    public void changeUsername(MouseEvent mouseEvent) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        if (newUsername.getText().equals("")) {
            alert.setContentText("Please enter an username.");
            alert.showAndWait();
        } else if (newUsername.getText().equals(App.getLoggedInUser().getUsername())) {
            alert.setContentText("Please enter a new username.");
            newUsername.clear();
            alert.showAndWait();
        } else if (App.getUserByUsername(newUsername.getText()) != null) {
            alert.setContentText("Username already exist.");
            newUsername.clear();
            alert.showAndWait();
        } else {
            App.getLoggedInUser().setUsername(newUsername.getText());
            newUsername.clear();
        }
    }

    public void changePassword(MouseEvent mouseEvent) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        if (newPassword.getText().equals("")) {
            alert.setContentText("Please enter a password.");
            alert.showAndWait();
        } else if (newPassword.getText().equals(App.getLoggedInUser().getPassword())) {
            alert.setContentText("Please enter a new password.");
            newPassword.clear();
            alert.showAndWait();
        } else {
            App.getLoggedInUser().setPassword(newPassword.getText());
            newPassword.clear();
        }
    }

    public void gotToMainMenu(MouseEvent mouseEvent) throws Exception {
        new MainMenu().start(App.getStage());
    }
}
