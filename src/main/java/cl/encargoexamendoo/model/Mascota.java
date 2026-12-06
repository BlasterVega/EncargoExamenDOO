package cl.encargoexamendoo.model;

public abstract class Mascota {
    protected String codigoFicha; //TODO Validacion pendiente
    protected int tipoMascota; //[1,3]
    protected String nombre; //not null
    protected int edad; //[0,30]
    protected double peso; //[0.1,100.0]
    protected String rut; //Foreign key de tutor

    public Mascota(String codigoFicha, int tipoMascota, String nombre, int edad, double peso) { //TODO agregar rut
        setTipoMascota(tipoMascota);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
    }

    public void setTipoMascota(int tipoMascota){
        if (tipoMascota < 1 || tipoMascota > 3) return; //TODO alertar argumento invalido
        this.tipoMascota = tipoMascota;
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

    public String getRut() {
        return rut;
    }
}
