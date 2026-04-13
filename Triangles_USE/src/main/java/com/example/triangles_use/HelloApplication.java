package com.example.triangles_use;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.util.Objects;
import java.util.Random;

public class HelloApplication extends Application {

    private static int[][] Grid;
    boolean lines = true;

    @Override
    public void start(Stage stage) {
        int X_max = 400, Y_max = 400; // 1280 720q

        stage.setTitle("Triangles");
        stage.setWidth(X_max);
        stage.setHeight(Y_max);
        stage.setResizable(false);
        stage.initStyle(StageStyle.UNDECORATED);

        Group group = new Group();

        Canvas canvas = new Canvas(X_max, Y_max);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        group.getChildren().add(canvas);
        stage.setScene(new Scene(group));


        stage.addEventHandler(KeyEvent.KEY_PRESSED, e -> {
            if (Objects.equals(e.getCode().toString(), "ENTER")) {
                CreateGrid();
                Render(gc, X_max, Y_max, lines);
            }
            if (Objects.equals(e.getCode().toString(), "SPACE")) {
                lines = !lines;
                Render(gc, X_max, Y_max, lines);
            }
            if (Objects.equals(e.getCode().toString(), "ESCAPE")) {
                stage.close();
            }
        });
        Render(gc, X_max, Y_max, lines);
        stage.show();
    }

    public static void main(String[] args) {
        CreateGrid();
        launch();
    }

    private static void CreateGrid() {
        Random r = new Random();
        Grid = new int[10][10];
        for (int i = 0; i < Grid.length; i++) {
            for (int j = 0; j < Grid[i].length; j++) {
                Grid[i][j] = r.nextInt(4) + 1;
            }
        }

        /*for (int[] ints : Grid) {
            for (int anInt : ints) {
                System.out.printf("%d ", anInt);
            }
            System.out.println();
        }*/
    }

    private static void Render(GraphicsContext gc, int X_max, int Y_max, boolean lines) {
        gc.setFill(new Color(1, 1, 1, 1));
        gc.fillRect(0,0, X_max, Y_max);
        gc.setStroke(new Color(0, 0, 0, 1));
        double[] X;
        double[] Y;
        for (int x = 20; x < X_max; x += 40) {
            for (int y = 20; y < Y_max; y += 40) {
                switch (Grid[((x - 20) / 40) % 10][((y - 20) / 40) % 10]) {
                    case 1:
                        X = new double[]{x - 10, x, x + 10};
                        Y = new double[]{y + Math.sqrt(3) * 10 / 3, y - Math.sqrt(3) * 20 / 3, y + Math.sqrt(3) * 10 / 3};
                        gc.strokePolygon(X, Y, 3);
                        if (y != 20 && lines) gc.strokeLine(x, y, x, y - 40);
                        break;
                    case 2:
                        X = new double[]{x - Math.sqrt(3) * 10 / 3, x + Math.sqrt(3) * 20 / 3, x - Math.sqrt(3) * 10 / 3};
                        Y = new double[]{y - 10, y, y + 10};
                        gc.strokePolygon(X, Y, 3);
                        if (x != X_max - 20 && lines) gc.strokeLine(x, y, x + 40, y);
                        break;
                    case 3:
                        X = new double[]{x - 10, x, x + 10};
                        Y = new double[]{y - Math.sqrt(3) * 10 / 3, y + Math.sqrt(3) * 20 / 3, y - Math.sqrt(3) * 10 / 3};
                        gc.strokePolygon(X, Y, 3);
                        if (y != Y_max - 20 && lines) gc.strokeLine(x, y, x, y + 40);
                        break;
                    case 4:
                        X = new double[]{x + Math.sqrt(3) * 10 / 3, x - Math.sqrt(3) * 20 / 3, x + Math.sqrt(3) * 10 / 3};
                        Y = new double[]{y - 10, y, y + 10};
                        gc.strokePolygon(X, Y, 3);
                        if (x != 20 && lines) gc.strokeLine(x, y, x - 40, y);

                        break;
                }
            }
        }

    }
}