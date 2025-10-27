package com.uniquindio.edu.co.application.controllers;

import java.net.URL;
import java.util.ResourceBundle;

import com.uniquindio.edu.co.application.CourierApp;
import com.uniquindio.edu.co.application.models.*;
import com.uniquindio.edu.co.application.models.Utils;
import com.uniquindio.edu.co.application.services.UserService;
import com.uniquindio.edu.co.application.services.CourierService;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class LoginController implements Initializable {
    private CourierApp courierApp;

    @FXML
    private TextField emailTXT;

    @FXML
    private Button loginBtn;

    @FXML
    private TextField passwordTXT;

    @FXML
    void loginUser(ActionEvent event) {

        try {
            if (!Utils.isValidEmail(emailTXT.getText())){
                throw new Exception("El email debe ser válido del tipo user@gmail.com");
            }
            if (!Utils.isValidString(passwordTXT.getText())){
                throw new Exception("Ingrese una contraseña");
            }

            boolean loginSuccess = courierApp.loginUser(emailTXT.getText(), passwordTXT.getText());
            
            if (loginSuccess) {
                if (courierApp.isAdmin()) {
                    courierApp.showAdminDashboard();
                } else {
                    courierApp.showUserDashboard();
                }
            } else {
                throw new Exception("Credenciales incorrectas");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            Utils.showErrorMessage("Error al hacer login", e.getMessage());
        }

        }


    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        // TODO Auto-generated method stub
    }

    public void setCourierApp(CourierApp courierApp) {
        this.courierApp = courierApp;
    }

    @FXML
    private void handleRegisterClient(ActionEvent event) {
        try {
            // Crear diálogo de registro
            Dialog<String> dialog = new Dialog<>();
            dialog.setTitle("Registro de Cliente");
            dialog.setHeaderText("Complete los datos para registrarse");

            ButtonType registerButtonType = new ButtonType("Registrarse", ButtonBar.ButtonData.OK_DONE);
            dialog.getDialogPane().getButtonTypes().addAll(registerButtonType, ButtonType.CANCEL);

            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));

            TextField nameField = new TextField();
            nameField.setPromptText("Nombre completo");
            TextField emailField = new TextField();
            emailField.setPromptText("Email");
            TextField phoneField = new TextField();
            phoneField.setPromptText("Teléfono");
            PasswordField passwordField = new PasswordField();
            passwordField.setPromptText("Contraseña");

            grid.add(new Label("Nombre:"), 0, 0);
            grid.add(nameField, 1, 0);
            grid.add(new Label("Email:"), 0, 1);
            grid.add(emailField, 1, 1);
            grid.add(new Label("Teléfono:"), 0, 2);
            grid.add(phoneField, 1, 2);
            grid.add(new Label("Contraseña:"), 0, 3);
            grid.add(passwordField, 1, 3);

            dialog.getDialogPane().setContent(grid);

            // Convertir resultado cuando se presiona el botón de registro
            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == registerButtonType) {
                    return "register";
                }
                return null;
            });

            dialog.showAndWait().ifPresent(result -> {
                if (result != null && !nameField.getText().isEmpty() && 
                    !emailField.getText().isEmpty() && 
                    !phoneField.getText().isEmpty() && 
                    !passwordField.getText().isEmpty()) {
                    try {
                        UserService userService = courierApp.getUserService();
                        
                        // Verificar si el email ya existe
                        if (userService.getUserByEmail(emailField.getText()).isPresent()) {
                            Utils.showErrorMessage("Error", "El email ya está registrado");
                            return;
                        }
                        
                        UserNew newUser = userService.createUser(
                            nameField.getText(),
                            emailField.getText(),
                            phoneField.getText(),
                            passwordField.getText()
                        );
                        
                        Utils.showInfoMessage("Éxito", "Usuario registrado correctamente: " + newUser.getId());
                        
                        // Limpiar campos de login y pre-llenar email
                        emailTXT.setText(emailField.getText());
                        passwordTXT.clear();
                        
                    } catch (Exception e) {
                        Utils.showErrorMessage("Error", "No se pudo registrar el usuario");
                    }
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleRegisterCourier(ActionEvent event) {
        try {
            // Crear diálogo de registro
            Dialog<String> dialog = new Dialog<>();
            dialog.setTitle("Registro de Repartidor");
            dialog.setHeaderText("Complete los datos para registrarse como repartidor");

            ButtonType registerButtonType = new ButtonType("Registrarse", ButtonBar.ButtonData.OK_DONE);
            dialog.getDialogPane().getButtonTypes().addAll(registerButtonType, ButtonType.CANCEL);

            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));

            TextField nameField = new TextField();
            nameField.setPromptText("Nombre completo");
            TextField docField = new TextField();
            docField.setPromptText("Número de documento");
            TextField phoneField = new TextField();
            phoneField.setPromptText("Teléfono");
            TextField zoneField = new TextField();
            zoneField.setPromptText("Zona de cobertura");

            grid.add(new Label("Nombre:"), 0, 0);
            grid.add(nameField, 1, 0);
            grid.add(new Label("Documento:"), 0, 1);
            grid.add(docField, 1, 1);
            grid.add(new Label("Teléfono:"), 0, 2);
            grid.add(phoneField, 1, 2);
            grid.add(new Label("Zona:"), 0, 3);
            grid.add(zoneField, 1, 3);

            dialog.getDialogPane().setContent(grid);

            // Convertir resultado cuando se presiona el botón de registro
            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == registerButtonType) {
                    return "register";
                }
                return null;
            });

            dialog.showAndWait().ifPresent(result -> {
                if (result != null && !nameField.getText().isEmpty() && 
                    !docField.getText().isEmpty() && 
                    !phoneField.getText().isEmpty() && 
                    !zoneField.getText().isEmpty()) {
                    try {
                        CourierService courierService = courierApp.getCourierService();
                        
                        Courier newCourier = new Courier(
                            nameField.getText(),
                            docField.getText(),
                            phoneField.getText(),
                            zoneField.getText()
                        );
                        
                        courierService.addCourier(newCourier);
                        
                        Utils.showInfoMessage("Éxito", "Repartidor registrado correctamente: " + newCourier.getId());
                        
                    } catch (Exception e) {
                        Utils.showErrorMessage("Error", "No se pudo registrar el repartidor");
                    }
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
