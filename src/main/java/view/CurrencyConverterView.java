package view;

import controller.MainController;
import dao.CurrencyDao;
import entity.Currency;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AddCurrencyWindow {

    private CurrencyDao currencyDao = new CurrencyDao();

    public void display(MainController mainController) {
        Stage newStage = new Stage();
        newStage.setTitle("Add New Currency");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setVgap(5);
        grid.setHgap(5);

        TextField nameField = new TextField();
        TextField abbrField = new TextField();
        TextField rateField = new TextField();

        Button addButton = new Button("Add");
        addButton.setOnAction(e -> {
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
