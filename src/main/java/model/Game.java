package model;

import controller.GameController;
import controller.KeyMenuController;
import javafx.animation.*;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.util.Duration;
import model.components.*;
import view.GameLauncher;
import view.MainMenu;
import view.SignInMenu;
import view.animations.*;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Game {
    private Pane pane;
    private double WIDTH = Size.GAME_WIDTH.getSize();
    private double HEIGHT = Size.GAME_HEIGHT.getSize();
    private double MAX_HEIGHT = 200;
    private double MIN_HEIGHT = 30;
    private Plane plane;
    private Setting setting;
    private IntegerProperty numberOfRadioActiveBombs;
    private IntegerProperty numberOfClusters;
    private boolean isBombInGame;
    private Hill hill;
    private GameLauncher gameLauncher;
    private ArrayList<Component> components;
    private ArrayList<AnimationTimer> animationTimers;
    private ArrayList<Transition> transitions;
    private SimpleIntegerProperty waveNumber;
    private ArrayList<Timeline> timelines;
    private ArrayList<Bonus> bonusesInGame;
    private ArrayList<BlastAnimation> blastAnimations;
    private ArrayList<FireAnimation> fireAnimations;
    private SimpleIntegerProperty hp;
    private ArrayList<MediaPlayer> mediaPlayers;
    private int shoots;
    private double iceAbilityMaxValue;
    private IntegerProperty iceAbility;
    private IntegerProperty kills;
    private ArrayList<RadioActiveAnimation> radioActiveAnimations;
    private MediaPlayer backGroundSong;
    private Timeline accuracyShow;
    private GameController controller;

    public Game(Setting setting) {
        this.accuracyShow = new Timeline(new KeyFrame(Duration.seconds(3)));
        this.radioActiveAnimations = new ArrayList<>();
        this.iceAbility = new SimpleIntegerProperty(0);
        this.iceAbilityMaxValue = 100;
        this.kills = new SimpleIntegerProperty(0);
        this.mediaPlayers = new ArrayList<>();
        this.fireAnimations = new ArrayList<>();
        this.blastAnimations = new ArrayList<>();
        this.bonusesInGame = new ArrayList<>();
        this.timelines = new ArrayList<>();
        this.components = new ArrayList<>();
        this.animationTimers = new ArrayList<>();
        this.transitions = new ArrayList<>();
        this.pane = new Pane();
        setSize(this.pane);
        this.pane.setBackground(new Background(createBackground()));
        this.isBombInGame = false;
        this.numberOfClusters = new SimpleIntegerProperty(0);
        this.numberOfRadioActiveBombs = new SimpleIntegerProperty(0);
        this.hill = new Hill();
        this.plane = new Plane();
        this.pane.getChildren().addAll(hill.getPath(), plane);
        this.waveNumber = new SimpleIntegerProperty(1);
        this.hp = new SimpleIntegerProperty(2);
        this.setting = setting;
        PlaneMove planeMove = new PlaneMove(this);
        plane.setPlaneMove(planeMove);
        this.addNewTransition(planeMove);
        this.controller = new GameController();
    }

    private double calculateAccuracy() {
        if (shoots != 0) {
            return (((double) (kills.get()) / shoots) * 100);
        } else {
            return 0.00;
        }
    }

    public Setting getSetting() {
        return setting;
    }

    private void generatePropertiesBox() {
        HBox hBox = new HBox(35);
        hBox.setTranslateX(50);
        hBox.setTranslateY(50);
        hBox.setSpacing(10);

        Rectangle rectangle = new Rectangle(80, 30);
        rectangle.setFill(Color.LIGHTGRAY);
        rectangle.setArcWidth(20);
        rectangle.setArcHeight(20);
        Rectangle filledRectangle = new Rectangle();

        filledRectangle.setFill(Color.rgb(42, 64, 233));
        filledRectangle.heightProperty().bind(rectangle.heightProperty());
        filledRectangle.widthProperty().bind(rectangle.widthProperty().multiply(iceAbility.divide(iceAbilityMaxValue)));
        filledRectangle.setArcWidth(20);
        filledRectangle.setArcHeight(20);

        StackPane stackPane = new StackPane();
        stackPane.getChildren().addAll(rectangle, filledRectangle);

        Label killsLabel = new Label();
        killsLabel.textProperty().bind(kills.asString("Kills: %d"));

        Label radioActiveLabel = new Label();
        radioActiveLabel.textProperty().bind(numberOfRadioActiveBombs.asString(" : %d"));

        Label clusterLabel = new Label();
        clusterLabel.textProperty().bind(numberOfClusters.asString(" : %d"));

        Label hpLabel = new Label();
        hpLabel.textProperty().bind(hp.asString("hp: %d"));

        Label waveLabel = new Label();
        waveLabel.textProperty().bind(waveNumber.asString("wave: %d"));

        Label label4 = new Label("Ice Ability: ");

        Rectangle rectangle1 = new Rectangle(30, 30);
        rectangle1.setFill(new ImagePattern(new Image(Game.class.getResource("/Images/bonusRadioActive.png").toExternalForm())));

        Rectangle rectangle2 = new Rectangle(30, 30);
        rectangle2.setFill(new ImagePattern(new Image(Game.class.getResource("/Images/bonusCluster.png").toExternalForm())));

        HBox hBox1 = new HBox(30);
        hBox1.getChildren().addAll(rectangle1, radioActiveLabel);
        hBox1.getStyleClass().add("hbox-rounded-border");
        hBox1.setSpacing(10);

        HBox hBox2 = new HBox(30);
        hBox2.getChildren().addAll(rectangle2, clusterLabel);
        hBox2.getStyleClass().add("hbox-rounded-border");
        hBox2.setSpacing(10);

        HBox hBox3 = new HBox(30);
        hBox3.getChildren().add(killsLabel);
        hBox3.getStyleClass().add("hbox-rounded-border");

        HBox hBox4 = new HBox(30);
        hBox4.getChildren().add(hpLabel);
        hBox4.getStyleClass().add("hbox-rounded-border");

        HBox hBox5 = new HBox(30);
        hBox5.getChildren().add(waveLabel);
        hBox5.getStyleClass().add("hbox-rounded-border");

        HBox hBox6 = new HBox(30);
        hBox6.getChildren().addAll(label4, stackPane);
        hBox6.getStyleClass().add("hbox-rounded-border");

        ImageView imageView = new ImageView(new Image(Game.class.getResource("/Images/pauseGame.png").toExternalForm()));
        imageView.setFitWidth(50);
        imageView.setFitHeight(50);
        imageView.setCursor(Cursor.HAND);
        imageView.setOnMouseClicked(mouseEvent -> {
            try {
                generatePauseMenu();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        hBox.getChildren().addAll(hBox1, hBox2, hBox3, hBox4, hBox5, hBox6, imageView);
        pane.getChildren().add(hBox);
    }

    private void generatePauseMenu() throws Exception {
        controller.pauseGame(this);
        Stage unclosableStage = new Stage();
        unclosableStage.setTitle("Pause Menu");
        unclosableStage.getIcons().add( new Image(SignInMenu.class.getResource("/Images/icon.jpg").toExternalForm()));

        Pane newPane = new Pane();
        Scene secondScene = new Scene(newPane, 600, 300);
        unclosableStage.setScene(secondScene);
        newPane.setBackground(new Background(createBackgroundImage()));
        newPane.getScene().getStylesheets().add(getClass().getResource("/CSS/Styles.css").toExternalForm());
        Button resumeGame = new Button();
        resumeGame.setText("Resume Game");
        resumeGame.setLayoutX(30);
        resumeGame.setLayoutY(70);
        resumeGame.getStyleClass().add("pause-menu-button");
        resumeGame.setOnMouseClicked(mouseEvent -> {
            unclosableStage.close();
            controller.resumeGame(this);
        });
        Button showGameKeys = new Button();
        showGameKeys.setText("Show Game Keys");
        showGameKeys.setLayoutX(300);
        showGameKeys.setLayoutY(70);
        showGameKeys.getStyleClass().add("pause-menu-button");
        showGameKeys.setOnMouseClicked(mouseEvent -> {
            Stage newStage = new Stage();
            newStage.setTitle("Game Keys");
            newStage.getIcons().add( new Image(SignInMenu.class.getResource("/Images/icon.jpg").toExternalForm()));
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/FXML/KeyMenu.fxml"));
                Pane secondPane = fxmlLoader.load();
                newStage.setScene(new Scene(secondPane));
                secondPane.setBackground(new Background(createBackgroundImageForKeyMenu()));
                KeyMenuController keyMenuController = fxmlLoader.getController();
                keyMenuController.setLabels(setting);
                secondPane.getScene().getStylesheets().add(getClass().getResource("/CSS/Styles.css").toExternalForm());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            newStage.show();
            newStage.setResizable(false);
        });

        if (App.getLoggedInUser().isGuest()) {
            Button exitGame = new Button();
            exitGame.setText("Exit");
            exitGame.setLayoutX(250);
            exitGame.setLayoutY(170);
            exitGame.getStyleClass().add("pause-menu-button");
            newPane.getChildren().add(exitGame);
            exitGame.setOnMouseClicked(mouseEvent -> {
                unclosableStage.close();
                App.removeUser(App.getLoggedInUser());
                App.setLoggedInUser(null);
                try {
                    new SignInMenu().start(App.getStage());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
        } else {
            Button exitGameWithSaving = new Button();
            exitGameWithSaving.setText("Exit With Saving");
            exitGameWithSaving.setLayoutX(30);
            exitGameWithSaving.setLayoutY(170);
            exitGameWithSaving.getStyleClass().add("pause-menu-button");

            Button exitGameWithOutSaving = new Button();
            exitGameWithOutSaving.setText("Exit WithOut Saving");
            exitGameWithOutSaving.setLayoutX(300);
            exitGameWithOutSaving.setLayoutY(170);
            exitGameWithOutSaving.getStyleClass().add("pause-menu-button");

            newPane.getChildren().addAll(exitGameWithOutSaving, exitGameWithSaving);

            exitGameWithOutSaving.setOnMouseClicked(mouseEvent -> {
                unclosableStage.close();
                try {
                    new MainMenu().start(App.getStage());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                App.getLoggedInUser().setCurrentGame(null);
            });
            exitGameWithSaving.setOnMouseClicked(mouseEvent -> {
                unclosableStage.close();
                try {
                    new MainMenu().start(App.getStage());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
        }

        unclosableStage.initModality(Modality.WINDOW_MODAL);
        unclosableStage.initOwner(App.getStage());

        newPane.getChildren().addAll(resumeGame, showGameKeys);

        unclosableStage.setOnCloseRequest(WindowEvent::consume);

        unclosableStage.show();
    }

    private BackgroundImage createBackgroundImage() {
        Image image = new Image(SignInMenu.class.getResource("/Images/sky.png").toExternalForm(), Size.PAUSE_MENU_WIDTH.getSize(), Size.SIGN_IN_MENU_HEIGHT.getSize(), false, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }
    private BackgroundImage createBackgroundImageForKeyMenu() {
        Image image = new Image(SignInMenu.class.getResource("/Images/sky.png").toExternalForm(), Size.KEY_MENU_WIDTH.getSize(), Size.KEY_MENU_HEIGHT.getSize(), false, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }

    public void addRadioActiveAnimation(RadioActiveAnimation radioActiveAnimation) {
        this.radioActiveAnimations.add(radioActiveAnimation);
    }

    public void removeRadioActiveAnimation(RadioActiveAnimation radioActiveAnimation) {
        this.radioActiveAnimations.remove(radioActiveAnimation);
    }

    public ArrayList<RadioActiveAnimation> getRadioActiveAnimations() {
        return radioActiveAnimations;
    }

    public void increaseIceAbility() {
        this.iceAbility.set(Math.min(100, iceAbility.intValue() + 10));
    }

    public void increaseShoots() {
        this.shoots++;
    }

    public void increaseKills() {
        this.kills.set(kills.get() + 1);
    }

    public ArrayList<MediaPlayer> getMediaPlayers() {
        return mediaPlayers;
    }

    public void addNewMediaPlayer(MediaPlayer mediaPlayer) {
        this.mediaPlayers.add(mediaPlayer);
    }

    public void removeMediaPlayer(MediaPlayer mediaPlayer) {
        this.mediaPlayers.remove(mediaPlayer);
    }

    public ArrayList<BlastAnimation> getBlastAnimations() {
        return blastAnimations;
    }

    public void addNewBlastAnimation(BlastAnimation blastAnimation) {
        this.blastAnimations.add(blastAnimation);
    }

    public void removeFireBlastAnimation(BlastAnimation blastAnimation) {
        this.blastAnimations.remove(blastAnimation);
    }

    public ArrayList<FireAnimation> getFireAnimations() {
        return fireAnimations;
    }

    public void addNewFireAnimation(FireAnimation fireAnimation) {
        this.fireAnimations.add(fireAnimation);
    }

    public void removeFireAnimation(FireAnimation fireAnimation) {
        this.fireAnimations.remove(fireAnimation);
    }

    public void setHill(Hill hill) {
        this.hill = hill;
    }

    public void increaseHp() {
        this.hp.set(hp.get() + 1);
    }

    public void decreaseHP() {
        this.hp.set(hp.get() - 1);
    }

    public int getHp() {
        return hp.get();
    }

    public void addBonus(Bonus bonus) {
        this.bonusesInGame.add(bonus);
    }

    public void removeBonus(Bonus bonus) {
        this.bonusesInGame.remove(bonus);
    }

    public ArrayList<Bonus> getBonusesInGame() {
        return bonusesInGame;
    }

    public ArrayList<Timeline> getTimelines() {
        return timelines;
    }

    public void addTimeline(Timeline timeline) {
        this.timelines.add(timeline);
    }

    public void addNewTransition(Transition transition) {
        this.transitions.add(transition);
    }

    public void removeTransition(Transition transition) {
        this.transitions.remove(transition);
    }

    public ArrayList<AnimationTimer> getAnimationTimers() {
        return animationTimers;
    }

    public ArrayList<Transition> getTransitions() {
        return transitions;
    }

    public void addNewAnimation(AnimationTimer animationTimer) {
        this.animationTimers.add(animationTimer);
    }

    public void removeAnimation(AnimationTimer animationTimer) {
        this.animationTimers.remove(animationTimer);
    }

    public void startGame() {
        generateRandomComponents();
    }

    public GameController getController() {
        return controller;
    }

    public void generateRandomComponents() {
        mediaPlayers.clear();
        Random random = new Random();
        if (waveNumber.get() == 1) {
            generatePropertiesBox();
            this.components.add(new Tree(this, random.nextInt(1, 3), random.nextDouble(20, 80)));
            this.components.add(new Tree(this, random.nextInt(1, 3), random.nextDouble(375, 450)));
            this.components.add(new Tree(this, random.nextInt(1, 3), random.nextDouble(750, 840)));
            this.components.add(new Bunker(this, random.nextDouble(130, 260)));
            this.components.add(new Bunker(this, random.nextDouble(860, 1040)));
            this.components.add(new Building(this, random.nextDouble(470, 610)));

            Truck truck1 = new Truck(random.nextBoolean(), 0.1, new MovableComponentsMove(this), random.nextDouble(500, 1000), this);
            Truck truck2 = new Truck(false, random.nextDouble(7, 16), new MovableComponentsMove(this), 50, this);
            RegularTank regularTank1 = new RegularTank(random.nextBoolean(), 0.1, new MovableComponentsMove(this), random.nextDouble(70, 400), this);
            RegularTank regularTank2 = new RegularTank(true, random.nextDouble(20, 30), new MovableComponentsMove(this), 1030, this);
            RegularTank regularTank3 = new RegularTank(false, random.nextDouble(15, 25), new MovableComponentsMove(this), 30, this);

            ((MovableComponentsMove) truck1.getRunAnimation()).setMovableComponents(truck1);
            ((MovableComponentsMove) truck2.getRunAnimation()).setMovableComponents(truck2);
            ((MovableComponentsMove) regularTank1.getRunAnimation()).setMovableComponents(regularTank1);
            ((MovableComponentsMove) regularTank2.getRunAnimation()).setMovableComponents(regularTank2);
            ((MovableComponentsMove) regularTank3.getRunAnimation()).setMovableComponents(regularTank3);

            this.components.add(truck1);
            this.components.add(truck2);
            this.components.add(regularTank1);
            this.components.add(regularTank2);
            this.components.add(regularTank3);

        } else if (waveNumber.get() == 2) {
            updateWaveNumber();
            Label accuracyLabel = new Label();
            pane.getChildren().add(accuracyLabel);
            accuracyLabel.setLayoutX(540);
            accuracyLabel.setLayoutY(200);
            accuracyLabel.setVisible(true);
            DecimalFormat df = new DecimalFormat("#.00");
            String formattedValue = df.format(calculateAccuracy());
            String string = "Accuracy: " + formattedValue + "%";
            accuracyLabel.setText(string);
            accuracyShow.setOnFinished(actionEvent -> accuracyLabel.setVisible(false));
            accuracyShow.play();

            generatePropertiesBox();
            this.getPane().getChildren().remove(this.getHill().getPath());
            Hill hill = new Hill();
            this.getPane().getChildren().add(hill.getPath());
            this.setHill(hill);

            this.components.add(new Tree(this, random.nextInt(1, 3), random.nextDouble(10, 90)));
            this.components.add(new Tree(this, random.nextInt(1, 3), random.nextDouble(820, 890)));
            this.components.add(new Bunker(this, random.nextDouble(430, 444)));
            this.components.add(new Bunker(this, random.nextDouble(910, 1004)));
            this.components.add(new Building(this, random.nextDouble(110, 304)));
            this.components.add(new Building(this, random.nextDouble(570, 704)));

            Truck truck1 = new Truck(random.nextBoolean(), 0.1, new MovableComponentsMove(this), random.nextDouble(500, 1000), this);
            Truck truck2 = new Truck(false, random.nextDouble(7, 16), new MovableComponentsMove(this), 50, this);
            RegularTank regularTank1 = new RegularTank(random.nextBoolean(), 0.1, new MovableComponentsMove(this), random.nextDouble(70, 400), this);
            RegularTank regularTank2 = new RegularTank(true, random.nextDouble(20, 30), new MovableComponentsMove(this), 1030, this);
            ShooterTank shooterTank1 = new ShooterTank(random.nextBoolean(), 0.1, new MovableComponentsMove(this), random.nextDouble(300, 1000), this);
            ShooterTank shooterTank2 = new ShooterTank(false, random.nextDouble(14, 25), new MovableComponentsMove(this), 30, this);

            ((MovableComponentsMove) truck1.getRunAnimation()).setMovableComponents(truck1);
            ((MovableComponentsMove) truck2.getRunAnimation()).setMovableComponents(truck2);
            ((MovableComponentsMove) regularTank1.getRunAnimation()).setMovableComponents(regularTank1);
            ((MovableComponentsMove) regularTank2.getRunAnimation()).setMovableComponents(regularTank2);
            ((MovableComponentsMove) shooterTank1.getRunAnimation()).setMovableComponents(shooterTank1);
            ((MovableComponentsMove) shooterTank2.getRunAnimation()).setMovableComponents(shooterTank2);

            this.components.add(truck1);
            this.components.add(truck2);
            this.components.add(regularTank1);
            this.components.add(regularTank2);
            this.components.add(shooterTank2);
            this.components.add(shooterTank1);

        } else if (waveNumber.get() == 3) {
            updateWaveNumber();
            accuracyShow.stop();
            Label accuracyLabel = new Label();
            pane.getChildren().add(accuracyLabel);
            accuracyLabel.setLayoutX(540);
            accuracyLabel.setLayoutY(200);
            accuracyLabel.setVisible(true);
            DecimalFormat df = new DecimalFormat("#.00");
            String formattedValue = df.format(calculateAccuracy());
            String string = "Accuracy: " + formattedValue + "%";
            accuracyLabel.setText(string);
            accuracyShow.setOnFinished(actionEvent -> accuracyLabel.setVisible(false));
            accuracyShow.play();

            generatePropertiesBox();

            this.getPane().getChildren().remove(this.getHill().getPath());
            Hill hill = new Hill();
            this.getPane().getChildren().add(hill.getPath());
            this.setHill(hill);

            this.components.add(new Tree(this, random.nextInt(1, 3), random.nextDouble(10, 70)));
            this.components.add(new Tree(this, random.nextInt(1, 3), random.nextDouble(90, 150)));
            this.components.add(new Tree(this, random.nextInt(1, 3), random.nextDouble(430, 490)));
            this.components.add(new Tree(this, random.nextInt(1, 3), random.nextDouble(750, 780)));
            this.components.add(new Bunker(this, random.nextDouble(600, 624)));
            this.components.add(new Building(this, random.nextDouble(800, 1004)));
            this.components.add(new Building(this, random.nextDouble(170, 304)));

            Truck truck1 = new Truck(random.nextBoolean(), 0.1, new MovableComponentsMove(this), random.nextDouble(500, 1000), this);
            Truck truck2 = new Truck(false, random.nextDouble(7, 16), new MovableComponentsMove(this), 50, this);
            RegularTank regularTank = new RegularTank(true, random.nextDouble(20, 30), new MovableComponentsMove(this), 1030, this);
            ShooterTank shooterTank1 = new ShooterTank(random.nextBoolean(), 0.1, new MovableComponentsMove(this), random.nextDouble(300, 1000), this);
            ShooterTank shooterTank2 = new ShooterTank(false, random.nextDouble(14, 25), new MovableComponentsMove(this), 30, this);
            ShooterTank shooterTank3 = new ShooterTank(random.nextBoolean(), 0.1, new MovableComponentsMove(this), random.nextDouble(300, 1000), this);
            ShooterTank shooterTank4 = new ShooterTank(false, random.nextDouble(25, 30), new MovableComponentsMove(this), 30, this);

            ((MovableComponentsMove) truck1.getRunAnimation()).setMovableComponents(truck1);
            ((MovableComponentsMove) truck2.getRunAnimation()).setMovableComponents(truck2);
            ((MovableComponentsMove) regularTank.getRunAnimation()).setMovableComponents(regularTank);
            ((MovableComponentsMove) shooterTank1.getRunAnimation()).setMovableComponents(shooterTank1);
            ((MovableComponentsMove) shooterTank2.getRunAnimation()).setMovableComponents(shooterTank2);
            ((MovableComponentsMove) shooterTank3.getRunAnimation()).setMovableComponents(shooterTank3);
            ((MovableComponentsMove) shooterTank4.getRunAnimation()).setMovableComponents(shooterTank4);


            this.components.add(truck1);
            this.components.add(truck2);
            this.components.add(regularTank);
            this.components.add(shooterTank1);
            this.components.add(shooterTank2);
            this.components.add(shooterTank3);
            this.components.add(shooterTank4);

            MigMove migMove1 = new MigMove(this);
            Mig mig1 = new Mig(true, 15, migMove1, random.nextDouble(80, 150), this, 15);
            migMove1.setMig(mig1);

            MigMove migMove2 = new MigMove(this);
            Mig mig2 = new Mig(false, 34, migMove2, random.nextDouble(100, 200), this, 15);
            migMove2.setMig(mig2);

        } else if (waveNumber.get() == 4) {
            endGame();
        }
    }

    public void increaseWaveNumber() {
        this.waveNumber.set(waveNumber.get() + 1);
    }

    public void removeTimeline(Timeline timeline) {
        this.timelines.remove(timeline);
    }

    public void removeComponent(Component component) {
        this.components.remove(component);
    }

    public Hill getHill() {
        return hill;
    }

    public ArrayList<Component> getComponents() {
        return components;
    }

    public int getNumberOfRadioActiveBombs() {
        return numberOfRadioActiveBombs.get();
    }

    public int getNumberOfClusters() {
        return numberOfClusters.get();
    }

    public void decreaseNumberOfClusters() {
        numberOfClusters.set(numberOfClusters.get() - 1);
    }

    public void increaseNumberOfClusters() {
        numberOfClusters.set(numberOfClusters.get() + 1);
    }

    public void increaseNumberOfRadioActiveBombs() {
        numberOfRadioActiveBombs.set(numberOfRadioActiveBombs.get() + 1);
    }

    public void decreaseNumberOfRadioActiveBombs() {
        numberOfRadioActiveBombs.set(numberOfRadioActiveBombs.get() - 1);
    }

    public boolean isBombInGame() {
        return isBombInGame;
    }

    public void setBombInGame(boolean bombInGame) {
        isBombInGame = bombInGame;
    }

    private void setSize(Pane pane) {
        pane.setMinWidth(Size.GAME_WIDTH.getSize());
        pane.setMaxWidth(Size.GAME_WIDTH.getSize());
        pane.setMaxHeight(Size.GAME_HEIGHT.getSize());
        pane.setMinHeight(Size.GAME_HEIGHT.getSize());
    }

    public Plane getPlane() {
        return plane;
    }

    public Pane getPane() {
        return pane;
    }

    private BackgroundImage createBackground() {
        Image image = new Image(SignInMenu.class.getResource("/Images/sky.png").toExternalForm(), Size.GAME_WIDTH.getSize(), Size.GAME_HEIGHT.getSize(), false, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }

    public void generateNextWave() {
        isBombInGame = false;
        List<Node> nodesToRemove = new ArrayList<>();
        for (Node child : pane.getChildren()) {
            if (!(child instanceof Plane) && !(child instanceof Bonus)) {
                nodesToRemove.add(child);
            }
        }
        pane.getChildren().removeAll(nodesToRemove);
        this.increaseWaveNumber();
        for (AnimationTimer animationTimer : this.getAnimationTimers()) {
            if (!(animationTimer instanceof MigMove)) {
                animationTimer.stop();
            }
        }
        this.getAnimationTimers().clear();
        for (Timeline timeline : this.getTimelines()) {
            timeline.pause();
        }

        for (FireAnimation fireAnimation : this.getFireAnimations()) {
            fireAnimation.getTimeline().play();
        }

        for (BlastAnimation blastAnimation : this.getBlastAnimations()) {
            blastAnimation.getTimeline().play();
        }
        this.getTimelines().clear();

        this.getTransitions().removeIf(transition -> !(transition instanceof PlaneMove) && !(transition instanceof PathTransition));

        for (Component component : this.getComponents()) {
            this.getPane().getChildren().remove(component);
            if (component instanceof ShooterTank) {
                this.getPane().getChildren().remove(((ShooterTank) component).getCircle());
            }
        }
        this.getComponents().clear();
        this.generateRandomComponents();
    }

    public void endGame() {
        this.getPane().getChildren().remove(this.getHill().getPath());
        pane.getChildren().clear();
        updateWaveNumber();
        Label label1 = new Label();
        label1.getStyleClass().add("label2");

        Label label2 = new Label();
        label2.getStyleClass().add("label2");

        Label label3 = new Label();
        label3.getStyleClass().add("label2");

        Label label4 = new Label();
        label4.getStyleClass().add("label2");

        Button button = new Button();

        label1.setLayoutX(450);
        label1.setLayoutY(70);

        label2.setLayoutX(300);
        label2.setLayoutY(170);

        label3.setLayoutX(580);
        label3.setLayoutY(170);

        label4.setLayoutX(400);
        label4.setLayoutY(270);

        button.setLayoutY(470);
        button.getStyleClass().add("end-button");

        if (waveNumber.get() == 4) {
            label1.setText("You Won!");
        } else {
            label1.setText("You Lose!");
        }

        if (waveNumber.get() == 4) {
            label2.setText("Wave : " + 3);
        } else {
            label2.setText("Wave : " + waveNumber.get());
        }

        label3.setText("Kills : " + kills.get());

        DecimalFormat df = new DecimalFormat("#.00");
        String formattedValue = df.format(calculateAccuracy());
        label4.setText("Accuracy : " + formattedValue + "%!");

        if (App.getLoggedInUser().isGuest()) {
            button.setText("Exit");
            button.setLayoutX(500);
            button.setOnMouseClicked(mouseEvent -> {
                try {
                    new SignInMenu().start(App.getStage());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                App.removeUser(App.getLoggedInUser());
                App.setLoggedInUser(null);
            });
        } else {
            button.setText("Back to Main Menu");
            button.setLayoutX(330);
            button.setOnMouseClicked(mouseEvent -> {
                try {
                    new MainMenu().start(App.getStage());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                App.getLoggedInUser().setCurrentGame(null);
            });
        }
        pane.getChildren().addAll(label1, label2, label3, label4, button);
    }
    public void updateKillsProductDifficulty() {
        if (setting.getDifficulty().equals("Easy")) {
            App.getLoggedInUser().increaseKillsProductDifficulty(1);
        } else if (setting.getDifficulty().equals("Medium")) {
            App.getLoggedInUser().increaseKillsProductDifficulty(2);
        } else if (setting.getDifficulty().equals("Hard")) {
            App.getLoggedInUser().increaseKillsProductDifficulty(3);
        }
    }

    private void updateWaveNumber() {
        if (waveNumber.get() == 4) {
            App.getLoggedInUser().setLastWaveNumber(3);
        } else {
            App.getLoggedInUser().setLastWaveNumber(waveNumber.get());
        }
    }

    public int getIceAbility() {
        return iceAbility.get();
    }

    public void resetIceAbility() {
        iceAbility.set(0);
    }

    public int getKills() {
        return kills.get();
    }

    public int getWaveNumber() {
        return waveNumber.get();
    }
}