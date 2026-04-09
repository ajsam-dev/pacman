package dk.sdu.imada.oop26;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application{
 public static void main(String[] args) {
   launch(args);
  }

  public void start(Stage primaryStage){
    SceneManager sceneManager = new SceneManager(primaryStage);
    sceneManager.showLoginScreen();
  }
}
