package models;

public class Industrial extends Robot implements SerializableCSV {
    private double capacidadCarga;

    public Industrial(int numeroSerie, String nombre, int bateria, double capacidadCarga, String tipo) {
        super(numeroSerie, nombre, bateria);
        this.capacidadCarga = capacidadCarga;
        this.tipo = "Industrial";
    }
    
    public Industrial(){}

    public double getCapacidadCarga() { return capacidadCarga; }
    public void setCapacidadCarga(double capacidadCarga) { this.capacidadCarga = capacidadCarga; }
    
        @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("capacidad=").append(capacidadCarga);
        sb.append('}');
        return sb.toString();
    }
    
     @Override
    public String toCSV() {
    return String.join(";","Industrial", String.valueOf(getNumeroSerie()), getNombre(), 
            String.valueOf(getBateria()),
            String.valueOf(capacidadCarga));
}
 
    @Override
public Industrial fromCSV(String linea) {
    String[] p = linea.split(";");
    return new Industrial(
            Integer.parseInt(p[1]), // numeroSerie
            p[2], // nombre
            Integer.parseInt(p[3]), // bateria
            Integer.parseInt(p[4]), // capacidadCarga
            p[5]    // tipo
    );
}
    
}
