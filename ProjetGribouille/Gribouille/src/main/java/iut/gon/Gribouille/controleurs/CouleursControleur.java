package iut.gon.Gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

public class CouleursControleur implements Initializable{
	
	public Controleur controleur;
	@FXML
	public VBox couleur;
	@FXML
	public ColorPicker colorPicker;
	@FXML
	public  Rectangle rectangle;
	@FXML
	public  TilePane tilePane;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		System.out.println("controleur couleur");
		controleur = new Controleur();
	}
	
	public void setCouleursControleur(Controleur controleur) {
		this.controleur = controleur;
	}
	
}
