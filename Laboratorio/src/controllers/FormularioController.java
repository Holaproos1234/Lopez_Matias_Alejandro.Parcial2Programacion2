package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.Domestico;
import models.Industrial;
import models.Laboratorio;
import models.Robot;

public class FormularioController {
    @FXML
    private TextField txtNumeroSerie;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtBateria;

    @FXML
    private TextField txtDatoExtra;

    @FXML
    private ChoiceBox<String> cbTipo;

    @FXML
    private Button btnAceptar;
    
    @FXML
    private Label lblDatoExtra;

    @FXML
    private Button btnCancelar;

    private Robot robot;
   
     private Laboratorio laboratorio;

    @FXML
    public void initialize() {
        
        cbTipo.getItems().addAll("Industrial", "Domestico");
        
        cbTipo.setValue("Domestico");
        this.laboratorio = new Laboratorio();
        btnAceptar.setOnAction(e -> aceptar());
        btnCancelar.setOnAction(e -> cancelar());
    }
    
    @FXML
    public void onTipoCambiado() {
        
        actualizarEtiquetaDatoExtra(cbTipo.getValue());
        
        
    }

private void actualizarEtiquetaDatoExtra(String tipo) {
    switch (tipo) {
        case "Domestico" -> lblDatoExtra.setText("Cantidad de tareas domesticas:");
        case "Industrial" -> lblDatoExtra.setText("Capacidad de carga (kg):");
        default -> lblDatoExtra.setText("Dato extra:");
    }
}

    public void setRobotOriginal(Robot r) {
        
        this.robot = r;
        
        this.txtNumeroSerie.setDisable(true); // lo bloquea
        if (r != null) 
        {
            txtNumeroSerie.setText(String.valueOf(r.getNumeroSerie()));
            txtNombre.setText(r.getNombre());
            txtBateria.setText(String.valueOf(r.getBateria()));

            if (r instanceof Domestico domestico) {
                cbTipo.setValue("Domestico");
                txtDatoExtra.setText(String.valueOf(domestico.getCantidadTareas()));
            } else if (r instanceof Industrial industrial) {
                cbTipo.setValue("Industrial");
                txtDatoExtra.setText(String.valueOf(industrial.getCapacidadCarga()));
            }
        }
    }

    @FXML
private void aceptar() {
    try {
        int numeroSerie = Integer.parseInt(txtNumeroSerie.getText());
        int bateria = Integer.parseInt(txtBateria.getText());
        String nombre = txtNombre.getText();
        String tipo = cbTipo.getValue();

        // Validaciones
        if (bateria < 0 || bateria > 100) {
            mostrarAlerta("Error de entrada", "Valor de batería inválido", "La batería debe estar entre 0 y 100");
            return;
        }

        if (numeroSerie <= 0) {
            mostrarAlerta("Error de entrada", "Número de serie inválido", "El número de serie debe ser positivo");
            return;
        }
        
        boolean existe = laboratorio.getRobots().stream()
        .anyMatch(r -> r.getNumeroSerie() == numeroSerie && r != robot);
            if (existe) {
        mostrarAlerta("Error de entrada", "Número de serie duplicado", "Ya existe un robot con este número de serie");
        return;
    }

        // Si pasa la validación
        if (robot != null) {
            // Modificación
            robot.setNombre(nombre);
            robot.setBateria(bateria);

            switch (tipo) {
                case "Domestico" -> ((Domestico) robot).setCantidadTareas(Integer.parseInt(txtDatoExtra.getText()));
                case "Industrial" -> ((Industrial) robot).setCapacidadCarga(Double.parseDouble(txtDatoExtra.getText()));
            }

        } else {
            // Alta de nuevo robot
            switch (tipo) {
                case "Domestico" -> robot = new Domestico(numeroSerie, nombre, bateria, Integer.parseInt(txtDatoExtra.getText()), tipo);
                case "Industrial" -> robot = new Industrial(numeroSerie, nombre, bateria, Double.parseDouble(txtDatoExtra.getText()), tipo);
            }
        }

        cerrar();

    } catch (NumberFormatException e) {
        mostrarAlerta("Error de entrada", "Formato inválido", "Batería, número de serie y dato extra deben ser números válidos");
    }
}   
private void mostrarAlerta(String titulo, String header, String contenido) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle(titulo);
    alert.setHeaderText(header);
    alert.setContentText(contenido);
    alert.showAndWait();
}

    @FXML
    private void cancelar() {
        this.robot = null;
        cerrar();
    }

    private void cerrar() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    public Robot getRobot() {
        return robot;
    }
    
}
