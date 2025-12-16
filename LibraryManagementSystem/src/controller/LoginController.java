package controller;

import dao.LoginDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    @FXML
    public void login() {
        String role = LoginDAO.validateLogin(
                usernameField.getText(),
                passwordField.getText()
        );

        if (role == null) {
            showAlert("Invalid username or password");
            return;
        }

        try {
            Stage stage = (Stage) usernameField.getScene().getWindow();

            if (role.equals("ADMIN")) {
                stage.setScene(new Scene(
                        FXMLLoader.load(getClass().getResource("/view/books.fxml"))
                ));
                stage.setTitle("Library System - Admin");
            } else {
                stage.setScene(new Scene(
                        FXMLLoader.load(getClass().getResource("/view/issue.fxml"))
                ));
                stage.setTitle("Library System - User");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
