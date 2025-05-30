package iut.gon.Gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.Gribouille.modele.Dessin;
import iut.gon.Gribouille.modele.Figure;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.paint.Color;

public class Controleur implements Initializable {
	
	public final Dessin dessin = new Dessin();
	public  Figure figure;
	public final  SimpleDoubleProperty precX = new SimpleDoubleProperty();
	public final  SimpleDoubleProperty precY = new SimpleDoubleProperty();
	
	public @FXML MenusControleur menusControleur;
	public @FXML DessinControleur dessinControleur;
	public @FXML StatutControleur statutControleur;
	public @FXML CouleursControleur couleursControleur;
	
	public final SimpleObjectProperty<Color> couleur = new SimpleObjectProperty<Color>(Color.BLACK);
	public final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		menusControleur.setMenusControleur(this);
		dessinControleur.setDessinControleur(this);
		statutControleur.setStatutControleur(this);
		couleursControleur.setCouleursControleur(this);
		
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

}
