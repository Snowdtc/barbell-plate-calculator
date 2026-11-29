import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class PlateCalculatorGUI extends JFrame {
    private String configFileName = "config.txt";

    private JComboBox<String> unitSelector;
    private JLabel targetWeightLabel;
    private JLabel barWeightLabel;
    private JTextField targetWeightField;
    private JTextField barWeightField;
    private JButton calculateButton;
    private JTextArea resultArea;
    private PlateCalculator calculator;

    public PlateCalculatorGUI() {
        calculator = new PlateCalculator();

        setTitle("Barbell Plate Calculator");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        inputPanel.add(new JLabel("Unit:"));
        String[] units = {"lbs", "kg"};
        unitSelector = new JComboBox<String>(units);
        inputPanel.add(unitSelector);

        targetWeightLabel = new JLabel("Target Weight (lbs):");
        inputPanel.add(targetWeightLabel);
        targetWeightField = new JTextField();
        inputPanel.add(targetWeightField);

        barWeightLabel = new JLabel("Bar Weight (lbs):");
        inputPanel.add(barWeightLabel);
        barWeightField = new JTextField(loadDefaultBarWeight());
        inputPanel.add(barWeightField);

        inputPanel.add(new JLabel(""));
        calculateButton = new JButton("Calculate");
        inputPanel.add(calculateButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultArea.setText("Enter your weights and click Calculate.");
        JScrollPane scrollPane = new JScrollPane(resultArea);

        // Listener for switching between lbs and kg
        unitSelector.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleUnitChange();
            }
        });

        // Listener for the Calculate button
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleCalculate();
            }
        });

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void handleUnitChange() {
        String selected = (String) unitSelector.getSelectedItem();
        boolean isKg = selected.equals("kg");

        if (isKg) {
            targetWeightLabel.setText("Target Weight (kg):");
            barWeightLabel.setText("Bar Weight (kg):");
        } else {
            targetWeightLabel.setText("Target Weight (lbs):");
            barWeightLabel.setText("Bar Weight (lbs):");
        }

        String currentBar = barWeightField.getText().trim();
        if (isKg && currentBar.equals("45")) {
            barWeightField.setText("20");
        } else if (!isKg && currentBar.equals("20")) {
            barWeightField.setText("45");
        }
    }

    private void handleCalculate() {
        String targetText = targetWeightField.getText().trim();
        String barText = barWeightField.getText().trim();

        if (targetText.equals("") || barText.equals("")) {
            showError("Please enter both a target weight and a bar weight.");
            return;
        }

        double targetWeight = 0;
        double barWeight = 0;

        try {
            targetWeight = Double.parseDouble(targetText);
            barWeight = Double.parseDouble(barText);
        } catch (NumberFormatException ex) {
            showError("Invalid input. Please enter valid numbers.");
            return;
        }

        if (targetWeight <= 0 || barWeight <= 0) {
            showError("Weights must be greater than zero.");
            return;
        }

        if (targetWeight < barWeight) {
            showError("Target weight cannot be less than the bar weight.");
            return;
        }

        String selected = (String) unitSelector.getSelectedItem();
        boolean isKg = selected.equals("kg");

        if (!isKg) {
            saveDefaultBarWeight(barWeight);
        }

        String output = calculator.calculatePlates(targetWeight, barWeight, isKg);
        resultArea.setText(output);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    private String loadDefaultBarWeight() {
        File file = new File(configFileName);
        if (!file.exists()) {
            return "45";
        }

        try {
            Scanner scanner = new Scanner(file);
            if (scanner.hasNextLine()) {
                String saved = scanner.nextLine().trim();
                Double.parseDouble(saved);
                scanner.close();
                return saved;
            }
            scanner.close();
        } catch (Exception e) {
            return "45";
        }

        return "45";
    }

    private void saveDefaultBarWeight(double barWeight) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(configFileName));
            if (barWeight % 1 == 0) {
                writer.println((int) barWeight);
            } else {
                writer.println(barWeight);
            }
            writer.close();
        } catch (Exception e) {
            // Do nothing if file cannot be saved
        }
    }
}