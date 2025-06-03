package iut.gon.Gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.Gribouille.Dialogues;
import iut.gon.Gribouille.modele.Dessin;
import iut.gon.Gribouille.modele.Figure;
import iut.gon.Gribouille.modele.Point;
import iut.gon.Gribouille.modele.Trace;
import javafx.application.Platform;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Controleur implements Initializable {
	public final Dessin dessin = new Dessin();
	public  Figure figure;
	public final  SimpleDoubleProperty precX;
	public final  SimpleDoubleProperty precY;
	
	public @FXML MenusControleur menusControleur = new MenusControleur();
	public @FXML DessinControleur dessinControleur = new DessinControleur();
	public @FXML StatutControleur statutControleur = new StatutControleur();
	public @FXML CouleursControleur couleursControleur = new CouleursControleur();
	
	public final SimpleObjectProperty<Color> couleur = new SimpleObjectProperty<Color>(Color.BLACK);
	public final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);

   
    @FXML
    private Label labelY;
    @FXML
    private Label labelX;
    @FXML
    public Canvas canvas;
	
    public Controleur() {
		this.precX = new SimpleDoubleProperty(1);
		this.precY = new SimpleDoubleProperty(1);
		System.out.println(precX);
	}
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		System.out.println("controleur");
	/*	Controleur controleur = new Controleur();
		menusControleur.setMenusControleur(controleur);
		dessinControleur.setDessinControleur(controleur);
		statutControleur.setStatutControleur(controleur);
		couleursControleur.setCouleursControleur(controleur);*/
		
	}


	public Dessin getDessin() {
		return dessin;
	}

	public Figure getFigure() {
		return figure;
	}


	public void setFigure(Figure figure) {
		this.figure = figure;
	}
	public SimpleObjectProperty<Color> getCouleur() {
		return couleur;
	}


	public SimpleIntegerProperty getEpaisseur() {
		return epaisseur;
	}
	
	public void onQuitter(Stage stage) {
		stage.setOnCloseRequest( event-> {
        	Dialogues d = new Dialogues();
        	if (d.confirmation() == true) {
        		Platform.exit();
        	}
        	else {
        		event.consume();
        	}
        	
	});
    }
	
	public void onMousePress(MouseEvent event ) {
		precX.set(event.getX());
		precY.set(event.getY());
		
	}
	
	public void onMouseDrag() {
	
	}
	
	public void onMouseMove() {
		
	}

}
