package view;

import controller.AvatarMenuController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.App;
import model.Size;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

public class AvatarMenu extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader();
        Pane pane = fxmlLoader.load(SignUpMenu.class.getResource("/FXML/AvatarMenu.fxml"));
        pane.setBackground(new Background(createBackgroundImage()));
        stage.setScene(new Scene(pane));

        if (App.getLoggedInUser() != null &&  App.getLoggedInUser().getSetting().isBlackAndWhite()) {
            ColorAdjust grayScale = new ColorAdjust();
            grayScale.setSaturation(-1);
            stage.getScene().getRoot().setEffect(grayScale);
        }

        ImageView imageView = new ImageView(App.getLoggedInUser().getAvatarImage());
        imageView.setY(100);
        imageView.setX(100);
        imageView.setFitWidth(120);
        imageView.setFitHeight(160);

        Button chooseImageButton = getButton(stage);
        pane.getChildren().add(chooseImageButton);

        Rectangle rectangle = getRectangle(stage, imageView);
        pane.getChildren().addAll(rectangle, imageView);
        updateAvatars(pane);


        stage.setTitle("Avatar Menu");
        stage.centerOnScreen();
        stage.show();
    }

    private Rectangle getRectangle(Stage stage, ImageView imageView) {
        Rectangle rectangle = new Rectangle(140, 180);
        ;
        rectangle.setOnDragOver(event -> {
            if (event.getGestureSource() != rectangle && event.getDragboard().hasFiles()) {
                event.acceptTransferModes(TransferMode.COPY);
            }
            event.consume();
        });

        rectangle.setOnDragDropped((DragEvent event) -> {
            Dragboard db = event.getDragboard();
            boolean success = false;
            if (db.hasFiles()) {
                Image image = new Image(db.getFiles().get(0).toURI().toString());
                imageView.setImage(image);
                App.getLoggedInUser().setAvatarImage(image);
                success = true;
            }
            event.setDropCompleted(success);
            event.consume();
            try {
                this.start(stage);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        rectangle.setFill(Color.LIGHTGRAY);
        rectangle.setY(90);
        rectangle.setX(90);
        return rectangle;
    }

    private Button getButton(Stage stage) {
        Button chooseImageButton = new Button("Browse Image");
        chooseImageButton.setLayoutX(360);
        chooseImageButton.setLayoutY(228);
        chooseImageButton.setCursor(Cursor.HAND);
        chooseImageButton.setStyle("-fx-font-size: 16; -fx-background-color: TRANSPARENT; -fx-border-color: TRANSPARENT; -fx-text-fill: WHITE");
        chooseImageButton.setOnAction(event -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.gif"));
            fileChooser.setTitle("Browse Image File");
            File selectedFile = fileChooser.showOpenDialog(stage);
            if (selectedFile != null) {
                Image image = new Image(selectedFile.toURI().toString());
                App.getLoggedInUser().setAvatarImage(image);
                try {
                    this.start(stage);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        });
        return chooseImageButton;
    }

    private BackgroundImage createBackgroundImage() {
        Image image = new Image(SignInMenu.class.getResource("/Images/sky.png").toExternalForm(), Size.AVATAR_MENU_WIDTH.getSize(), Size.AVATAR_MENU_HEIGHT.getSize(), false, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }

    private void updateAvatars(Pane pane) {
        ArrayList<Image> images = new ArrayList<>(Arrays.asList(
                new Image(AvatarMenu.class.getResource("/Images/Avatars/1.png").toExternalForm()),
                new Image(AvatarMenu.class.getResource("/Images/Avatars/2.png").toExternalForm()),
                new Image(AvatarMenu.class.getResource("/Images/Avatars/3.png").toExternalForm()),
                new Image(AvatarMenu.class.getResource("/Images/Avatars/4.png").toExternalForm()),
                new Image(AvatarMenu.class.getResource("/Images/Avatars/5.png").toExternalForm())
        ));
        ArrayList<ImageView> imageViews = new ArrayList<>(Arrays.asList(
                new ImageView(),
                new ImageView(),
                new ImageView(),
                new ImageView(),
                new ImageView()
        ));
        int j = 0;
        for (int i = 0; i < 5; i++) {
            if (!App.getLoggedInUser().getAvatarImage().getUrl().equals(images.get(i).getUrl())) {
                imageViews.get(j).setImage(images.get(i));
                j++;
            }
        }
        if (j == 4) {
            imageViews.get(0).setY(390);
            imageViews.get(0).setX(150);
            imageViews.get(0).setFitWidth(90);
            imageViews.get(0).setFitHeight(120);

            imageViews.get(1).setY(390);
            imageViews.get(1).setX(270);
            imageViews.get(1).setFitWidth(90);
            imageViews.get(1).setFitHeight(120);

            imageViews.get(2).setY(390);
            imageViews.get(2).setX(390);
            imageViews.get(2).setFitWidth(90);
            imageViews.get(2).setFitHeight(120);

            imageViews.get(3).setY(390);
            imageViews.get(3).setX(510);
            imageViews.get(3).setFitWidth(90);
            imageViews.get(3).setFitHeight(120);
        } else if (j == 5) {
            imageViews.get(0).setY(390);
            imageViews.get(0).setX(95);
            imageViews.get(0).setFitWidth(90);
            imageViews.get(0).setFitHeight(120);

            imageViews.get(1).setY(390);
            imageViews.get(1).setX(215);
            imageViews.get(1).setFitWidth(90);
            imageViews.get(1).setFitHeight(120);

            imageViews.get(2).setY(390);
            imageViews.get(2).setX(335);
            imageViews.get(2).setFitWidth(90);
            imageViews.get(2).setFitHeight(120);

            imageViews.get(3).setY(390);
            imageViews.get(3).setX(455);
            imageViews.get(3).setFitWidth(90);
            imageViews.get(3).setFitHeight(120);

            imageViews.get(4).setY(390);
            imageViews.get(4).setX(575);
            imageViews.get(4).setFitWidth(90);
            imageViews.get(4).setFitHeight(120);
        }
        imageViews.get(0).setCursor(Cursor.HAND);
        imageViews.get(0).setOnMouseClicked(mouseEvent -> {
            App.getLoggedInUser().setAvatarImage(imageViews.get(0).getImage());
            try {
                this.start(App.getStage());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        imageViews.get(1).setCursor(Cursor.HAND);
        imageViews.get(1).setOnMouseClicked(mouseEvent -> {
            App.getLoggedInUser().setAvatarImage(imageViews.get(1).getImage());
            try {
                this.start(App.getStage());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        imageViews.get(2).setCursor(Cursor.HAND);
        imageViews.get(2).setOnMouseClicked(mouseEvent -> {
            App.getLoggedInUser().setAvatarImage(imageViews.get(2).getImage());
            try {
                this.start(App.getStage());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        imageViews.get(3).setCursor(Cursor.HAND);
        imageViews.get(3).setOnMouseClicked(mouseEvent -> {
            App.getLoggedInUser().setAvatarImage(imageViews.get(3).getImage());
            try {
                this.start(App.getStage());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        imageViews.get(4).setCursor(Cursor.HAND);
        imageViews.get(4).setOnMouseClicked(mouseEvent -> {
            App.getLoggedInUser().setAvatarImage(imageViews.get(4).getImage());
            try {
                this.start(App.getStage());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        pane.getChildren().addAll(imageViews);
    }
}
