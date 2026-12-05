package cl.encargoexamendoo.model;

public class Exotico extends Mascota implements CuidadosEspeciales{
    private String especie;
    private final double TARIFABASE = 30000; //+10k si requiere habitat termico

    public Exotico(String id, String nombre, int edad, double peso, String especie) {
        super(id,nombre, edad, peso);
        setEspecie(especie);
    }

    public void setEspecie(String especie) {
        if (especie == null || especie.trim().isEmpty()) return; //TODO alerta o mensaje en label
        this.especie = especie;
    }

    public String getEspecie() {
        return especie;
    }

    public void generarFichaMedica() {

    }
}
