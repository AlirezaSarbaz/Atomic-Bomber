package view.animations;

import javafx.animation.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import model.Bomblet;
import model.Cluster;
import model.Game;

public class ShootingCluster extends AnimationTimer {
    private Game game;
    private Cluster cluster;
    private long startTime;
    private double vSpeed;
    private double hSpeed;
    private double theta;
    private double gravity;
    private double angleSign;
    private long pauseTime = 0;
    private long totalPauseDuration = 0;

    public ShootingCluster(Game game, Cluster cluster) {
        this.game = game;
        this.cluster = cluster;
        this.startTime = -1;
        this.hSpeed = game.getPlane().isFlipped() ? -200 : 200;
        this.vSpeed = 400;
        this.theta = 30;
        this.gravity = 2;
        this.angleSign = game.getPlane().isFlipped() ? 1 : -1;
        if (game.getPlane().isFlipped()) {
            cluster.setScaleX(-1);
        }
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.5), event -> splitCluster()));
        timeline.setCycleCount(1);
        timeline.play();
        game.addTimeline(timeline);
    }

    private void splitCluster() {
        game.removeAnimation(this);
        ImageView imageView = new ImageView(new Image(ShootingCluster.class.getResource("/Images/cluster/smoke.png").toExternalForm()));
        double imageViewX = cluster.getTranslateX() + cluster.getX();
        double imageViewY = cluster.getTranslateY() + cluster.getY();
        imageView.setX(imageViewX);
        imageView.setY(imageViewY);
        game.getPane().getChildren().remove(cluster);
        game.getPane().getChildren().add(imageView);
        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(event -> {
            (imageView).setVisible(false);
            game.removeTransition(pause);
        });
        pause.play();
        game.addNewTransition(pause);

        BombletAnimation bombletAnimation1 = new BombletAnimation(game, new Bomblet(game, cluster, imageViewX, imageViewY), 85);
        BombletAnimation bombletAnimation2 = new BombletAnimation(game, new Bomblet(game, cluster, imageViewX, imageViewY), 90);
        BombletAnimation bombletAnimation3 = new BombletAnimation(game, new Bomblet(game, cluster, imageViewX, imageViewY), -275);

        game.addNewAnimation(bombletAnimation1);
        game.addNewAnimation(bombletAnimation2);
        game.addNewAnimation(bombletAnimation3);

        bombletAnimation1.start();
        bombletAnimation2.start();
        bombletAnimation3.start();

        ImageView clusterUpperFragment = new ImageView(ShootingCluster.class.getResource("/Images/cluster/clusterUpperFragment.png").toExternalForm());
        ImageView clusterLowerFragment = new ImageView(ShootingCluster.class.getResource("/Images/cluster/clusterLowerFragment.png").toExternalForm());
        clusterUpperFragment.setFitWidth(22);
        clusterUpperFragment.setFitHeight(10);
        clusterLowerFragment.setFitWidth(22);
        clusterLowerFragment.setFitHeight(10);
        clusterUpperFragment.setY(imageViewY);
        clusterUpperFragment.setX(imageViewX);
        clusterLowerFragment.setY(imageViewY);
        clusterLowerFragment.setX(imageViewX);
        game.getPane().getChildren().addAll(clusterLowerFragment, clusterUpperFragment);

        ClusterFragmentAnimation clusterFragmentAnimation1 = new ClusterFragmentAnimation(game, clusterUpperFragment, 40);
        ClusterFragmentAnimation clusterFragmentAnimation2 = new ClusterFragmentAnimation(game, clusterLowerFragment, 60);

        game.addNewAnimation(clusterFragmentAnimation1);
        game.addNewAnimation(clusterFragmentAnimation2);

        clusterFragmentAnimation1.start();
        clusterFragmentAnimation2.start();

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

        cluster.setTranslateX(x);
        cluster.setTranslateY(y);
        double angle = Math.toDegrees(Math.atan((Math.sin(radians) - gravity * t) / Math.cos(radians)));
        cluster.setRotate(angle * angleSign);
    }
}
