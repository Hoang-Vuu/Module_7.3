package view;

import controller.CurrencyController;

import javax.swing.*;
import java.awt.*;

public class AddCurrencyFrame extends JFrame {

    private JTextField nameField;
    private JTextField abbrField;
    private JTextField rateField;
    private JButton saveButton;

    private CurrencyController controller;
    private Runnable onSuccess;

    public AddCurrencyFrame(CurrencyController controller, Runnable onSuccess) {
        this.controller = controller;
        this.onSuccess = onSuccess;

        setTitle("Add New Currency");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 5, 5));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Abbreviation:"));
        abbrField = new JTextField();
        add(abbrField);

        add(new JLabel("Rate to USD:"));
        rateField = new JTextField();
        add(rateField);

        saveButton = new JButton("Save");
        add(saveButton);

        add(new JLabel("")); // placeholder

        saveButton.addActionListener(e -> saveCurrency());
    }

    private void saveCurrency() {
        try {
            String name = nameField.getText();
            String abbr = abbrField.getText();
            double rate = Double.parseDouble(rateField.getText());

            controller.addCurrency(abbr, name, rate);

            if (onSuccess != null) onSuccess.run();

            JOptionPane.showMessageDialog(this, "Currency added successfully!");
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid number for rate.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
