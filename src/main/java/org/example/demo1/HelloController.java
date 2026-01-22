package org.example.demo1;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;



// Import per gestire il loop di gioco (viene chiamato ~60 volte al secondo)
import javafx.animation.AnimationTimer;

// Import JavaFX
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class HelloController {

    // Canvas collegato dall'FXML (è la "tela" dove disegniamo)
    @FXML
    private Canvas root;

    // Timer che esegue il main loop continuamente
    AnimationTimer timer;

    // Posizione del pallino
    double x = 400; // posizione orizzontale
    double y = 300;
    double x2 = 500; // posizione orizzontale
    double y2 = 400;
    // posizione verticale

    // Velocità orizzontale del pallino
    // Se vale 0 il pallino è fermo
    double xSpeed = 0;
    double ySpeed = 0;
    double xSpeed2 = 0;
    double ySpeed2 = 0;


    // Metodo chiamato automaticamente da JavaFX all'avvio
    @FXML
    public void initialize() {
        initializeKeys();   // inizializza la gestione dei tasti
        initializeTimer();  // avvia il loop di gioco
    }

    // Gestione input da tastiera (A e D)
    void initializeKeys() {

        // Permette al canvas di ricevere input da tastiera
        root.setFocusTraversable(true);
        root.requestFocus();

        // Quando un tasto viene PREMUTO
        root.setOnKeyPressed(event -> {

            // Se premo A → vado a sinistra
            if (event.getCode() == KeyCode.A) {
                xSpeed = -3;
            }

            // Se premo D → vado a destra
            else if (event.getCode() == KeyCode.D) {
                xSpeed = 3;
            }
            else if (event.getCode() == KeyCode.W) {
                ySpeed = 3;
            }
            else if (event.getCode() == KeyCode.S) {
                ySpeed = -3;
            }

             else if (event.getCode() == KeyCode.J) {
                xSpeed2 = -3;
            }

            // Se premo D → vado a destra
            else if (event.getCode() == KeyCode.L) {
                xSpeed2 = 3;
            }
            else if (event.getCode() == KeyCode.I) {
                ySpeed2 = 3;
            }
            else if (event.getCode() == KeyCode.K) {
                ySpeed2 = -3;
            }


        });



//qui
        // Quando un tasto viene RILASCIATO
        root.setOnKeyReleased(event -> {

            // Se rilascio A o D → fermo il movimento
            if (event.getCode() == KeyCode.A || event.getCode() == KeyCode.D
                || event.getCode() == KeyCode.W || event.getCode() == KeyCode.S){
                xSpeed = 0;
                ySpeed = 0;
            }


            // Se rilascio A o D → fermo il movimento
            else if (event.getCode() == KeyCode.J || event.getCode() == KeyCode.L
                    || event.getCode() == KeyCode.I || event.getCode() == KeyCode.K){
                xSpeed2 = 0;
                ySpeed2 = 0;
            }
        });
    }

    // Inizializza e avvia il loop principale
    void initializeTimer() {

        // AnimationTimer esegue handle() continuamente
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                mainLoop(); // chiamata al ciclo principale
            }
        };

        timer.start(); // avvio del timer
    }

    boolean greenAlive = true;

    // Ciclo principale (game loop)
    void mainLoop() {


        // Otteniamo il contesto grafico del canvas
        GraphicsContext gc = root.getGraphicsContext2D();

        // === PULIZIA DELLO SCHERMO ===
        // Disegniamo un rettangolo bianco su tutto il canvas
        gc.setFill(Color.GREY);
        gc.fillRect(0, 0, root.getWidth(), root.getHeight());

        gc.setFill(Color.RED);
        gc.fillOval(x, y, 20, 20);

        if (greenAlive) {
            gc.setFill(Color.GREEN);
            gc.fillOval(x2, y2, 20, 20);



            // === LOGICA ===
            // Aggiorniamo la posizione del pallino
            x += xSpeed;
            y -= ySpeed;

            x2 += xSpeed2;
            y2 -= ySpeed2;

            if (greenAlive && checkCollision()) {
                greenAlive = false;
            }
        }
    }


    boolean checkCollision() {
        double centerX1 = x + 10;
        double centerY1 = y + 10;

        double centerX2 = x2 + 10;
        double centerY2 = y2 + 10;

        double dx = centerX1 - centerX2;
        double dy = centerY1 - centerY2;

        double distance = Math.sqrt(dx * dx + dy * dy);

        return distance < 20;
    }


    }

