package com.uniquindio.edu.co.application.controllers;

import com.uniquindio.edu.co.application.CourierApp;
import com.uniquindio.edu.co.application.models.*;
import com.uniquindio.edu.co.application.models.Utils;
import com.uniquindio.edu.co.application.services.AdminService;
import com.uniquindio.edu.co.application.services.ShipmentService;
import com.uniquindio.edu.co.application.models.enums.Availability;
import com.uniquindio.edu.co.application.models.enums.ShipmentStatus;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AdminDashboardController implements Initializable {
    
    @FXML private TabPane mainTabPane;
    @FXML private Tab dashboardTab;
    @FXML private Tab usersTab;
    @FXML private Tab couriersTab;
    @FXML private Tab shipmentsTab;
    @FXML private Tab metricsTab;
    
    // Dashboard Tab
    @FXML private Label totalUsersLabel;
    @FXML private Label totalCouriersLabel;
    @FXML private Label totalShipmentsLabel;
    @FXML private Label activeCouriersLabel;
    
    // Users Tab
    @FXML private TableView<UserNew> usersTable;
    @FXML private TableColumn<UserNew, String> userIdColumn;
    @FXML private TableColumn<UserNew, String> userNameColumn;
    @FXML private TableColumn<UserNew, String> userEmailColumn;
    @FXML private TextField newUserNameField;
    @FXML private TextField newUserEmailField;
    @FXML private TextField newUserPhoneField;
    @FXML private TextField newUserPasswordField;
    
    // Couriers Tab
    @FXML private TableView<Courier> couriersTable;
    @FXML private TableColumn<Courier, String> courierIdColumn;
    @FXML private TableColumn<Courier, String> courierNameColumn;
    @FXML private TableColumn<Courier, String> courierStatusColumn;
    @FXML private TableColumn<Courier, String> courierZoneColumn;
    @FXML private TextField newCourierNameField;
    @FXML private TextField newCourierDocField;
    @FXML private TextField newCourierPhoneField;
    @FXML private TextField newCourierZoneField;
    
    // Shipments Tab
    @FXML private TableView<Shipment> adminShipmentsTable;
    @FXML private TableColumn<Shipment, String> shipmentIdColumn;
    @FXML private TableColumn<Shipment, String> shipmentStatusColumn;
    @FXML private TableColumn<Shipment, String> shipmentCourierColumn;
    @FXML private ComboBox<Shipment> shipmentSelectCombo;
    @FXML private ComboBox<Courier> courierSelectCombo;
    
    // Metrics Tab
    @FXML private BarChart<String, Number> shipmentsChart;
    @FXML private PieChart statusChart;
    
    private CourierApp courierApp;
    private AdminService adminService;
    private ShipmentService shipmentService;
    private ObservableList<UserNew> usersData = FXCollections.observableArrayList();
    private ObservableList<Courier> couriersData = FXCollections.observableArrayList();
    private ObservableList<Shipment> adminShipmentsData = FXCollections.observableArrayList();
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initializeTables();
    }
    
    public void setCourierApp(CourierApp courierApp) {
        this.courierApp = courierApp;
        this.adminService = courierApp.getAdminService();
        this.shipmentService = courierApp.getShipmentService();
        
        loadDashboard();
        loadUsers();
        loadCouriers();
        loadShipments();
        loadMetrics();
    }
    
    private void initializeTables() {
        if (usersTable != null) {
            userIdColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
            userNameColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getFullName()));
            userEmailColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));
            usersTable.setItems(usersData);
        }
        
        if (couriersTable != null) {
            courierIdColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
            courierNameColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
            courierStatusColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getStatus().toString()));
            courierZoneColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCoverageZone()));
            couriersTable.setItems(couriersData);
        }
        
        if (adminShipmentsTable != null) {
            shipmentIdColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
            shipmentStatusColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getStatus().toString()));
            shipmentCourierColumn.setCellValueFactory(cellData -> {
                Courier courier = cellData.getValue().getAssignedCourier();
                String text = courier != null ? courier.getName() : "Sin asignar";
                return new javafx.beans.property.SimpleStringProperty(text);
            });
            adminShipmentsTable.setItems(adminShipmentsData);
        }
    }
    
    private void loadDashboard() {
        if (totalUsersLabel != null) {
            totalUsersLabel.setText(String.valueOf(usersData.size()));
        }
        if (totalCouriersLabel != null) {
            totalCouriersLabel.setText(String.valueOf(couriersData.size()));
        }
        if (totalShipmentsLabel != null) {
            totalShipmentsLabel.setText(String.valueOf(adminShipmentsData.size()));
        }
        if (activeCouriersLabel != null) {
            long active = couriersData.stream()
                    .filter(c -> c.getStatus() == Availability.AVAILABLE || c.getStatus() == Availability.BUSY)
                    .count();
            activeCouriersLabel.setText(String.valueOf(active));
        }
    }
    
    private void loadUsers() {
        usersData.clear();
        usersData.addAll(courierApp.getUserService().getAllUsers());
        loadDashboard();
    }
    
    private void loadCouriers() {
        couriersData.clear();
        couriersData.addAll(courierApp.getCourierService().getAllCouriers());
        
        if (courierSelectCombo != null) {
            courierSelectCombo.getItems().clear();
            courierSelectCombo.getItems().addAll(couriersData);
        }
        
        loadDashboard();
    }
    
    private void loadShipments() {
        adminShipmentsData.clear();
        adminShipmentsData.addAll(shipmentService.getAllShipments());
        
        if (shipmentSelectCombo != null) {
            shipmentSelectCombo.getItems().clear();
            shipmentSelectCombo.getItems().addAll(adminShipmentsData);
        }
        
        loadDashboard();
    }
    
    private void loadMetrics() {
        // Create status chart
        if (statusChart != null) {
            statusChart.getData().clear();
            
            long pending = adminShipmentsData.stream().filter(s -> s.getStatus() == ShipmentStatus.PENDING).count();
            long inTransit = adminShipmentsData.stream().filter(s -> s.getStatus() == ShipmentStatus.IN_TRANSIT).count();
            long delivered = adminShipmentsData.stream().filter(s -> s.getStatus() == ShipmentStatus.DELIVERED).count();
            
            statusChart.getData().add(new PieChart.Data("Pendiente", pending));
            statusChart.getData().add(new PieChart.Data("En Tránsito", inTransit));
            statusChart.getData().add(new PieChart.Data("Entregado", delivered));
        }
    }
    
    @FXML
    private void handleCreateUser(ActionEvent event) {
        try {
            UserNew user = courierApp.getUserService().createUser(
                newUserNameField.getText(),
                newUserEmailField.getText(),
                newUserPhoneField.getText(),
                newUserPasswordField.getText()
            );
            
            Utils.showInfoMessage("Éxito", "Usuario creado: " + user.getId());
            
            newUserNameField.clear();
            newUserEmailField.clear();
            newUserPhoneField.clear();
            newUserPasswordField.clear();
            
            loadUsers();
            
        } catch (Exception e) {
            Utils.showErrorMessage("Error", "No se pudo crear el usuario");
        }
    }
    
    @FXML
    private void handleDeleteUser(ActionEvent event) {
        UserNew selected = usersTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            courierApp.getUserRepository().delete(selected.getId());
            Utils.showInfoMessage("Éxito", "Usuario eliminado");
            loadUsers();
        }
    }
    
    @FXML
    private void handleCreateCourier(ActionEvent event) {
        try {
            Courier courier = new Courier(
                newCourierNameField.getText(),
                newCourierDocField.getText(),
                newCourierPhoneField.getText(),
                newCourierZoneField.getText()
            );
            
            courierApp.getCourierService().addCourier(courier);
            
            Utils.showInfoMessage("Éxito", "Repartidor creado: " + courier.getId());
            
            newCourierNameField.clear();
            newCourierDocField.clear();
            newCourierPhoneField.clear();
            newCourierZoneField.clear();
            
            loadCouriers();
            
        } catch (Exception e) {
            Utils.showErrorMessage("Error", "No se pudo crear el repartidor");
        }
    }
    
    @FXML
    private void handleAssignCourier(ActionEvent event) {
        Shipment shipment = shipmentSelectCombo.getValue();
        Courier courier = courierSelectCombo.getValue();
        
        if (shipment != null && courier != null) {
            try {
                shipmentService.assignCourier(shipment.getId(), courier.getId());
                Utils.showInfoMessage("Éxito", "Repartidor asignado correctamente");
                loadShipments();
            } catch (Exception e) {
                Utils.showErrorMessage("Error", "No se pudo asignar el repartidor");
            }
        } else {
            Utils.showErrorMessage("Error", "Por favor seleccione envío y repartidor");
        }
    }
    
    @FXML
    private void handleUpdateShipmentStatus(ActionEvent event) {
        Shipment selected = adminShipmentsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                String newStatus = "IN_TRANSIT"; // Simplified - should use a dialog
                shipmentService.updateStatus(selected.getId(), newStatus);
                Utils.showInfoMessage("Éxito", "Estado actualizado");
                loadShipments();
                loadMetrics();
            } catch (Exception e) {
                Utils.showErrorMessage("Error", "No se pudo actualizar el estado");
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

