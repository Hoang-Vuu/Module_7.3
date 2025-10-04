package controller;

import dao.CurrencyDao;
import entity.Currency;

import javax.swing.*;
import java.util.List;

public class CurrencyController {

    private CurrencyDao currencyDao;

    public CurrencyController() {
        this.currencyDao = new CurrencyDao();
    }

    public double convert(String from, String to, double amount) {
        try {
            double rateFrom = currencyDao.getRateByAbbreviation(from);
            double rateTo = currencyDao.getRateByAbbreviation(to);
            return amount * (rateTo / rateFrom);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Error accessing database: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            return 0;
        }
    }

    public List<Currency> getAllCurrencies() {
        try {
            return currencyDao.getAllCurrencies();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Cannot retrieve currencies: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    // Cập nhật danh sách tiền tệ trong ListView
    public void updateCurrencyList() {
        try {
            var currencies = currencyDao.getAllCurrencies();
            if (currencies == null) throw new Exception("Cannot fetch data from DB");

            ObservableList<String> list = FXCollections.observableArrayList();
            for (Currency c : currencies) {
                // Dùng đúng getter từ Currency entity
                list.add(c.getName() + " (" + c.getAbbreviation() + "): " + c.getRateToUsd());
            }
            currencyListView.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Database Error");
            alert.setHeaderText(null);
            alert.setContentText("Cannot retrieve currencies from the database!");
            alert.showAndWait();
        }
    }

    // Xử lý nút "Add Currency"
    public void handleAddCurrencyButton() {
        AddCurrencyWindow addWindow = new AddCurrencyWindow();
        // showAndWait sẽ đợi user thêm xong rồi mới refresh danh sách
        addWindow.display(this);
    }
}
