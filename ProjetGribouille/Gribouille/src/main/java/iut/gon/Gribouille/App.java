package iut.gon.Gribouille;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {
	private double prevX;
	private double prevY;
    private static Scene scene;
    private Canvas dessin;
    private Pane pane;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("CadreGribouille"), 640, 480);
        extraitIDs(scene);
        recupererXetY();
        dessiner();
        desinerFormeGeometrique();
        stage.setScene(scene);
        stage.show();
        stage.setOnCloseRequest( event-> {
        	Dialogues d = new Dialogues();
        	if (d.confirmation() == false) {
        		event.consume();
        	}
        });
        
    }
    
    
    public void recupererXetY() {
    	dessin.addEventHandler(MouseEvent.MOUSE_PRESSED , event ->{
    		prevX = event.getX();
    		prevY = event.getY();
    	});
    	
    }
    
    public void dessiner() {
    	dessin.addEventHandler(MouseEvent.MOUSE_DRAGGED , event ->{
    		dessin.getGraphicsContext2D().strokeLine(prevX, prevY, event.getX(), event.getY());
    		prevX = event.getX();
    		prevY = event.getY();
		});
    }
    
    public void desinerFormeGeometrique() {
    	pane.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> {
    			if(event.getButton() == MouseButton.SECONDARY) {
    			prevX = event.getX();
    	    	prevY = event.getY();
    			Circle cercle = new Circle(prevX, prevY, 5);
    			pane.getChildren().add(cercle);
    			event.consume();
    			cercle.setMouseTransparent(true);
    		}
    	});
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
    public void extraitIDs(Scene scene) {
    	dessin = (Canvas) scene.lookup("Canvas");
    	 pane = (Pane) dessin.getParent();
    }
    
    public static void main(String[] args) {
        launch();
    }

}