package models;

public class Domestico extends Robot implements SerializableCSV {
    private int cantidadTareas;

    public Domestico (int numeroSerie, String nombre, int bateria, int cantidadTareas, String tipo) {
        super(numeroSerie, nombre, bateria);
        this.cantidadTareas = cantidadTareas;
        this.tipo = "Industrial";
    }
    
    public Domestico(){
    }

    public int getCantidadTareas() { return cantidadTareas; }
    public void setCantidadTareas(int cantidadTareas) { this.cantidadTareas = cantidadTareas; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("cantidadTareas=").append(cantidadTareas);
        sb.append('}');
        return sb.toString();
    }
    
    @Override
    public String toCSV() {
    return String.join(";","Domestico", String.valueOf(this.getNumeroSerie()), getNombre(), String.valueOf(this.getBateria()),
            String.valueOf(cantidadTareas));
}

    @Override
    public Domestico fromCSV(String linea) {
        String[] p = linea.split(";");
        return new Domestico(Integer.parseInt(p[1]), p[2],
                Integer.parseInt(p[3]), Integer.parseInt(p[4]), p[5]);
    }
    
}
