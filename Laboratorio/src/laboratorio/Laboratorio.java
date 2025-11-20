package laboratorio;

import controllers.PrincipalController;
import javafx.fxml.FXMLLoader;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Laboratorio extends Application{
    
    @Override
    public void start(Stage stage) throws Exception {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/principal.fxml"));
    
    Parent root = loader.load(); // primero carga el FXML
    PrincipalController controller = loader.getController(); // después obtiene el controlador
    
    
    
    
    stage.setScene(new Scene(root));
    
    stage.setTitle("Gestor de Robots - Laboratorio Tecnologico");
    
    // evento al cerrar stage
    stage.setOnCloseRequest(e -> controller.guardarDatos());

    stage.show();
    
    
    }

    public static void main(String[] args) {
        launch(args);
    }

}
