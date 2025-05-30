package iut.gon.Gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class StatutControleur implements Initializable{
	
	public Controleur statutControleur = new Controleur();
	
	@FXML
	public GridPane statut;
	@FXML
	public Label labelX;
	@FXML
	public Label labelY;
	@FXML
	public Label labelEpaisseur;
	@FXML
	public Label outil;
	@FXML
	public Label couleur;
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}
	public void setStatutControleur(Controleur controleur) {
		this.statutControleur = controleur;
	}

}
