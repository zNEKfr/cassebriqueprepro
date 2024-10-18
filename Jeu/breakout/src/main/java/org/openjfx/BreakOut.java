// Source code is decompiled from a .class file using FernFlower decompiler.
package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {
   private static final int width = 1024;
   private static final int height = 768;
   private int racketWidth = 50;
   private int racketHeight = 10;
   private double racketXPos = 512.0;
   private double racketYPos = 728.0;
   private double ballXPos = 512.0;
   private double ballYPos = 384.0;
   private double ballXPos2 = 512.0; //Position pour une deuxieme balle
   private double ballYPos2 = 584.0;
   private int ballYSpeed = 1;
   private int ballXSpeed = 1;
   private int ballYSpeed2 = 1;
   private int ballXSpeed2 = 1;
   private int ballSize = 10;
   private boolean gameStarted = false;
   private final int brickRows = 5;
   private final int brickCols = 12;
   private final double brickWidth = 80.0;
   private final double brickHeight = 20.0;
   private boolean[][] bricks = new boolean[5][12];
   private int score = 0;
   private int heightlaser= 50;
   private int widthlaser=20;

   public BreakOut() {
   }

   public void start(Stage stage) throws Exception {
      Canvas canvas = new Canvas(1024.0, 768.0);
      GraphicsContext gc = canvas.getGraphicsContext2D();
      Timeline tl = new Timeline(new KeyFrame[]{new KeyFrame(Duration.millis(10.0), (e) -> {
         this.run(gc);
      }, new KeyValue[0])});
      tl.setCycleCount(-1);
      canvas.setOnMouseMoved((e) -> {
         this.racketXPos = e.getX();
      });
      canvas.setOnMouseClicked((e) -> {
         this.gameStarted = true;
      });
      stage.setWidth(1024.0);
      stage.setHeight(768.0);
      stage.setTitle("Breakout");
      stage.setScene(new Scene(new StackPane(new Node[]{canvas})));

      for(int i = 0; i < 5; ++i) {
         for(int j = 0; j < 12; ++j) {
            this.bricks[i][j] = true;
         }
      }

      stage.show();
      tl.play();
   }

   private void run(GraphicsContext gc) {
      gc.setFill(Color.BLACK);
      gc.fillRect(0.0, 0.0, 1024.0, 768.0);
      gc.setFill(Color.WHITE);
      gc.setFont(Font.font(25.0));
      gc.setFill(Color.WHITE);
      if (this.gameStarted) {
         gc.fillText("Score: " + this.score, 512.0, 384.0);
         this.ballXPos += (double)this.ballXSpeed;
         this.ballYPos += (double)this.ballYSpeed;
         this.ballXPos2+=(double)this.ballXSpeed2;
         this.ballYPos2+=(double)this.ballYSpeed2;
         gc.fillOval(this.ballXPos, this.ballYPos, (double)this.ballSize, (double)this.ballSize);
         gc.fillOval(this.ballXPos2, this.ballYPos2, (double)this.ballSize, (double)this.ballSize);
         int i;
         int j;
         double brickX;
         double brickY;
         for(i = 0; i < 5; ++i) {
            for(j = 0; j < 12; ++j) {
               if (this.bricks[i][j]) {
                  brickX = (double)j * 85.0;
                  brickY = (double)i * 25.0;
                  gc.setFill(Color.BLUE);
                  gc.fillRect(brickX, brickY, 80.0, 20.0);
               }
            }
         }

         for(i = 0; i < 5; ++i) {
            for(j = 0; j < 12; ++j) {
               if (this.bricks[i][j]) {
                  brickX = (double)j * 85.0;
                  brickY = (double)i * 25.0;
                  if (this.ballXPos + (double)this.ballSize >= brickX && this.ballXPos <= brickX + 80.0 && this.ballYPos + (double)this.ballSize >= brickY && this.ballYPos <= brickY + 20.0) {
                     this.ballYSpeed = -this.ballYSpeed;
                     this.bricks[i][j] = false;
                     this.score += 10;
                  }
                  if (this.ballXPos2 + (double)this.ballSize >= brickX && this.ballXPos2 <= brickX + 80.0 && this.ballYPos2 + (double)this.ballSize >= brickY && this.ballYPos2 <= brickY + 20.0) {
                     this.ballYSpeed2 = -this.ballYSpeed2;
                     this.bricks[i][j] = false;
                     this.score += 1;
                  }
               }
            }
         }


         if (this.ballXPos <= 0.0 || this.ballXPos >= (double)(1024 - this.ballSize)) {
            this.ballXSpeed = -this.ballXSpeed;
         }
         if (this.ballXPos2 <= 0.0 || this.ballXPos2 >= (double)(1024 - this.ballSize)) { //deuxième balle
            this.ballXSpeed2 = -this.ballXSpeed2;
         }

         if (this.ballYPos <= 0.0) {
            this.ballYSpeed = -this.ballYSpeed;
         }
         if (this.ballYPos2 <= 0.0) {  //deuxième balle
            this.ballYSpeed2 = -this.ballYSpeed2;
         }

         if (this.ballYPos > 768.0) {
            this.gameStarted = false;
         }
         if (this.ballYPos2 > 768.0) { //deuxième balle
            this.gameStarted = false;
         }

         if (this.ballYPos + (double)this.ballSize >= this.racketYPos - (double)(this.racketHeight / 2) && this.ballXPos + (double)this.ballSize >= this.racketXPos - (double)(this.racketWidth / 2) && this.ballXPos <= this.racketXPos + (double)(this.racketWidth / 2)) {
            this.ballYSpeed = -this.ballYSpeed;
         }
         if (this.ballYPos2 + (double)this.ballSize >= this.racketYPos - (double)(this.racketHeight / 2) && this.ballXPos2 + (double)this.ballSize >= this.racketXPos - (double)(this.racketWidth / 2) && this.ballXPos2 <= this.racketXPos + (double)(this.racketWidth / 2)) {
            this.ballYSpeed2 = -this.ballYSpeed2;
         }

         if (this.ballYPos > this.racketYPos) {
            this.gameStarted = false;

            for(i = 0; i < 5; ++i) {
               for(j = 0; j < 12; ++j) {
                  this.bricks[i][j] = true;
               }
            }

            this.score = 0;
         }
         if (this.ballYPos2 > this.racketYPos) {
            this.gameStarted = false;

            for(i = 0; i < 5; ++i) {
               for(j = 0; j < 12; ++j) {
                  this.bricks[i][j] = true;
               }
            }

            this.score = 0;
         }
      } else {
         gc.setStroke(Color.YELLOW);
         gc.setTextAlign(TextAlignment.CENTER);
         gc.strokeText("Click to Restart", 512.0, 384.0);
         this.ballXPos = 512.0;
         this.ballYPos = 384.0;
         this.ballXPos2 = 512.0;
         this.ballYPos2 = 584.0;
      }

      gc.fillRect(this.racketXPos - (double)(this.racketWidth / 2), this.racketYPos - (double)(this.racketHeight / 2), (double)this.racketWidth, (double)this.racketHeight);
   }

   public static void main(String[] args) {
      launch(args);
   }
}
