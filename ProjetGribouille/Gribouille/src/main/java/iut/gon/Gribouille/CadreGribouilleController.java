package iut.gon.Gribouille;
import java.net.URL;

import java.util.ResourceBundle;

import javafx.beans.binding.DoubleExpression;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class CadreGribouilleController {



	    @FXML
	    private Pane pane;

	    @FXML
	    private Canvas canvas;

	    
	    public void initializable(URL url,ResourceBundle ressourceBundle) {
	    	canvas.widthProperty().bind(pane.widthProperty());
	    	canvas.heightProperty().bind( pane.heightProperty());
	    

	    }
	    
	}

