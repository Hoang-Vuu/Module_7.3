package view;

import controller.CurrencyController;
import entity.Currency;

import javax.swing.*;
import java.awt.*;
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

        convertButton.addActionListener(e -> {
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
        });

        addButton.addActionListener(e -> {
            // mở JFrame riêng để thêm currency
            AddCurrencyFrame addFrame = new AddCurrencyFrame(controller, this::loadCurrencies);
            addFrame.setVisible(true);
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CurrencyConverterView().setVisible(true));
    }
}
