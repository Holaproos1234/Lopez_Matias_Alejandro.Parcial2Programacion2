package controllers;

import Exceptions.RobotDuplicadoException;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.Domestico;
import models.Industrial;
import models.Laboratorio;
import models.Robot;
import models.SerializableCSV;
import utils.ServicioCSV;
import utils.ServicioJSON;

public class PrincipalController implements Initializable{
    @FXML
    private Button btnAgregar;

    @FXML
    private Button btnModificar;

    @FXML
    private Button btnEliminar;
    
    @FXML
    private Button btnMantenimiento;
    
    

    @FXML
    private ListView<Robot> listViewRobots;

    private Laboratorio laboratorio;
    
    private ServicioCSV<SerializableCSV> servicio;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.laboratorio = new Laboratorio();
        this.servicio = new ServicioCSV<>(); 
        this.cargarDatosJSON();
        refrescarLista();
    }

    @FXML
    private void agregarRobot(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
            Parent root = loader.load();

            FormularioController controller = loader.getController();

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Agregar Robot");
            stage.setScene(new Scene(root));
            
            stage.showAndWait();

            Robot nuevo = controller.getRobot();
            
            if (nuevo != null) {
                if (!laboratorio.getRobots().contains(nuevo)) {
                    laboratorio.agregarRobot(nuevo);
                    this.guardarDatos();
                    refrescarLista();
                }
         
            }

        } catch (IOException | RobotDuplicadoException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void modificarRobot(ActionEvent event) {
        Robot seleccionado = listViewRobots.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
                Parent root = loader.load();

                FormularioController controller = loader.getController();
                //primero lo mandamos
                controller.setRobotOriginal(seleccionado);

                Stage stage = new Stage();
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.setTitle("Modificar Robot");
                stage.setScene(new Scene(root));
                stage.showAndWait();
                
                //aca lo traemos
                Robot resultado= controller.getRobot();
                System.out.println(resultado);
                if(resultado!=null)
                {


                    if(!this.laboratorio.getRobots().contains(resultado)){
                    this.laboratorio.getRobots().add(resultado);
                    }
                    this.guardarDatos();
                    refrescarLista();
                }
                
    

            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    
    @FXML
    private void eliminarRobot(ActionEvent a){
            Robot robot = this.listViewRobots.getSelectionModel().getSelectedItem();
        
           if(robot != null){
               
               Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
               alerta.setTitle("Confirmar eliminacion");
               alerta.setHeaderText("Estas seguro que quiere eliminar al robot?");
               alerta.setContentText(robot.toString());
               
               
               Optional<ButtonType> resultado= alerta.showAndWait();
               
               if(resultado.isPresent() && resultado.get()== ButtonType.OK){
                this.laboratorio.eliminarRobot(robot);
                this.guardarDatos();
                refrescarLista();
               } 
        }
        
    }
    
    public void guardarDatos() {

        ServicioJSON<Robot> servicioJSON = new ServicioJSON<>();
        servicioJSON.guardar("robots.json", laboratorio.getRobots());
        
                List<SerializableCSV> datos = new ArrayList<>();
        
        for (Robot r : laboratorio.getRobots()) {
            if (r.getBateria() < 20){
            if (r instanceof SerializableCSV s) {
                datos.add(s);
            }
            }
        }

        try {
            servicio.guardar("robots.csv", datos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    

  
 public void cargarDatosJSON() {
    List<Robot> robots = new ArrayList<>();
    Gson gson = new Gson();
    
    try (Reader reader = new FileReader("robots.json")) {
        JsonArray array = JsonParser.parseReader(reader).getAsJsonArray();

        for (JsonElement elem : array) {
            if (!elem.isJsonObject()) continue;

            JsonObject obj = elem.getAsJsonObject();
            JsonElement tipoElem = obj.get("tipo");
            if (tipoElem == null) continue;

            String tipo = tipoElem.getAsString();
            Robot r = null;

            switch (tipo) {
                case "Domestico":
                    r = gson.fromJson(obj, Domestico.class);
                    break;
                case "Industrial":
                    r = gson.fromJson(obj, Industrial.class);
                    break;
                default:
                    System.out.println("Tipo desconocido: " + tipo);
            }

            if (r != null) robots.add(r);
        }

    } catch (Exception e) {   // <- cambiar IOException por Exception
        System.out.println(e.getMessage());
    }

    laboratorio.getRobots().clear();
    laboratorio.getRobots().addAll(robots);
    refrescarLista();
 }


@FXML
    private void mantenimiento(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/mantenimiento.fxml"));
            Parent root = loader.load();

            FormularioController controller = loader.getController();

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Mantenimiento");
            stage.setScene(new Scene(root));
            
            stage.showAndWait();

            

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private void refrescarLista() {
        listViewRobots.getItems().clear();
        listViewRobots.getItems().addAll(laboratorio.getRobots());
    }
    
}
