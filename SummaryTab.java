import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.geometry.*;
import java.util.ArrayList;

public class SummaryTab extends VBox{
	private ShelterManager manager;

			private Label totalLabel=new Label("Total Animals:0");
			private Label availableLabel=new Label("Available:0");
			private Label adoptedLabel=new Label("Adopted:0");
			private Label vaccinatedLabel=new Label("Vaccinated:0");
			private ListView<AdoptionRecord> recordListView=new ListView<>();
			
			public SummaryTab(ShelterManager manager){
				this.manager=manager;
				this.setPadding(new Insets(15));
				this.setSpacing(10);
				
				Button refreshBtn=new Button("Refresh Summary");
				refreshBtn.setOnAction(e->{
					updateSummary();
				});
				this.getChildren().addAll(
					new Label("===Shelter Summary==="),
					totalLabel,
					availableLabel,
					adoptedLabel,
					vaccinatedLabel,
					refreshBtn,
					new Label("Adoption History:"),
					recordListView
				);
				updateSummary();
			}
		public void updateSummary(){
			int total=manager.getTotalAnimals();
			int available=manager.getAvailableCount();
			int adopted=manager.getAdoptedCount();
			int vaccinated=manager.getVaccinatedCount();
			
			totalLabel.setText("Total Animals: "+total);
			availableLabel.setText("Available: "+available);
			adoptedLabel.setText("Adopted: "+adopted);
			vaccinatedLabel.setText("Vaccinated: "+vaccinated);
			
			recordListView.getItems().clear();
			ArrayList<AdoptionRecord>records=manager.getAllRecords();
			for(int i=0;i<records.size();i++){
				recordListView.getItems().add(records.get(i));
			}
		}
}
