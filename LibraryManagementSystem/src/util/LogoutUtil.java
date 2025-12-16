package util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class LogoutUtil {

    public static void logout(Node anyNodeOnScreen) {
        try {
            Stage stage = (Stage) anyNodeOnScreen.getScene().getWindow();
            stage.setScene(new Scene(
                    FXMLLoader.load(
                            LogoutUtil.class.getResource("/view/login.fxml")
                    )
            ));
            stage.setTitle("Library Management System - Login");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
