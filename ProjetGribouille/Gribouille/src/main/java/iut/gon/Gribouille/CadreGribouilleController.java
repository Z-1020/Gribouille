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
	    	System.out.println(dessin.getFigures());
	    	canvas.heightProperty().addListener((obs, nouvelle, ancienne) ->{
	    		for(int i =0; i< dessin.getFigures().size(); i++ ) {
	    			for(int j=0; j<dessin.getFigures().get(i).getPoints().size(); j++) {
	    				if(j+2 <=dessin.getFigures().get(i).getPoints().size() && i+2<= dessin.getFigures().size())
	    				canvas.getGraphicsContext2D().strokeLine(dessin.getFigures().get(i).getPoints().get(0).getX(), dessin.getFigures().get(i).getPoints().get(0).getY(), dessin.getFigures().get(i+2).getPoints().get(1).getX() ,  dessin.getFigures().get(i+2).getPoints().get(1).getY());
	    				System.out.println(dessin.getFigures().get(i).getPoints().get(0));
	    	    		System.out.println(dessin.getFigures().get(i).getPoints().get(1)+"2");
	    	    		System.out.println(dessin.getFigures().get(i).getPoints());
	    			}
	    			}
	    	});
	    	canvas.widthProperty().addListener((obs, nouvelle, ancienne) ->{
	    		for(int i =1; i< dessin.getFigures().size(); i++ ) {
	    			for(int j=0; j<dessin.getFigures().get(i).getPoints().size(); j++) {
	    				if(j+2 <=dessin.getFigures().get(i).getPoints().size() && i+2<= dessin.getFigures().size())
	    				canvas.getGraphicsContext2D().strokeLine(dessin.getFigures().get(i).getPoints().get(0).getX(), dessin.getFigures().get(i).getPoints().get(0).getY(), dessin.getFigures().get(i+2).getPoints().get(1).getX() ,  dessin.getFigures().get(i+2).getPoints().get(1).getY());
	    				System.out.println(dessin.getFigures().get(0).getPoints().get(0));
	    	    		System.out.println(dessin.getFigures().get(2).getPoints().get(1)+"2");
	    	    		System.out.println(dessin.getFigures().get(i).getPoints());
	    			}
	    			}
	    	});
		}
		
		public void onMousePressed(MouseEvent event) {
    		prevX = event.getX();
    		prevY = event.getY();
    		Trace trace = new Trace(10, "black", prevX, prevY);
    		trace.addPoint(prevX, prevY);
    		dessin.addFigure(trace);
    		
		}
		
		public void onMouseDragged(MouseEvent event) {
    		Point point = new Point(prevX, prevY);
			Trace trace = new Trace(0, "black", prevX,  prevY);
			canvas.getGraphicsContext2D().strokeLine(prevX, prevY, event.getX(), event.getY());
    		prevX = event.getX();
    		prevY = event.getY();
    		Point point2 = new Point(event.getX(), event.getY());
    		System.out.println(point.getX() + " " +point.getY() );
    		System.out.println(point2.getX() + " " +point2.getY() );
    		trace.addPoint(point);
    		trace.addPoint(point2);
    		dessin.addFigure(trace);
    		
    
    		
		}
	    
	}

