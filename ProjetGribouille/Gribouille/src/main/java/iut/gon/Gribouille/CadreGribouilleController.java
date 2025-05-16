package iut.gon.Gribouille;
import java.net.URL;

import java.util.ResourceBundle;

import iut.gon.Gribouille.modele.Dessin;
import javafx.beans.binding.DoubleExpression;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class CadreGribouilleController implements Initializable {

		private double prevX;
		private double prevY;
	
		
	    @FXML
	    private Pane pane;

	    @FXML
	    private Canvas canvas;
	    
	     private Dessin dessin;
	    
	    public CadreGribouilleController(Dessin dessin) {
	    	this.dessin = dessin;
	    }

		@Override
		public void initialize(URL location, ResourceBundle resources) {
			System.out.println("controlleur");
	    	canvas.widthProperty().bind(pane.widthProperty());
	    	canvas.heightProperty().bind( pane.heightProperty());			
		}
		
		public void onMousePressed(MouseEvent event) {
    		prevX = event.getX();
    		prevY = event.getY();
		}
		
		public void onMouseDragged(MouseEvent event) {
			canvas.getGraphicsContext2D().strokeLine(prevX, prevY, event.getX(), event.getY());
    		prevX = event.getX();
    		prevY = event.getY();
		}
	    
	}

