package cl.encargoexamendoo.model;

public abstract class Mascota {
    protected String codigoFicha; //necesitan identificador
    protected String nombre; //not null
    protected int edad; //[0,30]
    protected double peso; //[0.1,100.0]

    public Mascota(String id, String nombre, int edad, double peso) {
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) return; //TODO alerta o mensaje en label
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if (edad < 0 || edad > 30) return; //TODO alerta o mensaje en label
        this.edad = edad;
    }

    public void setPeso(double peso) {
        if (peso <= 0 || peso > 100) return; //TODO alerta o mensaje en label
        this.peso = peso;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPeso() {
        return peso;
    }

    public int getEdad() {
        return edad;
    }


}
