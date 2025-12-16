package controller;
import util.LogoutUtil;
import dao.UserDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.User;

import java.net.URL;
import java.util.ResourceBundle;

public class UserController implements Initializable {

    @FXML private TextField nameField;
    @FXML private TextField emailField;

    @FXML private TableView<User> userTable;
    @FXML private TableColumn<User, Integer> colId;
    @FXML private TableColumn<User, String> colName;
    @FXML private TableColumn<User, String> colEmail;

    private final ObservableList<User> userList =
            FXCollections.observableArrayList();

    private User selectedUser;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        loadUsers();
    }
    @FXML
    private void logout() {
        LogoutUtil.logout(userTable);
    }

    @FXML
    public void addUser() {
        UserDAO.addUser(nameField.getText(), emailField.getText());
        loadUsers();
        clearFields();
    }

    @FXML
    public void selectUser() {
        selectedUser = userTable.getSelectionModel().getSelectedItem();
        if (selectedUser != null) {
            nameField.setText(selectedUser.getName());
            emailField.setText(selectedUser.getEmail());
        }
    }

    @FXML
    public void deleteUser() {
        if (selectedUser != null) {
            UserDAO.deleteUser(selectedUser.getId());
            loadUsers();
            clearFields();
        }
    }

    private void loadUsers() {
        userList.clear();
        userList.addAll(UserDAO.getAllUsers());
        userTable.setItems(userList);
    }

    private void clearFields() {
        nameField.clear();
        emailField.clear();
        selectedUser = null;
    }
}
