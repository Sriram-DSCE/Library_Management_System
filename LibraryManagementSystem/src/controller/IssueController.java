package controller;
import util.LogoutUtil;

import dao.IssueDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

public class IssueController {

    @FXML
    private TextField bookIdField;

    @FXML
    private TextField issueIdField;

    @FXML
    public void issueBook() {
        IssueDAO.issueBook(Integer.parseInt(bookIdField.getText()));
        showAlert("Book Issued Successfully");
        bookIdField.clear();
    }
    @FXML
    private void logout() {
        LogoutUtil.logout(bookIdField);
    }


    @FXML
    public void returnBook() {
        IssueDAO.returnBook(Integer.parseInt(issueIdField.getText()));
        showAlert("Book Returned Successfully");
        issueIdField.clear();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
