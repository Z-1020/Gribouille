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
	
	public @FXML Controleur dessinControleur;
	@FXML
	public  Canvas canvas;
	@FXML
	public Pane pane;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		System.out.println("controleur dessin");
		canvas.widthProperty().bind(pane.widthProperty());
    	canvas.heightProperty().bind( pane.heightProperty());
	}
	public void setDessinControleur(Controleur controleur) {
		this.dessinControleur = controleur;
	}
}
