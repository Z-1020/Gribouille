package iut.gon.Gribouille;
import java.net.URL;

import java.util.ResourceBundle;

import iut.gon.Gribouille.modele.Dessin;
import iut.gon.Gribouille.modele.Figure;
import iut.gon.Gribouille.modele.Point;
import iut.gon.Gribouille.modele.Trace;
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
	    	canvas.widthProperty().bind(pane.widthProperty());
	    	canvas.heightProperty().bind( pane.heightProperty());
	    	
	    	canvas.heightProperty().addListener((obs, nouvelle, ancienne) ->{
	    		for(Figure figure: dessin.getFigures()) {
	    			for(Point point: figure.getPoints()) {
	    			canvas.getGraphicsContext2D().strokeLine(point.getX(), point.getY(), point.getX() , point.getY());
	    			}
	
	    		}
	    	});
	    	canvas.widthProperty().addListener((obs, nouvelle, ancienne) ->{
	    		for(Figure figure: dessin.getFigures()) {
	    			for(Point point: figure.getPoints()) {
	    			canvas.getGraphicsContext2D().strokeLine(point.getX(), point.getY(), point.getX(), point.getY());
	    			}
	
	    		}
	    	});
		}
		
		public void onMousePressed(MouseEvent event) {
    		prevX = event.getX();
    		prevY = event.getY();
    		Trace trace = new Trace(10, "black", prevX, prevY);
    		
		}
		
		public void onMouseDragged(MouseEvent event) {
			canvas.getGraphicsContext2D().strokeLine(prevX, prevY, event.getX(), event.getY());
    		prevX = event.getX();
    		prevY = event.getY();
    		Trace trace = new Trace(0, "black", event.getX(),  event.getY());
    		trace.addPoint(prevX, prevY);
    		dessin.addFigure(trace);
    		
		}
	    
	}

