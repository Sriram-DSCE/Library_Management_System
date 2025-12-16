package controller;

import dao.BookDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Book;
import util.LogoutUtil;

import java.net.URL;
import java.util.ResourceBundle;

public class BookController implements Initializable {

    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField quantityField;

    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, Integer> colId;
    @FXML private TableColumn<Book, String> colTitle;
    @FXML private TableColumn<Book, String> colAuthor;
    @FXML private TableColumn<Book, Integer> colQuantity;
    @FXML
    private void logout() {
        LogoutUtil.logout(bookTable);
    }


    private final ObservableList<Book> bookList =
            FXCollections.observableArrayList();

    private Book selectedBook;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        loadBooks();
    }

    @FXML
    public void addBook() {
        BookDAO.addBook(
                titleField.getText(),
                authorField.getText(),
                Integer.parseInt(quantityField.getText())
        );
        loadBooks();
        clearFields();
    }

    @FXML
    public void selectBook() {
        selectedBook = bookTable.getSelectionModel().getSelectedItem();
        if (selectedBook != null) {
            titleField.setText(selectedBook.getTitle());
            authorField.setText(selectedBook.getAuthor());
            quantityField.setText(String.valueOf(selectedBook.getQuantity()));
        }
    }

    @FXML
    public void updateBook() {
        if (selectedBook != null) {
            BookDAO.updateBook(
                    selectedBook.getId(),
                    titleField.getText(),
                    authorField.getText(),
                    Integer.parseInt(quantityField.getText())
            );
            loadBooks();
            clearFields();
        }
    }

    @FXML
    public void deleteBook() {
        if (selectedBook != null) {
            BookDAO.deleteBook(selectedBook.getId());
            loadBooks();
            clearFields();
        }
    }

    private void loadBooks() {
        bookList.clear();
        bookList.addAll(BookDAO.getAllBooks());
        bookTable.setItems(bookList);
    }

    private void clearFields() {
        titleField.clear();
        authorField.clear();
        quantityField.clear();
        selectedBook = null;
    }
}
