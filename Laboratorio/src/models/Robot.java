package models;

public abstract class Robot {
    private final int numeroSerie;
    private String nombre;
    private int bateria;
    protected String tipo;


    public Robot(int numeroSerie, String nombre, int bateria) {
        this.numeroSerie = numeroSerie;
        this.nombre = nombre;
        this.bateria = bateria;
    }
    
   
    
    public Robot(){this.numeroSerie=0;}

    public int getNumeroSerie() { return numeroSerie; }
    public String getTipo() {return tipo;}
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getBateria() { return bateria; }
    public void setBateria(int bateria) { this.bateria = bateria; }

    /*public abstract double calcularCostoTotal();

    public String getDescripcion() {
        return String.format("%s - %s %s", patente, marca, modelo);
    }
    */

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Robot r = (Robot) o;
        return numeroSerie == (r.numeroSerie)
                && nombre.equalsIgnoreCase(r.nombre);
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(numeroSerie) + nombre.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Robot{");
        sb.append("numeroSerie=").append(numeroSerie);
        sb.append(", nombre=").append(nombre);
        sb.append(", bateria=").append(bateria);
        sb.append(", tipo=").append(tipo);
        sb.append('}');
        return sb.toString();
    }
}
