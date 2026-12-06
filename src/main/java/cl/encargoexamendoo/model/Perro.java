package cl.encargoexamendoo.model;

public class Perro extends Mascota implements CuidadosEspeciales{
    private String raza;
    private String tamanio;
    private final double TARIFABASE = 25000; //se mantiene si es pequeño +4k si es mediano 8k si es grande

    public Perro(String codigoFicha,int tipoMascota,String nombre, int edad, double peso, String estado, String raza, String tamanio) {
        super(codigoFicha,tipoMascota, nombre, edad, peso, estado);
        setRaza(raza);
        setTamanio(tamanio);
    }

    public void setRaza(String raza) {
        if (raza == null || raza.trim().isEmpty()) return; //TODO alerta o mensaje en label
        this.raza = raza;
    }

    public void setTamanio(String tamanio) {
        if (tamanio == null || (!tamanio.equalsIgnoreCase("Pequeño")
                && !tamanio.equalsIgnoreCase("Mediano")
                && !tamanio.equalsIgnoreCase("Grande"))) {
            return;
        }
        this.tamanio = tamanio;
    }

    public String getRaza() {
        return raza;
    }

    public String getTamanio() {
        return tamanio;
    }


    public double generarFichaMedica() {
        if (getTamanio().equalsIgnoreCase("Mediano")) return TARIFABASE + 4000;
        if (getTamanio().equalsIgnoreCase("Grande")) return TARIFABASE + 8000;
        else return TARIFABASE;
    }
}
