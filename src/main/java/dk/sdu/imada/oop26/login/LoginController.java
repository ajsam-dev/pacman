package dk.sdu.imada.oop26.login;

import dk.sdu.imada.oop26.SceneManager;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class LoginController {
  private SceneManager manager;

  public LoginController(SceneManager manager){
    this.manager = manager;
  }

  public Region getView(){
    Label label = new Label("Hej med dig");
    Region vbox = new VBox(label);
    return vbox;
  }

  
}
