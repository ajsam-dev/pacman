package dk.sdu.imada.oop26;

import dk.sdu.imada.oop26.login.LoginController;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {
  private Stage primaryStage;
  private LoginController loginController;

  public SceneManager(Stage stage) {
    this.primaryStage = stage;
    loginController = new LoginController(this);
  }

  public void showLoginScreen() {
    Scene loginScene = new Scene(loginController.getView(), 600, 400);
    primaryStage.setTitle("Login view");
    primaryStage.setScene(loginScene);
    primaryStage.show();
  }

}
