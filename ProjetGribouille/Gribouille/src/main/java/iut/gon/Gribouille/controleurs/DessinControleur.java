package iut.gon.Gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.Gribouille.modele.Dessin;
import iut.gon.Gribouille.modele.Point;
import iut.gon.Gribouille.modele.Trace;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

public class DessinControleur implements Initializable{
	
	public Controleur dessinControleur = new Controleur();
	@FXML
	public  Canvas canvas;
	@FXML
	public Pane pane;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
	}
	public void setDessinControleur(Controleur controleur) {
		this.dessinControleur = controleur;
	}
}
