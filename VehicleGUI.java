import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

// Vehicle class
class Vehicle {
    private String id;
    private String brand;
    private String model;
    private double pricePerDay;
    private boolean rented;
    private String rentedBy; // track who rented

    public Vehicle(String id, String brand, String model, double pricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.rented = false;
        this.rentedBy = null;
    }

    public String getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPricePerDay() { return pricePerDay; }
    public boolean isRented() { return rented; }
    public void setRented(boolean rented) { this.rented = rented; }
    public String getRentedBy() { return rentedBy; }
    public void setRentedBy(String rentedBy) { this.rentedBy = rentedBy; }

    @Override
    public String toString() {
        return id + " - " + brand + " " + model + " (₹" + pricePerDay + "/day)";
    }
}

// Main GUI class
public class VehicleGUI extends JFrame {
    private JComboBox<Vehicle> vehicleBox;
    private JTextField customerField, daysField;
    private JTextArea outputArea;

    private java.util.List<Vehicle> vehicles;
    private java.util.List<String> rentalHistory;

    public VehicleGUI() {
        setTitle("Vehicle Rental System");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        vehicles = new ArrayList<>();
        rentalHistory = new ArrayList<>();

        // Sample vehicles
        vehicles.add(new Vehicle("V1", "Honda", "City", 1500));
        vehicles.add(new Vehicle("V2", "Toyota", "Innova", 2000));
        vehicles.add(new Vehicle("V3", "Royal Enfield", "Classic 350", 800));
        vehicles.add(new Vehicle("V4", "Kia", "Seltos", 1800));

        // Components
        vehicleBox = new JComboBox<>(vehicles.toArray(new Vehicle[0]));
        customerField = new JTextField(10);
        daysField = new JTextField(5);

        JButton rentBtn = new JButton("Rent Vehicle");
        JButton cancelBtn = new JButton("Cancel Rent");
        JButton exitBtn = new JButton("Exit");

        outputArea = new JTextArea(12, 55);
        outputArea.setEditable(false);

        // Layout
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Customer Name:"));
        inputPanel.add(customerField);
        inputPanel.add(new JLabel("Select Vehicle:"));
        inputPanel.add(vehicleBox);
        inputPanel.add(new JLabel("Days:"));
        inputPanel.add(daysField);
        inputPanel.add(rentBtn);
        inputPanel.add(cancelBtn);
        inputPanel.add(exitBtn);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Rent button action
        rentBtn.addActionListener(e -> {
            String customer = customerField.getText().trim();
            String daysText = daysField.getText().trim();

            if (customer.isEmpty() || daysText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields!");
                return;
            }

            try {
                int days = Integer.parseInt(daysText);
                Vehicle selected = (Vehicle) vehicleBox.getSelectedItem();

                if (selected.isRented()) {
                    JOptionPane.showMessageDialog(null, "Vehicle already rented!");
                    return;
                }

                double bill = days * selected.getPricePerDay();
                selected.setRented(true);
                selected.setRentedBy(customer);

                String record = "Customer: " + customer + " rented " + selected +
                                " for " + days + " days. Bill = ₹" + bill;
                rentalHistory.add(record);

                outputArea.append(record + "\n");

                // Clear fields
                customerField.setText("");
                daysField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid number of days!");
            }
        });

        // Cancel rent button action (by customer name)
        cancelBtn.addActionListener(e -> {
            String customer = customerField.getText().trim();

            if (customer.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Enter customer name to cancel rent!");
                return;
            }

            boolean found = false;
            for (Vehicle v : vehicles) {
                if (v.isRented() && customer.equalsIgnoreCase(v.getRentedBy())) {
                    v.setRented(false);
                    v.setRentedBy(null);
                    String record = "Rental for customer " + customer + " (Vehicle: " + v + ") has been CANCELLED.";
                    rentalHistory.add(record);
                    outputArea.append(record + "\n");
                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(null, "No rental found for customer: " + customer);
            }

            customerField.setText("");
            daysField.setText("");
        });

        // Exit button action
        exitBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    null, "Are you sure you want to exit?",
                    "Exit Confirmation", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VehicleGUI().setVisible(true));
    }
}
