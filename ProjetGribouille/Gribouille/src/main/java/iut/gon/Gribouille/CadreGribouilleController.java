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

		private SimpleDoubleProperty prevX = new SimpleDoubleProperty();
		private SimpleDoubleProperty prevY = new SimpleDoubleProperty();
	
		
	    @FXML
	    private Pane pane;
	   
	    @FXML
	    private Label labelY;
	    @FXML
	    private Label labelX;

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
	    		for(int i =1; i< dessin.getFigures().size(); i++ ) {
	    				if(i+2<= dessin.getFigures().size()) {
	    				canvas.getGraphicsContext2D().strokeLine(dessin.getFigures().get(i).getPoints().get(0).getX(), dessin.getFigures().get(i).getPoints().get(1).getY(), dessin.getFigures().get(i+1).getPoints().get(0).getX() ,  dessin.getFigures().get(i+1).getPoints().get(1).getY());
	    				
	    	
	    			}
	    		}
	    	});
	    	canvas.widthProperty().addListener((obs, nouvelle, ancienne) ->{
	    		for(int i =1; i< dessin.getFigures().size(); i++ ) {
	    				if(i+2<= dessin.getFigures().size()) {
	    				canvas.getGraphicsContext2D().strokeLine(dessin.getFigures().get(i).getPoints().get(0).getX(), dessin.getFigures().get(i).getPoints().get(1).getY(), dessin.getFigures().get(i+1).getPoints().get(0).getX() ,  dessin.getFigures().get(i+1).getPoints().get(1).getY());
	    			}
	    			
	    			}
	    	});
	    	
	    	labelY.textProperty().bind(prevY.asString());
	    	labelX.textProperty().bind(prevY.asString());
		}
		
		public void onMousePressed(MouseEvent event) {
    		prevX.setValue(event.getX()); 
    		prevY.setValue(event.getY());
    		Trace trace = new Trace(10, "black", prevX.doubleValue(), prevY.doubleValue());
    		trace.addPoint(prevX.get(), prevY.get());
    		dessin.addFigure(trace);
    		
		}
		
		public void onMouseDragged(MouseEvent event) {
			
    		Point point = new Point(prevX.getValue(), prevY.getValue());
			Trace trace = new Trace(0, "black", prevX.getValue(),  prevY.getValue());
			canvas.getGraphicsContext2D().strokeLine(prevX.doubleValue(), prevY.doubleValue(), event.getX(), event.getY());
			System.out.println(prevY.doubleValue());
    		prevX.setValue(event.getX());
    		prevY.setValue(event.getY());
    		Point point2 = new Point(event.getX(), event.getY());
    		trace.addPoint(point);
    		trace.addPoint(point2);
    		dessin.addFigure(trace);
    		
    
    		
		}
	    
	}

