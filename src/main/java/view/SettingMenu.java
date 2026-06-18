package view;

import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.App;
import model.Setting;
import model.Size;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class SettingMenu extends Application {
    private ArrayList<ComboBox> comboBoxes = new ArrayList<>();
    private controller.SettingMenu controller = new controller.SettingMenu();

    @Override
    public void start(Stage stage) throws Exception {
        Setting setting = App.getLoggedInUser().getSetting();
        FXMLLoader fxmlLoader = new FXMLLoader();
        Pane pane = fxmlLoader.load(MainMenu.class.getResource("/FXML/SettingMenu.fxml"));

        pane.setBackground(new Background(createBackgroundImage()));

        stage.setScene(new Scene(pane));

        if (App.getLoggedInUser() != null && App.getLoggedInUser().getCurrentGame() != null && App.getLoggedInUser().getCurrentGame().getSetting().isBlackAndWhite()) {
            ColorAdjust grayScale = new ColorAdjust();
            grayScale.setSaturation(-1);
            stage.getScene().getRoot().setEffect(grayScale);
        }

        ComboBox<String> difficultyComboBox = generateComboBox(setting.getDifficulty(), new ArrayList<>(Arrays.asList("Easy", "Medium", "Hard")), 150, 100);
        difficultyComboBox.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                controller.changeDifficulty(newValue);
            }
        });

        ComboBox<String> muteComboBox = generateComboBox(setting.getMute(), new ArrayList<>(Arrays.asList("Unmute", "Mute")), 300, 100);

        muteComboBox.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                controller.changeMute(newValue);
            }
        });

        ComboBox<String> blackAndwhiteComboBox = generateComboBox(setting.getBlackAndWhite(), new ArrayList<>(Arrays.asList("Regular", "Black and White")), 450, 100);
        blackAndwhiteComboBox.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                ColorAdjust grayScale = new ColorAdjust();
                if (newValue.equals("Black and White")) {
                    grayScale.setSaturation(-1);
                } else {
                    grayScale.setSaturation(0);
                }
                stage.getScene().getRoot().setEffect(grayScale);
                controller.changeBlackAndWhite(newValue);
            }
        });
        ComboBox<KeyCode> rightMoveComboBox = generateKeyCodeComboBox(150, 200);
        rightMoveComboBox.setValue(setting.getRightKeyCode());
        rightMoveComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(rightMoveComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    rightMoveComboBox.setValue(keyCode);
                } else {
                    controller.changeRightMoveKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> leftMoveComboBox = generateKeyCodeComboBox(300, 200);
        leftMoveComboBox.setValue(setting.getLeftKeyCode());
        leftMoveComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(leftMoveComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    leftMoveComboBox.setValue(keyCode);
                } else {
                    controller.changeLeftMoveKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> upMoveComboBox = generateKeyCodeComboBox(450, 200);
        upMoveComboBox.setValue(setting.getUpKeyCode());
        upMoveComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(upMoveComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    upMoveComboBox.setValue(keyCode);
                } else {
                    controller.changeUpMoveKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> downMoveComboBox = generateKeyCodeComboBox(150, 300);
        downMoveComboBox.setValue(setting.getDownKeyCode());
        downMoveComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(downMoveComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    downMoveComboBox.setValue(keyCode);
                } else {
                    controller.changeDownMoveKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> shootingBombComboBox = generateKeyCodeComboBox(300, 300);
        shootingBombComboBox.setValue(setting.getShootingBomb());
        shootingBombComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(shootingBombComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    shootingBombComboBox.setValue(keyCode);
                } else {
                    controller.changeShootingBombKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> shootingClusterComboBox = generateKeyCodeComboBox(450, 300);
        shootingClusterComboBox.setValue(setting.getShootingCluster());
        shootingClusterComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(shootingClusterComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    shootingClusterComboBox.setValue(keyCode);
                } else {
                    controller.changeClusterBombKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> shootingRadioActiveComboBox = generateKeyCodeComboBox(150, 400);
        shootingRadioActiveComboBox.setValue(setting.getShootingRadioActive());
        shootingRadioActiveComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(shootingRadioActiveComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    shootingRadioActiveComboBox.setValue(keyCode);
                } else {
                    controller.changeRadioActiveKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> freezeMapComboBox = generateKeyCodeComboBox(300, 400);
        freezeMapComboBox.setValue(setting.getFreezeMap());
        freezeMapComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(freezeMapComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    freezeMapComboBox.setValue(keyCode);
                } else {
                    controller.changeFreezeMapKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> passWaveComboBox = generateKeyCodeComboBox(450, 400);
        passWaveComboBox.setValue(setting.getPassWave());
        passWaveComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(passWaveComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    passWaveComboBox.setValue(keyCode);
                } else {
                    controller.changePassWaveKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> gainClusterComboBox = generateKeyCodeComboBox(150, 500);
        gainClusterComboBox.setValue(setting.getEarningCluster());
        gainClusterComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(gainClusterComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    gainClusterComboBox.setValue(keyCode);
                } else {
                    controller.changeGainClusterKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> gainRadioActiveBombComboBox = generateKeyCodeComboBox(300, 500);
        gainRadioActiveBombComboBox.setValue(setting.getEarningRadioActiveBomb());
        gainRadioActiveBombComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(gainRadioActiveBombComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    gainRadioActiveBombComboBox.setValue(keyCode);
                } else {
                    controller.changeGainRadioActiveKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> gainHpComboBox = generateKeyCodeComboBox(450, 500);
        gainHpComboBox.setValue(setting.getIncreaseHp());
        gainHpComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(gainHpComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    gainHpComboBox.setValue(keyCode);
                } else {
                    controller.changeGainHpKeyCode(t1);
                }
            }
        });

        ComboBox<KeyCode> randomTankComboBox = generateKeyCodeComboBox(300, 600);
        randomTankComboBox.setValue(setting.getRandomTank());
        randomTankComboBox.valueProperty().addListener(new ChangeListener<KeyCode>() {
            @Override
            public void changed(ObservableValue<? extends KeyCode> observableValue, KeyCode keyCode, KeyCode t1) {
                if (!canChangeComboBox(randomTankComboBox)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Validation Error");
                    alert.setHeaderText(null);
                    alert.setContentText("The selected value is already used in another ComboBox.");
                    alert.showAndWait();
                    randomTankComboBox.setValue(keyCode);
                } else {
                    controller.changeRandomTankKeyCode(t1);
                }
            }
        });

        comboBoxes.addAll(Arrays.asList( rightMoveComboBox, leftMoveComboBox, upMoveComboBox, downMoveComboBox, shootingBombComboBox,
                shootingClusterComboBox, shootingRadioActiveComboBox, freezeMapComboBox, passWaveComboBox,
                gainClusterComboBox, gainRadioActiveBombComboBox, gainHpComboBox, randomTankComboBox));

        pane.getChildren().addAll(difficultyComboBox, muteComboBox, blackAndwhiteComboBox,
                rightMoveComboBox, leftMoveComboBox, upMoveComboBox, downMoveComboBox, shootingBombComboBox,
                shootingClusterComboBox, shootingRadioActiveComboBox, freezeMapComboBox, passWaveComboBox,
                gainClusterComboBox, gainRadioActiveBombComboBox, gainHpComboBox, randomTankComboBox
        );
        pane.getScene().getStylesheets().add(getClass().getResource("/CSS/Styles.css").toExternalForm());
        stage.setTitle("Setting");
        stage.show();
    }
    private boolean canChangeComboBox(ComboBox comboBox) {
        for (ComboBox comboBox1 : comboBoxes) {
            if (comboBox1 != comboBox && comboBox1.getValue() == comboBox.getValue()) {
                return false;
            }
        }
        return true;
    }

    private ComboBox<KeyCode> generateKeyCodeComboBox(double x, double y){
        List<KeyCode> allowedKeys = Arrays.asList(
                KeyCode.A, KeyCode.B, KeyCode.C, KeyCode.D, KeyCode.E, KeyCode.F, KeyCode.G, KeyCode.H,
                KeyCode.I, KeyCode.J, KeyCode.K, KeyCode.L, KeyCode.M, KeyCode.N, KeyCode.O, KeyCode.P,
                KeyCode.Q, KeyCode.R, KeyCode.S, KeyCode.T, KeyCode.U, KeyCode.V, KeyCode.W, KeyCode.X,
                KeyCode.Y, KeyCode.Z,
                KeyCode.TAB, KeyCode.CONTROL, KeyCode.UP, KeyCode.DOWN, KeyCode.LEFT, KeyCode.RIGHT
        );
        ComboBox<KeyCode> comboBox = new ComboBox<>();
        comboBox.setLayoutX(x);
        comboBox.setLayoutY(y);
        comboBox.getItems().addAll(allowedKeys);
        return comboBox;
    }

    private ComboBox<String> generateComboBox(String defaultValue, ArrayList<String> allValues, double x, double y) {
        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.getItems().addAll(allValues);
        comboBox.setValue(defaultValue);
        comboBox.setTranslateX(x);
        comboBox.setTranslateY(y);
        return comboBox;
    }

    private BackgroundImage createBackgroundImage() {
        Image image = new Image(SignInMenu.class.getResource("/Images/sky.png").toExternalForm(), Size.SETTING_MENU_WIDTH.getSize(), Size.SETTING_MENU_HEIGHT.getSize(), false, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }
}
