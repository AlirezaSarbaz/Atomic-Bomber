package view;

import controller.MainMenuController;
import controller.SignUpMenuController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import model.App;
import model.Size;

public class MainMenu extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader();
        Pane pane = fxmlLoader.load(MainMenu.class.getResource("/FXML/MainMenu.fxml"));

        ImageView imageView = new ImageView(App.getLoggedInUser().getAvatarImage());
        imageView.setY(90);
        imageView.setX(90);
        imageView.setFitWidth(180);
        imageView.setFitHeight(240);

        VBox vBox = getvBox();

        pane.getChildren().add(vBox);

        pane.setBackground(new Background(createBackgroundImage()));

        Rectangle rectangle = new Rectangle(200, 260);
        rectangle.setFill(Color.LIGHTGRAY);
        rectangle.setY(80);
        rectangle.setX(80);
        pane.getChildren().addAll(rectangle, imageView);

        stage.setScene(new Scene(pane));


        if (App.getLoggedInUser() != null && App.getLoggedInUser().getSetting().isBlackAndWhite()) {
            ColorAdjust grayScale = new ColorAdjust();
            grayScale.setSaturation(-1);
            stage.getScene().getRoot().setEffect(grayScale);
        }
        stage.centerOnScreen();

        stage.setTitle("Main Menu");
        stage.show();
    }

    private static VBox getvBox() {
        Label label1 = new Label("Your Username:");
        label1.setStyle("-fx-alignment: CENTER; -fx-text-fill: WHITE; -fx-font-size: 24");
        Label label2 = new Label(App.getLoggedInUser().getUsername());
        label2.setStyle("-fx-alignment: CENTER; -fx-text-fill: WHITE; -fx-font-size: 24");

        VBox vBox = new VBox(label1, label2);
        vBox.setStyle("-fx-alignment: CENTER; -fx-pref-height: 160; -fx-pref-width: 300; -fx-spacing: 15;");
        vBox.setLayoutX(375);
        vBox.setLayoutY(95);
        return vBox;
    }

    private BackgroundImage createBackgroundImage() {
        Image image = new Image(SignInMenu.class.getResource("/Images/sky.png").toExternalForm(), Size.MAIN_MENU_WIDTH.getSize(), Size.MAIN_MENU_HEIGHT.getSize(), false, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }
}
