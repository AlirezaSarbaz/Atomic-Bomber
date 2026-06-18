package view;

import controller.ProfileMenuController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import model.App;
import model.Size;

public class ProfileMenu extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader();
        Pane pane = fxmlLoader.load(SignUpMenu.class.getResource("/FXML/ProfileMenu.fxml"));
        pane.setBackground(new Background(createBackgroundImage()));

        ImageView imageView = new ImageView(App.getLoggedInUser().getAvatarImage());
        imageView.setY(90);
        imageView.setX(90);
        imageView.setFitWidth(180);
        imageView.setFitHeight(240);

        stage.setScene(new Scene(pane));


        if (App.getLoggedInUser() != null &&  App.getLoggedInUser().getSetting().isBlackAndWhite()) {
            ColorAdjust grayScale = new ColorAdjust();
            grayScale.setSaturation(-1);
            stage.getScene().getRoot().setEffect(grayScale);
        }

        Rectangle rectangle = new Rectangle(200, 260);
        rectangle.setFill(Color.LIGHTGRAY);
        rectangle.setY(80);
        rectangle.setX(80);
        pane.getChildren().addAll(rectangle, imageView);

        stage.setTitle("Profile Menu");
        stage.centerOnScreen();
        stage.show();
    }
    private BackgroundImage createBackgroundImage () {
        Image image = new Image(SignInMenu.class.getResource("/Images/sky.png").toExternalForm(), Size.PROFILE_MENU_WIDTH.getSize(),Size.PROFILE_MENU_HEIGHT.getSize(), false, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }
}
