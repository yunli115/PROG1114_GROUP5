import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.geometry.*;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import java.util.ArrayList;
 
public class AdoptionTab extends VBox {
    private ShelterManager manager;
    
    private TextField searchField = new TextField();
    private CheckBox availableCheck = new CheckBox("Show Available Only");
    private ListView<RescueAnimal> animalListView = new ListView<>();

    private TextField adopterNameField = new TextField();
    private ComboBox<String> envBox = new ComboBox<>();
    private Label statusLabel = new Label("Status: Ready");

    public AdoptionTab(ShelterManager manager) {
        this.manager = manager;
        this.setPadding(new Insets(15));
        this.setSpacing(10);

        envBox.getItems().addAll("Apartment", "Landed House");
        envBox.setValue("Apartment");

        searchField.setPromptText("Search by pet name...");
        Button searchBtn = new Button("Search / Refresh");
        searchBtn.setOnAction(e -> {
            refreshList();
        });
        HBox searchBar = new HBox(10, searchField, availableCheck, searchBtn);

        adopterNameField.setPromptText("Enter Adopter Name");
        Button checkBtn = new Button("Check Suitability");
        Button adoptBtn = new Button("Confirm Adoption");

        checkBtn.setOnAction(e -> {
            RescueAnimal selected = animalListView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Error: Please select a pet from the list first!");
                return;
            }
            String env = envBox.getValue();
            String advice = selected.checkSuitability(env);

            if (advice.contains("Warning") || advice.contains("Reminder")) {
                statusLabel.setTextFill(Color.RED);
            } else {
                statusLabel.setTextFill(Color.GREEN);
            }
            statusLabel.setText("Suitability Check: " + advice);
        });

        adoptBtn.setOnAction(e -> {
            RescueAnimal selected = animalListView.getSelectionModel().getSelectedItem();
            String adopterName = adopterNameField.getText().trim();
            String env = envBox.getValue();

            if (selected == null) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Error: Please select a pet first!");
                return;
            }
            if (adopterName.isEmpty()) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Error: Please enter the adopter's name!");
                return;
            }

            AdoptionRecord record = manager.processAdoption(selected, adopterName, env);
            if (record == null) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Error: This pet is already adopted!");
            } else {
                statusLabel.setTextFill(Color.GREEN);
                statusLabel.setText("Success! " + record.toString());
                adopterNameField.clear(); 
                refreshList(); 
            }
        });

        HBox actionButtons = new HBox(10, checkBtn, adoptBtn);

        this.getChildren().addAll(
            new Label("=== Pet Directory & Adoption ==="),
            searchBar,
            animalListView,
            new Label("Adopter Name:"),
            adopterNameField,
            new Label("Living Environment:"),
            envBox,
            actionButtons,
            statusLabel
        );

        refreshList();
    }
    public void refreshList() {
        String keyword = searchField.getText();
        boolean onlyAvail = availableCheck.isSelected();

        animalListView.getItems().clear();
        ArrayList<RescueAnimal> list = manager.searchAnimals(keyword, onlyAvail);
        for (int i = 0; i < list.size(); i++) {
            animalListView.getItems().add(list.get(i));
        }
    }
}
