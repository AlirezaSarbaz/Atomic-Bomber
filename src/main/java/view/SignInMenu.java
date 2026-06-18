package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.App;
import model.Size;

import java.io.IOException;

public class SignInMenu extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    private static final String APP_STATE_FILE = "appState.ser";


    @Override
    public void start(Stage stage) throws Exception {
        try {
            App.loadAppState(APP_STATE_FILE);
        } catch (IOException | ClassNotFoundException e) {
        }

        stage.setTitle("Sign In Menu");
        stage.setResizable(false);
        stage.centerOnScreen();

        Image icon = new Image(SignInMenu.class.getResource("/Images/icon.jpg").toExternalForm());
        stage.getIcons().add(icon);
        FXMLLoader fxmlLoader = new FXMLLoader();
        Pane pane = fxmlLoader.load(SignInMenu.class.getResource("/FXML/SignInMenu.fxml"));

        pane.setBackground(new Background(createBackgroundImage()));


        stage.setScene(new Scene(pane));


        if (App.getLoggedInUser() != null &&  App.getLoggedInUser().getSetting().isBlackAndWhite()) {
            ColorAdjust grayScale = new ColorAdjust();
            grayScale.setSaturation(-1);
            stage.getScene().getRoot().setEffect(grayScale);
        }

        App.setStage(stage);
        stage.show();
    }

    private BackgroundImage createBackgroundImage () {
        Image image = new Image(SignInMenu.class.getResource("/Images/instructions.png").toExternalForm(), Size.SIGN_IN_MENU_WIDTH.getSize(), Size.SIGN_IN_MENU_HEIGHT.getSize(), false, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }
}