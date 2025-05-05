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
    	
    	FXMLLoader loader = new FXMLLoader(CadreGribouilleController.class.getResource("CadreGribouille.fxml"));
        scene = new Scene(loader.load());
        extraitIDs(scene);
        recupererXetY();
        dessiner();
        stage.setScene(scene);
        CadreGribouilleController cgc = loader.getController();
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

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
    public void extraitIDs(Scene scene) {
    	dessin = (Canvas) scene.lookup("Canvas");
    	
    	
    }
    
    public static void main(String[] args) {
        launch();
    }

}