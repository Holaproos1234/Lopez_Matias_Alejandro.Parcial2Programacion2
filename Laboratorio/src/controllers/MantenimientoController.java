package controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import models.Domestico;
import models.Industrial;
import models.Laboratorio;
import models.Robot;
import models.SerializableCSV;
import utils.ServicioCSV;

/**
 * FXML Controller class
 *
 * @author Tute
 */
public class MantenimientoController implements Initializable {
    @FXML
    private Button btnVolver;
    
    
    
    @FXML
    private ListView<Robot> listViewRobots;

    private Laboratorio laboratorio;
    
    private ServicioCSV<SerializableCSV> servicio;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.laboratorio = new Laboratorio();
        this.servicio = new ServicioCSV<>(); 
        this.cargarDatosMenor20();
        refrescarLista();
    }
    
    public void cargarDatosMenor20() {
    List<Robot> robots = new ArrayList<>();

    try {
        for (String linea : servicio.cargar("robots.csv")) {
            if (linea == null || linea.isEmpty()) continue;

            String[] partes = linea.split(";");
            String tipo = partes[0];
            
            Robot r = null;
            switch (tipo) {
                case "Domestico":
                    r = new Domestico().fromCSV(linea);
                    break;
                case "Industrial":
                    r = new Industrial().fromCSV(linea);
                    break;
                default:
                    System.out.println("Tipo desconocido: " + tipo);
            }

            if (r != null) robots.add(r);
        }

        laboratorio = new Laboratorio();
        laboratorio.getRobots().addAll(robots);
        refrescarLista();

    } catch (IOException e) {
        e.printStackTrace();
    }
    
    
    
}
    
    private void refrescarLista() {
        listViewRobots.getItems().clear();
        listViewRobots.getItems().addAll(laboratorio.getRobots());
    }
    
    private void cerrar() {
        Stage stage = (Stage) btnVolver.getScene().getWindow();
        stage.close();
    }
}
