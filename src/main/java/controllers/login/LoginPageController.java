package controllers.login;

import Service.LoginService;
import Service.impl.LoginServiceImpl;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import scene.SceneManager;

public class LoginPageController {

    LoginService service = new LoginServiceImpl();

    @FXML
    private Button btnLogIn;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUserName;

    @FXML
    void btnLoginOnAction(ActionEvent event) {
       if(service.checkLoginDetails(txtUserName.getText(), txtPassword.getText())){
           SceneManager.switchPage("/view/main_dashboard.fxml");
       }
    }

    public void txtPasswordOnAction(KeyEvent keyEvent) {
    }
}
