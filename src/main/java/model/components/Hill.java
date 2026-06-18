package model.components;

import javafx.scene.paint.Color;
import javafx.scene.shape.ClosePath;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Random;

public class Hill {

    private final int WIDTH = 1138;
    private final int HEIGHT = 640;
    private final double MAX_HEIGHT = 200;
    private final double MIN_HEIGHT = 30;
    private Path path;
    private double[] function;
    public Hill() {
        this.function = new double[5700];
        this.path = generateRandomHill();
    }
    public Path getPath() {
        return path;
    }

    private Path generateRandomHill() {
        Path path = new Path();
        double[] coefficients = generateRandomCoefficients(8);
        double minY = Double.MAX_VALUE;
        double maxY = Double.MIN_VALUE;

        for (int x = 0; x <= WIDTH; x++) {
            double y = evaluatePolynomial(coefficients, (double) x / WIDTH);
            minY = Math.min(minY, y);
            maxY = Math.max(maxY, y);
        }

        double yRange = maxY - minY;
        double scale = (MAX_HEIGHT - MIN_HEIGHT) / yRange;
        double yOffset = MIN_HEIGHT - minY * scale + (HEIGHT - MAX_HEIGHT - MIN_HEIGHT);

        path.getElements().add(new MoveTo(0, HEIGHT));

        for (int x = 0; x <= WIDTH; x++) {
            double normalizedX = (double) x / WIDTH;
            double y = evaluatePolynomial(coefficients, normalizedX) * scale + yOffset;
            function[x] = y;
            path.getElements().add(new LineTo(x, y));
        }
        path.getElements().add(new LineTo(WIDTH, HEIGHT));
        path.getElements().add(new ClosePath());

        path.setStroke(Color.rgb(26,190,42));
        path.setStrokeWidth(2);
        path.setFill(Color.rgb(26,190,42));
        return path;
    }
    private double[] generateRandomCoefficients(int count) {
        Random rand = new Random();
        double[] coeffs = new double[count];
        for (int i = 0; i < count; i++) {
            coeffs[i] = rand.nextDouble(-10 , 10);
        }
        return coeffs;
    }

    private double evaluatePolynomial(double[] coeffs, double x) {
        double result = 0;
        for (int i = coeffs.length - 1; i >= 0; i--) {
            result = result * x + coeffs[i];
        }
        return result;
    }

    public double getYByX(double x) {
        int floor = (int) Math.abs(x);
        if (floor >= 0 && floor <= 1138) {
            return function[floor];
        } else if (floor < 0) {
            return function[0];
        } else if (floor > 1138) {
            return function[1138];
        } else {
            return 600;
        }
    }
}
