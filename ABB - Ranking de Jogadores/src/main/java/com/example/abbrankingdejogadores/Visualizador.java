package com.example.abbrankingdejogadores;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ScrollPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Visualizador extends Application {

    public void drawTree(Canvas canvas) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);

        double rootX = canvas.getWidth() / 2;
        double rootY = 50;
        double initialOffset = canvas.getWidth() / 4;

        drawNode(gc, Main.bst.raiz, rootX, rootY, initialOffset);
    }

    private void drawNode(GraphicsContext gc, Organizador node, double x, double y, double xOffset) {
        if (node == null) return;

        if (node.esquerda != null) {
            gc.strokeLine(x, y, x - xOffset, y + 80);
            drawNode(gc, node.esquerda, x - xOffset, y + 80, xOffset / 2);
        }

        if (node.direita != null) {
            gc.strokeLine(x, y, x + xOffset, y + 80);
            drawNode(gc, node.direita, x + xOffset, y + 80, xOffset / 2);
        }

        gc.setFill(Color.WHITE);
        gc.fillOval(x - 20, y - 20, 40, 40);
        gc.strokeOval(x - 20, y - 20, 40, 40);

        gc.setFill(Color.BLACK);
        String texto = node.player.getNickname();
        gc.fillText(texto, x - (texto.length() * 3), y + 5);
    }

    @Override
    public void start(Stage primaryStage) {
        int height = Main.bst.getHeight();

        int canvasHeight = Math.max(500, height * 100);
        int canvasWidth = Math.max(800, (int) Math.pow(2, height) * 30);

        Canvas canvas = new Canvas(canvasWidth, canvasHeight);
        drawTree(canvas);

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(canvas);

        Scene scene = new Scene(scrollPane, 1000, 700);
        primaryStage.setTitle("Ranking de Jogadores - ABB");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}