package view;

import controller.CurrencyController;
import entity.Currency;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class CurrencyConverterView extends JFrame {

    private JTextField amountField;
    private JComboBox<String> fromCurrency;
    private JComboBox<String> toCurrency;
    private JButton convertButton;
    private JButton addButton;
    private JLabel resultLabel;

    private CurrencyController controller;

    public CurrencyConverterView() {
        controller = new CurrencyController();

        setTitle("Currency Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 250);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 5, 5));

        panel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        panel.add(new JLabel("From:"));
        fromCurrency = new JComboBox<>();
        panel.add(fromCurrency);

        panel.add(new JLabel("To:"));
        toCurrency = new JComboBox<>();
        panel.add(toCurrency);

        convertButton = new JButton("Convert");
        panel.add(convertButton);

        addButton = new JButton("Add Currency");
        panel.add(addButton);

        panel.add(new JLabel("Result:"));
        resultLabel = new JLabel("0.00");
        panel.add(resultLabel);

        add(panel);

        loadCurrencies();

        convertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    String from = (String) fromCurrency.getSelectedItem();
                    String to = (String) toCurrency.getSelectedItem();
                    double result = controller.convert(from, to, amount);
                    resultLabel.setText(String.format("%.2f", result));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                            "Please enter a valid number.",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddCurrencyDialog();
            }
        });
    }

    private void loadCurrencies() {
        List<Currency> currencies = controller.getAllCurrencies();
        if (currencies != null) {
            fromCurrency.removeAllItems();
            toCurrency.removeAllItems();
            for (Currency c : currencies) {
                fromCurrency.addItem(c.getAbbreviation());
                toCurrency.addItem(c.getAbbreviation());
            }
        }
    }

    private void showAddCurrencyDialog() {
        JTextField nameField = new JTextField();
        JTextField abbrField = new JTextField();
        JTextField rateField = new JTextField();

        Object[] message = {
                "Name:", nameField,
                "Abbreviation:", abbrField,
                "Rate to USD:", rateField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Add New Currency", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                String abbr = abbrField.getText();
                double rateToUsd = Double.parseDouble(rateField.getText());

                Currency newCurrency = new Currency(abbr, name, rateToUsd);
                currencyDao.insertCurrency(newCurrency);

                newStage.close();
                mainController.updateCurrencyList(); // refresh main list
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Error");
                alert.setHeaderText(null);
                alert.setContentText("Invalid input or database error!");
                alert.showAndWait();
            }
        });

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Abbreviation:"), 0, 1);
        grid.add(abbrField, 1, 1);
        grid.add(new Label("Rate to USD:"), 0, 2);
        grid.add(rateField, 1, 2);
        grid.add(addButton, 1, 3);

        Scene scene = new Scene(grid, 300, 200);
        newStage.setScene(scene);
        newStage.showAndWait();
    }
}
