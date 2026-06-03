import javax.swing.*;
import java.awt.*;

public class ParkingGUI extends JFrame {

    private ParkingPlace parkingPlace;

    private JTextField carNumberField;
    private JTextField ownerField;
    private JTextField timeField;

    private JTextArea outputArea;

    public ParkingGUI() {

        parkingPlace = new ParkingPlace(5);

        setTitle("Smart Parking System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 5, 5));

        panel.add(new JLabel("Car Number"));
        carNumberField = new JTextField();
        panel.add(carNumberField);

        panel.add(new JLabel("Owner Name"));
        ownerField = new JTextField();
        panel.add(ownerField);

        panel.add(new JLabel("Entry Time"));
        timeField = new JTextField();
        panel.add(timeField);

        JButton parkBtn = new JButton("Park Car");
        JButton removeBtn = new JButton("Remove Car");
        JButton searchBtn = new JButton("Search Car");
        JButton slotsBtn = new JButton("Show Slots");
        JButton displayBtn = new JButton("Display Cars");

        panel.add(parkBtn);
        panel.add(removeBtn);
        panel.add(searchBtn);
        panel.add(slotsBtn);
        panel.add(displayBtn);

        outputArea = new JTextArea();
        outputArea.setEditable(false);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        parkBtn.addActionListener(e -> parkCar());
        removeBtn.addActionListener(e -> removeCar());
        searchBtn.addActionListener(e -> searchCar());
        slotsBtn.addActionListener(e -> showSlots());
        displayBtn.addActionListener(e -> displayCars());
    }

    private void parkCar() {

        String number = carNumberField.getText().trim();
        String owner = ownerField.getText().trim();
        String time = timeField.getText().trim();

        if (number.isEmpty() || owner.isEmpty() || time.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please Fill All Fields"
            );

            return;
        }

        Car car = new Car(number, owner, time);

        outputArea.setText(parkingPlace.parkCar(car));

        carNumberField.setText("");
        ownerField.setText("");
        timeField.setText("");
    }

    private void removeCar() {

        String number = JOptionPane.showInputDialog(
                this,
                "Enter Car Number"
        );

        if (number != null) {
            outputArea.setText(
                    parkingPlace.removeCar(number)
            );
        }
    }

    private void searchCar() {

        String number = JOptionPane.showInputDialog(
                this,
                "Enter Car Number"
        );

        if (number != null) {
            outputArea.setText(
                    parkingPlace.searchCar(number)
            );
        }
    }

    private void showSlots() {

        outputArea.setText(
                parkingPlace.getSlotStatus()
                        + "\nAvailable Slots: "
                        + parkingPlace.getAvailableSlots()
        );
    }

    private void displayCars() {

        outputArea.setText(
                parkingPlace.displayAllCars()
        );
    }
}