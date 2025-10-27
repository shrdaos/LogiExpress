package com.uniquindio.edu.co.application;

import com.uniquindio.edu.co.application.models.*;
import com.uniquindio.edu.co.application.models.enums.Availability;
import com.uniquindio.edu.co.application.models.enums.UserRole;
import com.uniquindio.edu.co.application.repositories.*;
import com.uniquindio.edu.co.application.repositories.impl.*;
import com.uniquindio.edu.co.application.services.*;
import com.uniquindio.edu.co.application.strategies.SimulatedCardPayment;
import com.uniquindio.edu.co.application.controllers.LoginController;
import com.uniquindio.edu.co.application.controllers.UserDashboardController;
import com.uniquindio.edu.co.application.controllers.AdminDashboardController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class CourierApp extends Application {
    // Repositories
    private IUserRepository userRepository;
    private IShipmentRepository shipmentRepository;
    private ICourierRepository courierRepository;
    private IPaymentRepository paymentRepository;
    
    // Services
    private UserService userService;
    private ShipmentService shipmentService;
    private PaymentService paymentService;
    private AdminService adminService;
    private CourierService courierService;
    
    // Current session
    private UserNew currentUser;
    private Stage primaryStage;
    
    @Override
    public void start(Stage stage) throws IOException {
        this.primaryStage = stage;
        primaryStage.setTitle("LogiExpress - Sistema de Logística");
        
        // Initialize repositories and services
        initializeRepositories();
        initializeServices();
        
        // Load initial test data
        initializeTestData();
        
        // Show login screen
        showLogin();
    }
    
    private void initializeRepositories() {
        userRepository = new UserRepository();
        shipmentRepository = new ShipmentRepository();
        courierRepository = new CourierRepository();
        paymentRepository = new PaymentRepository();
    }
    
    private void initializeServices(){
        userService = new UserService(userRepository);
        courierService = new CourierService(courierRepository);
        shipmentService = new ShipmentService(shipmentRepository, courierRepository);
        paymentService = new PaymentService(paymentRepository, new SimulatedCardPayment());
        adminService = new AdminService(userRepository, courierRepository);
    }
    
    private void initializeTestData() {
        // Create test admin
        Admin admin = new Admin("Admin Principal", "sharon@gmail.com", "1234567890", "asdf");
        admin.setId("ADMIN-001");
        userRepository.add(admin);
        
        // Create test users
        UserNew user1 = new UserNew("Juan Pérez", "juan@example.com", "3001234567", "password123");
        user1.setId("USER-001");
        userRepository.add(user1);
        
        // Create test couriers
        Courier courier1 = new Courier("Carlos Rodríguez", "CC123456", "3009876543", "Zona Norte");
        courier1.setId("COURIER-001");
        courier1.setStatus(Availability.AVAILABLE);
        courierRepository.add(courier1);
        
        Courier courier2 = new Courier("María López", "CC789012", "3005555555", "Zona Centro");
        courier2.setId("COURIER-002");
        courier2.setStatus(Availability.AVAILABLE);
        courierRepository.add(courier2);
    }
    
    public void showLogin() throws IOException {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("views/LoginView.fxml"));
        AnchorPane root = loader.load();
        
        LoginController controller = (LoginController) loader.getController();
        controller.setCourierApp(this);
        
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    public void showUserDashboard() throws IOException {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("views/UserDashboardView.fxml"));
        AnchorPane root = loader.load();
        
        UserDashboardController controller = (UserDashboardController) loader.getController();
        controller.setCourierApp(this, currentUser);
        
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    public void showAdminDashboard() throws IOException {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("views/AdminDashboardView.fxml"));
        AnchorPane root = loader.load();
        
        AdminDashboardController controller = (AdminDashboardController) loader.getController();
        controller.setCourierApp(this);
        
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    public boolean loginUser(String email, String password) {
        try {
            UserNew user = userService.getUserByEmail(email)
                    .orElseThrow(() -> new Exception("Usuario no encontrado"));
            
            if (user.getPassword().equals(password)) {
                this.currentUser = user;
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean isAdmin() {
        return currentUser instanceof Admin;
    }
    
    // Getters for services and repositories
    public UserService getUserService() { return userService; }
    public ShipmentService getShipmentService() { return shipmentService; }
    public PaymentService getPaymentService() { return paymentService; }
    public AdminService getAdminService() { return adminService; }
    public CourierService getCourierService() { return courierService; }
    public IUserRepository getUserRepository() { return userRepository; }
    
    public static void main(String[] args) {
        launch(args);
    }
}

