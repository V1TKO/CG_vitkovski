package com.example.vitchess;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {

    // Розміри полотна
    private static final int WIDTH = 600;
    private static final int HEIGHT = 600;

    // Компоненти інтерфейсу
    private TextField realField;
    private TextField imagField;
    private TextField iterField;
    private WritableImage image;
    private PixelWriter writer;

    @Override
    public void start(Stage stage) {
        image = new WritableImage(WIDTH, HEIGHT);
        writer = image.getPixelWriter();
        ImageView imageView = new ImageView(image);
        VBox controls = new VBox(10);
        controls.setPadding(new Insets(15));
        controls.setStyle("-fx-background-color: #f0f0f0;");
        controls.setPrefWidth(200);

        Label lblReal = new Label("Дійсна частина (Re):");
        realField = new TextField("-0.123");

        Label lblImag = new Label("Уявна частина (Im):");
        imagField = new TextField("0.745");

        Label lblIter = new Label("Кількість ітерацій:");
        iterField = new TextField("300");


        Button drawButton = new Button("Намалювати");
        drawButton.setMaxWidth(Double.MAX_VALUE);

        drawButton.setOnAction(e -> renderFractal());

        controls.getChildren().addAll(
                lblReal, realField,
                lblImag, imagField,
                lblIter, iterField,
                drawButton
        );

        BorderPane root = new BorderPane();
        root.setCenter(imageView);
        root.setRight(controls);

        renderFractal();

        Scene scene = new Scene(root, WIDTH + 200, HEIGHT);
        stage.setTitle("Fractal Generator");
        stage.setScene(scene);
        stage.show();
    }

    private void renderFractal() {
        try {
            double cReal = Double.parseDouble(realField.getText());
            double cImag = Double.parseDouble(imagField.getText());
            int iter = Integer.parseInt(iterField.getText());

            drawPixels(cReal, cImag, iter);

        } catch (NumberFormatException e) {
            System.out.println("помилка!");
        }
    }

    private void drawPixels(double cReal, double cImag, int iteractions) {
        double boundary = 4.0;
        int zoom = 1;
        int maxIter = iteractions;

        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {

                double zx = 1.5 * (x - WIDTH / 2.0) / (0.5 * zoom * WIDTH);
                double zy = 1.5 * (y - HEIGHT / 2.0) / (0.5 * zoom * HEIGHT);

                int iter = 0;

                while (zx * zx + zy * zy < boundary && iter < maxIter) {
                    double tmp = zx * zx - zy * zy + cReal;
                    zy = 2.0 * zx * zy + cImag;
                    zx = tmp;
                    iter++;
                }

                Color color;
                if (iter < maxIter) {
                    double hue = (float) iter / maxIter * 360.0;
                    color = Color.hsb(hue, 0.8, 1.0);
                } else {
                    color = Color.BLACK;
                }

                writer.setColor(x, y, color);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}