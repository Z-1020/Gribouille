module iut.gon.Gribouille {
    requires javafx.controls;
    requires javafx.fxml;
	requires javafx.graphics;

    opens iut.gon.Gribouille to javafx.fxml;
    exports iut.gon.Gribouille;
}
