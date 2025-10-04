package controller;

import dao.CurrencyDao;
import entity.Currency;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import view.AddCurrencyWindow;

public class MainController {

    // Bind ListView trong FXML
    public ListView<String> currencyListView;

    private CurrencyDao currencyDao = new CurrencyDao();

    // Hàm này sẽ tự động chạy sau khi FXML load xong
    public void initialize() {
        updateCurrencyList();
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
