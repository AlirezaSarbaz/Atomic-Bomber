package view;

import controller.SignUpMenuController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.App;
import model.Size;

public class SignUpMenu extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader();
        Pane pane = fxmlLoader.load(SignUpMenu.class.getResource("/FXML/SignUpMenu.fxml"));
        stage.setScene(new Scene(pane));

        if (App.getLoggedInUser() != null &&  App.getLoggedInUser().getSetting().isBlackAndWhite()) {
            ColorAdjust grayScale = new ColorAdjust();
            grayScale.setSaturation(-1);
            stage.getScene().getRoot().setEffect(grayScale);
        }

        pane.setBackground(new Background(createBackgroundImage()));

        stage.centerOnScreen();
        stage.setTitle("Sign Up Menu");
        stage.show();
    }
    private BackgroundImage createBackgroundImage () {
        Image image = new Image(SignInMenu.class.getResource("/Images/sky.png").toExternalForm(), Size.SIGN_UP_MENU_WIDTH.getSize(),Size.SIGN_UP_MENU_HEIGHT.getSize(), false, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }
}
