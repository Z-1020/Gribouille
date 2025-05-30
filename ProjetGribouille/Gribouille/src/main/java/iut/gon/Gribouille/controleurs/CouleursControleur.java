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
	
	public Controleur couleursControleur = new Controleur();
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
		
	}
	
	public void setCouleursControleur(Controleur controleur) {
		this.couleursControleur = controleur;
	}
	
}
