import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        ShelterManager manager = new ShelterManager();
        manager.addAnimal(new Dog("A01", "Max", 3, "Healthy", true, "Large"));
        manager.addAnimal(new Cat("A02", "Mimi", 1, "Healthy", false, true));

        ManageTab tab1Content = new ManageTab(manager);
        AdoptionTab tab2Content = new AdoptionTab(manager);
        SummaryTab tab3Content = new SummaryTab(manager);

        Tab tab1 = new Tab("1. Animal Management", tab1Content);
        tab1.setClosable(false);

        Tab tab2 = new Tab("2. Search & Adoption", tab2Content);
        tab2.setClosable(false);

        Tab tab3 = new Tab("3. Summary & Records", tab3Content);
        tab3.setClosable(false);

        TabPane tabPane = new TabPane(tab1, tab2, tab3);
        tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
            if (newTab == tab1) {
                tab1Content.refreshList();
            } else if (newTab == tab2) {
                tab2Content.refreshList();
            } else if (newTab == tab3) {
                tab3Content.updateSummary();
            }
        });

        Scene scene = new Scene(tabPane, 680, 620);
        stage.setTitle("Community Stray Pet Rescue & Adoption System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
