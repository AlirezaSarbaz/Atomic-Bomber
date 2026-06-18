package view;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.App;
import model.Size;
import model.UserScore;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;

public class ScoreBoard extends Application {
    private ComboBox<String> comboBox;
    private VBox scoresVBox = new VBox();

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader();
        Pane pane = fxmlLoader.load(MainMenu.class.getResource("/FXML/ScoreBoard.fxml"));
        pane.setBackground(new Background(createBackgroundImage()));

        scoresVBox.setLayoutY(170);
        scoresVBox.setLayoutX(80);

        if (App.getLoggedInUser() != null && App.getLoggedInUser().getSetting().isBlackAndWhite()) {
            ColorAdjust grayScale = new ColorAdjust();
            grayScale.setSaturation(-1);
            stage.getScene().getRoot().setEffect(grayScale);
        }

        comboBox = new ComboBox<>(FXCollections.observableArrayList("Score", "Kills", "Difficulty", "Accuracy"));
        comboBox.setValue("Score");

        comboBox.setLayoutX(210);
        comboBox.setLayoutY(90);

        ArrayList<UserScore> userScores = App.generateUserScores();
        sortUserScoresByScore(userScores);
        displayScores(userScores, comboBox.getValue());

        comboBox.setOnAction(event -> {
            String selected = comboBox.getValue();
            switch (selected) {
                case "Score":
                    sortUserScoresByScore(userScores);
                    break;
                case "Kills":
                    sortUserScoresByKills(userScores);
                    break;
                case "Difficulty":
                    sortUserScoresByDifficulty(userScores);
                    break;
                case "Accuracy":
                    sortUserScoresByAccuracy(userScores);
                    break;
            }
            displayScores(userScores, comboBox.getValue());
        });

        pane.getChildren().addAll(comboBox, scoresVBox);

        stage.setScene(new Scene(pane));
        stage.setTitle("Score Board");
        stage.centerOnScreen();
        pane.getScene().getStylesheets().add(getClass().getResource("/CSS/Styles.css").toExternalForm());
        stage.show();
    }

    private BackgroundImage createBackgroundImage() {
        Image image = new Image(SignInMenu.class.getResource("/Images/sky.png").toExternalForm(), Size.SCORE_BOARD_WIDTH.getSize(), Size.SCORE_BOARD_HEIGHT.getSize(), false, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }
    private void sortUserScoresByScore(ArrayList<UserScore> userScores) {
        userScores.sort(Comparator.comparingInt(UserScore::getScore)
                .thenComparingInt(UserScore::getWaveNumber).reversed());
    }

    private void sortUserScoresByKills(ArrayList<UserScore> userScores) {
        userScores.sort(Comparator.comparingInt(UserScore::getKills)
                .thenComparingInt(UserScore::getWaveNumber).reversed());
    }

    private void sortUserScoresByDifficulty(ArrayList<UserScore> userScores) {
        userScores.sort(Comparator.comparingInt(UserScore::getDifficultyProduct)
                .thenComparingInt(UserScore::getWaveNumber).reversed());
    }

    private void sortUserScoresByAccuracy(ArrayList<UserScore> userScores) {
        userScores.sort(Comparator.comparingDouble(UserScore::getAccuracy)
                .thenComparingInt(UserScore::getWaveNumber).reversed());
    }
    private void displayScores(ArrayList<UserScore> userScores, String comboBoxValue) {
        scoresVBox.getChildren().clear();
        for (int i = 0; i < Math.min(10 , userScores.size()); i++) {
            UserScore userScore = userScores.get(i);
            Label scoreLabel = new Label();
            if (comboBoxValue.equals("Score")) {
                scoreLabel.setText((i + 1) + "." + userScore.getUsername() + "   Score:  " + userScore.getScore() + "  Last Wave Number:   " + userScore.getWaveNumber());
            } else if (comboBoxValue.equals("Kills")) {
                scoreLabel.setText((i + 1) + "." + userScore.getUsername() + "   Kills:  " + userScore.getKills() + "  Last Wave Number:   " + userScore.getWaveNumber());
            } else if (comboBoxValue.equals("Difficulty")) {
                scoreLabel.setText((i + 1) + "." + userScore.getUsername() + "   Difficulty:  " + userScore.getDifficultyProduct());
            } else if (comboBoxValue.equals("Accuracy")) {
                DecimalFormat df = new DecimalFormat("#.00");
                String formattedValue = df.format(userScore.getAccuracy());
                scoreLabel.setText((i + 1) + "." + userScore.getUsername() + "   Accuracy:  " +  formattedValue + "%" + "  Last Wave Number:   " + userScore.getWaveNumber());
            }
            if (i == 0) {
                scoreLabel.getStyleClass().add("first");
            } else if (i == 1) {
                scoreLabel.getStyleClass().add("second");
            } else if (i == 2) {
                scoreLabel.getStyleClass().add("third");
            } else {
                scoreLabel.getStyleClass().add("other");
            }
            scoresVBox.getChildren().add(scoreLabel);
        }
    }
}
