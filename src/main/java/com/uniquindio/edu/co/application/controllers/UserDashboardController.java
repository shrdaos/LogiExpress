package com.uniquindio.edu.co.application.controllers;

import com.uniquindio.edu.co.application.CourierApp;
import com.uniquindio.edu.co.application.models.*;
import com.uniquindio.edu.co.application.models.Utils;
import com.uniquindio.edu.co.application.services.UserService;
import com.uniquindio.edu.co.application.services.ShipmentService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class UserDashboardController implements Initializable {
    
    @FXML private TabPane mainTabPane;
    @FXML private Tab homeTab;
    @FXML private Tab shipmentsTab;
    @FXML private Tab createShipmentTab;
    @FXML private Tab profileTab;
    
    // Home Tab
    @FXML private Label welcomeLabel;
    @FXML private Label totalShipmentsLabel;
    @FXML private Label pendingShipmentsLabel;
    @FXML private Label deliveredShipmentsLabel;
    
    // Shipments Tab
    @FXML private TableView<Shipment> shipmentsTable;
    @FXML private TableColumn<Shipment, String> idColumn;
    @FXML private TableColumn<Shipment, String> statusColumn;
    @FXML private TableColumn<Shipment, String> originColumn;
    @FXML private TableColumn<Shipment, String> destinationColumn;
    
    // Create Shipment Tab
    @FXML private TextField weightField;
    @FXML private TextField lengthField;
    @FXML private TextField widthField;
    @FXML private TextField heightField;
    @FXML private ComboBox<Address> originCombo;
    @FXML private ComboBox<Address> destinationCombo;
    @FXML private CheckBox priorityCheckbox;
    @FXML private CheckBox insuranceCheckbox;
    @FXML private Label quoteLabel;
    @FXML private Button calculateButton;
    @FXML private Button createButton;
    
    // Profile Tab
    @FXML private TextField profileNameField;
    @FXML private TextField profileEmailField;
    @FXML private TextField profilePhoneField;
    @FXML private TextField newAddressAliasField;
    @FXML private TextField newAddressStreetField;
    @FXML private TextField newAddressCityField;
    @FXML private ListView<Address> addressesList;
    
    private CourierApp courierApp;
    private UserNew currentUser;
    private UserService userService;
    private ShipmentService shipmentService;
    private ObservableList<Shipment> shipmentsData = FXCollections.observableArrayList();
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initializeTable();
    }
    
    public void setCourierApp(CourierApp courierApp, UserNew user) {
        this.courierApp = courierApp;
        this.currentUser = user;
        this.userService = courierApp.getUserService();
        this.shipmentService = courierApp.getShipmentService();
        
        loadUserData();
        loadShipments();
        loadAddresses();
    }
    
    private void initializeTable() {
        if (idColumn != null) {
            idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
            statusColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getStatus().toString()));
            originColumn.setCellValueFactory(cellData -> {
                Address origin = cellData.getValue().getOrigin();
                String text = origin != null ? origin.getStreet() : "N/A";
                return new javafx.beans.property.SimpleStringProperty(text);
            });
            destinationColumn.setCellValueFactory(cellData -> {
                Address dest = cellData.getValue().getDestination();
                String text = dest != null ? dest.getStreet() : "N/A";
                return new javafx.beans.property.SimpleStringProperty(text);
            });
            shipmentsTable.setItems(shipmentsData);
        }
    }
    
    private void loadUserData() {
        if (welcomeLabel != null && currentUser != null) {
            welcomeLabel.setText("¡Bienvenido, " + currentUser.getFullName() + "!");
        }
        
        if (profileNameField != null) {
            profileNameField.setText(currentUser.getFullName());
            profileEmailField.setText(currentUser.getEmail());
            profilePhoneField.setText(currentUser.getPhone());
        }
    }
    
    private void loadShipments() {
        List<Shipment> shipments = shipmentService.getShipmentsByUser(currentUser.getId());
        shipmentsData.clear();
        shipmentsData.addAll(shipments);
        
        updateStatistics();
    }
    
    private void updateStatistics() {
        long total = shipmentsData.size();
        long pending = shipmentsData.stream()
                .filter(s -> s.getStatus().toString().equals("PENDING") || 
                           s.getStatus().toString().equals("REGISTERED") ||
                           s.getStatus().toString().equals("IN_TRANSIT"))
                .count();
        long delivered = shipmentsData.stream()
                .filter(s -> s.getStatus().toString().equals("DELIVERED"))
                .count();
        
        if (totalShipmentsLabel != null) totalShipmentsLabel.setText(String.valueOf(total));
        if (pendingShipmentsLabel != null) pendingShipmentsLabel.setText(String.valueOf(pending));
        if (deliveredShipmentsLabel != null) deliveredShipmentsLabel.setText(String.valueOf(delivered));
    }
    
    private void loadAddresses() {
        List<Address> addresses = currentUser.getFrequentAddresses();
        if (originCombo != null) {
            originCombo.getItems().clear();
            originCombo.getItems().addAll(addresses);
        }
        if (destinationCombo != null) {
            destinationCombo.getItems().clear();
            destinationCombo.getItems().addAll(addresses);
        }
        if (addressesList != null) {
            addressesList.getItems().clear();
            addressesList.getItems().addAll(addresses);
        }
    }
    
    @FXML
    private void handleCalculateQuote(ActionEvent event) {
        try {
            double weight = Double.parseDouble(weightField.getText());
            double length = Double.parseDouble(lengthField.getText());
            double width = Double.parseDouble(widthField.getText());
            double height = Double.parseDouble(heightField.getText());
            
            // Simulate quote calculation
            double baseCost = 5.0;
            double weightCost = weight * 1.5;
            double volume = length * width * height / 1000000.0; // Convert cm³ to m³
            double volumeCost = volume * 10.0;
            double priorityCost = priorityCheckbox.isSelected() ? 5.0 : 0.0;
            double insuranceCost = insuranceCheckbox.isSelected() ? 3.0 : 0.0;
            
            double total = baseCost + weightCost + volumeCost + priorityCost + insuranceCost;
            
            if (quoteLabel != null) {
                quoteLabel.setText("Cotización: $" + String.format("%.2f", total));
            }
            
        } catch (NumberFormatException e) {
            Utils.showErrorMessage("Error", "Por favor ingrese valores numéricos válidos");
        }
    }
    
    @FXML
    private void handleCreateShipment(ActionEvent event) {
        if (originCombo.getValue() == null || destinationCombo.getValue() == null) {
            Utils.showErrorMessage("Error", "Por favor seleccione origen y destino");
            return;
        }
        
        try {
            Weight weight = new Weight(Double.parseDouble(weightField.getText()), Weight.Unit.KG);
            Dimensions dimensions = new Dimensions(
                Double.parseDouble(lengthField.getText()),
                Double.parseDouble(widthField.getText()),
                Double.parseDouble(heightField.getText())
            );
            
            Shipment shipment = shipmentService.create(
                originCombo.getValue(),
                destinationCombo.getValue(),
                weight,
                dimensions,
                currentUser
            );
            
            Utils.showInfoMessage("Éxito", "Envío creado con ID: " + shipment.getId());
            
            // Clear form
            weightField.clear();
            lengthField.clear();
            widthField.clear();
            heightField.clear();
            
            loadShipments();
            
        } catch (NumberFormatException e) {
            Utils.showErrorMessage("Error", "Por favor ingrese valores numéricos válidos");
        }
    }
    
    @FXML
    private void handleAddAddress(ActionEvent event) {
        try {
            Address address = new Address(
                newAddressAliasField.getText(),
                newAddressStreetField.getText(),
                newAddressCityField.getText(),
                new Coordinates(0.0, 0.0) // Simulated coordinates
            );
            
            currentUser.getFrequentAddresses().add(address);
            userService.updateUser(currentUser);
            
            loadAddresses();
            
            newAddressAliasField.clear();
            newAddressStreetField.clear();
            newAddressCityField.clear();
            
            Utils.showInfoMessage("Éxito", "Dirección agregada correctamente");
            
        } catch (Exception e) {
            Utils.showErrorMessage("Error", "No se pudo agregar la dirección");
        }
    }
    
    @FXML
    private void handleUpdateProfile(ActionEvent event) {
        currentUser.updateProfile(profileNameField.getText(), profilePhoneField.getText());
        userService.updateUser(currentUser);
        Utils.showInfoMessage("Éxito", "Perfil actualizado correctamente");
        loadUserData();
    }
    
    @FXML
    private void handleCancelShipment(ActionEvent event) {
        Shipment selected = shipmentsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                selected.cancel();
                shipmentService.updateStatus(selected.getId(), "CANCELLED");
                Utils.showInfoMessage("Éxito", "Envío cancelado correctamente");
                loadShipments();
            } catch (Exception e) {
                Utils.showErrorMessage("Error", "No se pudo cancelar el envío");
            }
        }
    }
    
    @FXML
    private void handleLogout(ActionEvent event) {
        try {
            courierApp.showLogin();
        } catch (Exception e) {
            e.printStackTrace();
            Utils.showErrorMessage("Error", "No se pudo cerrar sesión");
        }
    }
}

