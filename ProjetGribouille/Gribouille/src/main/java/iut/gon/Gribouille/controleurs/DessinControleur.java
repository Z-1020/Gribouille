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
	
	public Controleur controleur;
	
	@FXML
	public  Canvas canvas;
	
	@FXML
	public Pane pane;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		setDessinControleur(controleur);
		System.out.println("controleur dessin");
		System.out.println(canvas.getHeight());
		canvas.widthProperty().bind(pane.widthProperty());
    	canvas.heightProperty().bind( pane.heightProperty());
	}
	public void setDessinControleur(Controleur controleur) {
		this.controleur = controleur;
	}
	
	public void efface() {
		canvas.addEventHandler(MouseEvent.MOUSE_CLICKED, event ->{
			canvas.getGraphicsContext2D().clearRect(event.getX(), event.getY(),event.getX(),event.getY());
		});
	}
	
	public void trace(int x1, int y1, int x2, int y2 ) {
		canvas.getGraphicsContext2D().strokeLine(x1, y1, x2, y2);
	}
	
	public void onMousePress(MouseEvent event) {
		controleur.onMousePress(event);
	}
	
	public void onMouseMove() {
		
	}
	
	public void onMouseDrag(MouseEvent event) {
	}
}
