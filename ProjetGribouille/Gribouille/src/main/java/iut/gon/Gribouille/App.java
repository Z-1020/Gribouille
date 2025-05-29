package iut.gon.Gribouille;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

import iut.gon.Gribouille.modele.Dessin;

/**
 * JavaFX App
 */
public class App extends Application {
	private double prevX;
	private double prevY;
    private static Scene scene;
    private Canvas canvas;
    private Pane pane;

    @Override
    public void start(Stage stage) throws IOException {
    	
    	Dessin dessin = new Dessin();
    	FXMLLoader loader = new FXMLLoader(CadreGribouilleController.class.getResource("CadreGribouille.fxml"));
    	CadreGribouilleController cgc = new CadreGribouilleController(dessin);
    	loader.setController(cgc);
        scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.titleProperty().bind(dessin.nomDuFichierProperty());
        stage.show();
        stage.setOnCloseRequest( event-> {
        	Dialogues d = new Dialogues();
        	if (d.confirmation() == false) {
        		event.consume();
        	}
        });
        
    }
    
    
    public void recupererXetY() {
    	canvas.addEventHandler(MouseEvent.MOUSE_PRESSED , event ->{
    		prevX = event.getX();
    		prevY = event.getY();
    	});
    	
    }
    
    public void dessiner() {
    	canvas.addEventHandler(MouseEvent.MOUSE_DRAGGED , event ->{
    		canvas.getGraphicsContext2D().strokeLine(prevX, prevY, event.getX(), event.getY());
    		prevX = event.getX();
    		prevY = event.getY();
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
    	canvas = (Canvas) scene.lookup("Canvas");
    	
    	
    }
    
    public static void main(String[] args) {
        launch();
    }

}