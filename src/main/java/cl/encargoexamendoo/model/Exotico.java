package cl.encargoexamendoo.model;

public class Exotico extends Mascota implements CuidadosEspeciales{
    private String especie;
    private boolean habitatTermico;
    private final double TARIFABASE = 30000; //+10k si requiere habitat termico

    public Exotico(String codigoFicha, int tipoMascota, String nombre, int edad, double peso, String estado, String especie) {
        super(codigoFicha,tipoMascota, nombre, edad, peso, estado);
        setEspecie(especie);
    }

    public void setEspecie(String especie) {
        if (especie == null || especie.trim().isEmpty()) return; //TODO alerta o mensaje en label
        this.especie = especie;
    }

    public boolean isHabitatTermico() {
        return habitatTermico;
    }

    public void setHabitatTermico(boolean habitatTermico) {
        this.habitatTermico = habitatTermico;
    }

    public String getEspecie() {
        return especie;
    }

    public double generarFichaMedica() {
        if (habitatTermico) return TARIFABASE + 10000;
        return TARIFABASE;
    }
}
