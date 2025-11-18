package com.example.parcial3.Controller;

import com.example.parcial3.Model.Patient;
import com.example.parcial3.Model.Person;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PacientRegistrationController {
    @FXML
    private TextField nameField;
    @FXML
    private TextField IdField;
    @FXML
    private TextField AgeField;
    @FXML
    private TextField genderField;
    @FXML
    private Label welcomeText;


    private void showAlert(String title, String content) {
        Alert errorAlert = new Alert(Alert.AlertType.ERROR);
        errorAlert.setTitle(title);
        errorAlert.setHeaderText(null);
        errorAlert.setContentText(content);
        errorAlert.showAndWait();
    }

    @FXML
    protected void onRegisterButtonClick() {
        String name = nameField.getText().trim();
        String Id = IdField.getText().trim();
        String Age = AgeField.getText().trim();
        String gender = genderField.getText().trim();



        if (name.isEmpty() || Id.isEmpty() || gender.isEmpty()
                || Age.isEmpty() ) {
            showAlert("Error de Validación", "Por favor, complete todos los campos para registrar el producto.");
            return;
        }


        if (!name.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ\\s]+")) {
            showAlert("Error de Formato", "El campo Nombre solo debe contener letras.");
            return;
        }


        Integer patientAge;
        try {

            patientAge = Integer.parseInt(Age);
            if (patientAge <= 0) {
                showAlert("Error de Formato", "El valor del Precio debe ser un número positivo.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert("Error de Formato", "El campo Precio debe ser un número decimal o entero válido.");
            return;



        if (!Id.matches("[a-zA-Z0-9\\s]+")) {
            showAlert("Error de Formato", "El campo Código solo debe contener letras y números.");
            return;
        }


        if (gender.equalsIgnoreCase("hombre") ||gender.equalsIgnoreCase("mujer")) {
            showAlert("Error de Validación", "El genero no existe");
            return;
        }


        Person newPacient = new Patient(name, Id, gender, patientAge);


        ViewPacientController.addPersona(newPacient);

        System.out.println("Nuevo Producto Registrado:");
        System.out.println(newPacient.toString());

        Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
        successAlert.setTitle("Registro Exitoso");
        successAlert.setHeaderText(null);
        successAlert.setContentText("El producto " + name + " ha sido registrado correctamente.");
        successAlert.showAndWait();


        nameField.clear();
        IdField.clear();
        AgeField.clear();
        genderField.clear();
    }
}
}
