package view.animations;

import javafx.animation.AnimationTimer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import model.Game;
import model.RadioActiveBomb;
import model.Size;

public class ClusterFragmentAnimation extends AnimationTimer {
    private Game game;
    private ImageView clusterFragment;
    private long startTime;
    private double vSpeed;
    private double hSpeed;
    private double theta;
    private double gravity;
    private double angleSign;
    private long pauseTime = 0;
    private long totalPauseDuration = 0;

    public ClusterFragmentAnimation(Game game, ImageView clusterFragment, double theta) {
        this.game = game;
        this.clusterFragment = clusterFragment;
        this.startTime = -1;
        this.hSpeed = game.getPlane().isFlipped() ? -100 : 100;
        this.vSpeed = 300;
        this.theta = theta;
        this.gravity = 1;
        this.angleSign = game.getPlane().isFlipped() ? 1 : -1;
        if (game.getPlane().isFlipped()) {
            clusterFragment.setScaleX(-1);
        }
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1.3), event -> game.getPane().getChildren().remove(clusterFragment)));
        timeline.setCycleCount(1);
        timeline.play();
        game.addTimeline(timeline);
        timeline.setOnFinished(actionEvent -> game.removeTimeline(timeline));
    }
    public void pause() {
        pauseTime = System.nanoTime();
        this.stop();
    }

    public void resume() {
        totalPauseDuration += System.nanoTime() - pauseTime;
        long resumeTime = System.nanoTime();
        totalPauseDuration += resumeTime - pauseTime;
        startTime += resumeTime - pauseTime;
        pauseTime = 0;
        this.start();
    }
    @Override
    public void handle(long l) {

        if (startTime == -1) startTime = l;
        double t = (l - startTime) / 1e9;

        double radians = Math.toRadians(theta);
        double x = hSpeed * Math.cos(radians) * t;
        double y = vSpeed * Math.sin(radians) * t - 0.5 * gravity * t * t;

        clusterFragment.setTranslateX(x);
        clusterFragment.setTranslateY(y);
        double angle = Math.toDegrees(Math.atan((Math.sin(radians) - gravity * t) / Math.cos(radians)));
        clusterFragment.setRotate(angle * angleSign);
        if (clusterFragment.getX() + clusterFragment.getTranslateX() >= Size.GAME_WIDTH.getSize() || clusterFragment.getX() + clusterFragment.getTranslateX() <= -15 || clusterFragment.getY() + clusterFragment.getTranslateY() >= Size.GAME_HEIGHT.getSize() + 15) {
            this.stop();
        }
    }
}
