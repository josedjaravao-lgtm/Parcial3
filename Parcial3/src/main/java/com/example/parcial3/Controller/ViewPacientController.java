package com.example.parcial3.Controller;

import com.example.parcial3.Model.Patient;
import com.example.parcial3.Model.Person;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class ViewPacientController {

    @FXML
    private TableView<Producto> productTable;
    @FXML
    private TableColumn<Producto, String> nameColumn;
    @FXML
    private TableColumn<Producto, String> codeColumn;
    @FXML
    private TableColumn<Producto, String> descriptionColumn;
    @FXML
    private TableColumn<Producto, String> PriceColumn;
    @FXML
    private Label welcomeText;

    private static ObservableList<Producto> productListStatic = FXCollections.observableArrayList();
    private ObservableList<Producto> productList = productListStatic;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (productListStatic.isEmpty()) {
            loadDummyData();
        }


        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        codeColumn.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        PriceColumn.setCellValueFactory(new PropertyValueFactory<>("precio"));


        productTable.setItems(productListStatic);
    }

    public static void addProducto(Producto newProduct) {
        productListStatic.add(newProduct);
    }

    private void loadDummyData() {

        Person pacient1 = new Patient("1032988652", "Ana Perez", "mujer",24);
        Producto Producto2 = new Producto("Aceite", "P02", "Aceite de cocina 1L", 5.00);


        productListStatic.add(pacient1);
        productListStatic.add(Producto2);

    }

    @FXML
    private void onEliminar() {

        Producto selectedProduct = productTable.getSelectionModel().getSelectedItem();


        if (selectedProduct == null) {
            showAlert(Alert.AlertType.WARNING, "Selección Requerida",
                    "Por favor, selecciona un producto de la tabla para eliminarlo.");
            return;
        }


        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Confirmación de Eliminación");
        confirmationAlert.setHeaderText("¿Estás seguro de que quieres eliminar a este producto?");
        confirmationAlert.setContentText("Producto a eliminar: " + selectedProduct.getName() +
                " (Código: " + selectedProduct.getCodigo() + ")");


        Optional<ButtonType> result = confirmationAlert.showAndWait();


        if (result.isPresent() && result.get() == ButtonType.OK) {

            performDeletion(selectedProduct);
        }

    }


    private void performDeletion(Producto productToDelete) {

        boolean removed = productListStatic.remove(productToDelete);

        if (removed) {

            showAlert(Alert.AlertType.INFORMATION, "Eliminación Exitosa",
                    "El producto " + productToDelete.getName() + " ha sido eliminado correctamente.");
        } else {
            showAlert(Alert.AlertType.ERROR, "Error de Eliminación",
                    "No se pudo encontrar al producto en la lista para eliminarlo.");
        }
    }


    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
    public static ObservableList<Producto> getProductListStatic() {
        return productListStatic;
    }
}
}
