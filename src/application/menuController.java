package application;

import java.awt.geom.Rectangle2D;
import java.io.IOException;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

public class menuController {
	
	private Stage stage;
	private Scene scene;
	private Parent root;
	
	public void enterAddCredits(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("credit.fxml"));
		stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		scene = new Scene(root);
		stage.setScene(scene);
		stage.show();
	}
	
}
