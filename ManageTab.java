import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import java.util.ArrayList;

public class ManageTab extends VBox {
    private ShelterManager manager;
    private ListView<RescueAnimal> animalList = new ListView<>();

    public ManageTab(ShelterManager manager) {
        this.manager = manager;
        this.setSpacing(10);
        this.setPadding(new Insets(15));

        RadioButton rbCat = new RadioButton("Cat");
        RadioButton rbDog = new RadioButton("Dog");
        ToggleGroup animalGp = new ToggleGroup();
        rbCat.setToggleGroup(animalGp);
        rbDog.setToggleGroup(animalGp);

        TextField idField = new TextField();
        TextField nameField = new TextField();
        TextField ageField = new TextField();
        TextField healthStatusField = new TextField();

        RadioButton vaccinatedYes = new RadioButton("Yes");
        RadioButton vaccinatedNo = new RadioButton("No");
        ToggleGroup vaccinationGp = new ToggleGroup();
        vaccinatedYes.setToggleGroup(vaccinationGp);
        vaccinatedNo.setToggleGroup(vaccinationGp);

        RadioButton indoorYes = new RadioButton("Yes");
        RadioButton indoorNo = new RadioButton("No");
        ToggleGroup indoorGp = new ToggleGroup();
        indoorYes.setToggleGroup(indoorGp);
        indoorNo.setToggleGroup(indoorGp);

        ComboBox<String> cbSize = new ComboBox<>();
        cbSize.getItems().addAll("Small", "Medium", "Large");

        Label successHint = new Label("");
        successHint.setTextFill(Color.GREEN);
        Label failHint = new Label("");
        failHint.setTextFill(Color.RED);

        animalList.setPrefHeight(150);

        Button btAdd = new Button("Add Animal");
        btAdd.setOnAction(e -> {
            successHint.setText("");
            failHint.setText("");

            if (animalGp.getSelectedToggle() == null) {
                failHint.setText("Please select an animal.");
                return;
            }

            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String health = healthStatusField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || ageField.getText().trim().isEmpty() || health.isEmpty()) {
                failHint.setText("Please fill in all fields.");
                return;
            }

            if (vaccinationGp.getSelectedToggle() == null) {
                failHint.setText("Please select vaccination status.");
                return;
            }

            try {
                int age = Integer.parseInt(ageField.getText().trim());
                if (age < 0) {
                    failHint.setText("Age cannot be negative.");
                    return;
                }

                boolean vaccinated = vaccinatedYes.isSelected();
                RescueAnimal animal;

                if (rbDog.isSelected()) {
                    if (cbSize.getValue() == null) {
                        failHint.setText("Please select dog size.");
                        return;
                    }
                    animal = new Dog(id, name, age, health, vaccinated, cbSize.getValue());
                } else {
                    if (indoorGp.getSelectedToggle() == null) {
                        failHint.setText("Please select indoor status.");
                        return;
                    }
                    animal = new Cat(id, name, age, health, vaccinated, indoorYes.isSelected());
                }

                manager.addAnimal(animal);
                refreshList();
                successHint.setText("Animal added successfully.");

                idField.clear();
                nameField.clear();
                ageField.clear();
                healthStatusField.clear();

            } catch (NumberFormatException ex) {
                failHint.setText("Age must be a number.");
            }
        });

        Button btVaccinationStatus = new Button("Toggle Vaccination Status");
        btVaccinationStatus.setOnAction(e -> {
            successHint.setText("");
            failHint.setText("");
            RescueAnimal selected = animalList.getSelectionModel().getSelectedItem();

            if (selected == null) {
                failHint.setText("Please select an animal.");
                return;
            }

            selected.setVaccinated(!selected.getVaccinated());
            refreshList();
            successHint.setText("Vaccination status updated.");
        });

        GridPane pane = new GridPane();
        pane.setHgap(15);
        pane.setVgap(8);

        pane.add(new Label("Animal Type:"), 0, 0);
        pane.add(new HBox(10, rbCat, rbDog), 1, 0);

        pane.add(new Label("Enter Animal ID:"), 0, 1);
        pane.add(idField, 1, 1);

        pane.add(new Label("Enter Animal Name:"), 0, 2);
        pane.add(nameField, 1, 2);

        pane.add(new Label("Enter Animal Age:"), 0, 3);
        pane.add(ageField, 1, 3);

        pane.add(new Label("Health Status (Healthy/Injured):"), 0, 4);
        pane.add(healthStatusField, 1, 4);

        pane.add(new Label("Is animal vaccinated?"), 0, 5);
        pane.add(new HBox(10, vaccinatedYes, vaccinatedNo), 1, 5);

        pane.add(new Label("Is the cat indoor?"), 0, 6);
        pane.add(new HBox(10, indoorYes, indoorNo), 1, 6);

        pane.add(new Label("Choose dog size:"), 0, 7);
        pane.add(cbSize, 1, 7);

        HBox buttons = new HBox(10, btAdd, btVaccinationStatus);
        this.getChildren().addAll(
            pane,
            buttons,
            successHint,
            failHint,
            new Label("Animal list:"),
            animalList
        );

        refreshList();
    }

    public void refreshList() {
        animalList.getItems().clear();
        ArrayList<RescueAnimal> list = manager.getAllAnimals();
        for (int i = 0; i < list.size(); i++) {
            animalList.getItems().add(list.get(i));
        }
    }
}
