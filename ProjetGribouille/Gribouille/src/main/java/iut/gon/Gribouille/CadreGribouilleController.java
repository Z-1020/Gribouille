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
	    private ToggleGroup radiogroup1;

	    @FXML
	    private ToggleGroup menugroup;

	    @FXML
	    private ColorPicker colorPicker;

	    @FXML
	    private Rectangle rectangle;

	    @FXML
	    private Label labelX;

	    @FXML
	    private Label labelY;

	    @FXML
	    private Label labelEpaisseur;

	    @FXML
	    private Pane pane;

	    @FXML
	    private Canvas canvas;
	    private SimpleDoubleProperty hauteur;
	    private SimpleDoubleProperty largeur;

	    
	    public void initializable(URL url,ResourceBundle ressourceBundle) {
	    	canvas.widthProperty().bind(pane.widthProperty());
	    	canvas.heightProperty().bind( pane.heightProperty());
	    	pane.widthProperty().addListener(obs -> {
	    		canvas.setWidth(pane.getWidth());
	    		canvas.setHeight(pane.getHeight());
	    	}
	    	);
	    	pane.heightProperty().addListener(obs -> {
	    		canvas.setWidth(pane.getWidth());
	    		canvas.setHeight(pane.getHeight());
	    	});

	    }
	    
	}

