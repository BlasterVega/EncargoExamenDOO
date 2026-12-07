package cl.encargoexamendoo.model;

public class Gato extends Mascota implements CuidadosEspeciales {
    private String tipoPelaje;
    private boolean tieneChip;
    private final double TARIFABASE = 22000; //+5k si pelaje es largo

    public Gato(String codigoFicha, int tipoMascota, String nombre, int edad, double peso, String estado, String tipoPelaje, boolean tieneChip) {
        super(codigoFicha, tipoMascota, nombre, edad, peso, estado);
        setTipoPelaje(tipoPelaje);
        setTieneChip(tieneChip);
    }

    public void setTipoPelaje(String tipoPelaje) {
        if (tipoPelaje == null || (!tipoPelaje.equalsIgnoreCase("Corto") && !tipoPelaje.equalsIgnoreCase("Largo") && !tipoPelaje.equalsIgnoreCase("Sin pelo"))) {
            return;
        }
        this.tipoPelaje = tipoPelaje;
    }

    public void setTieneChip(boolean tieneChip) {
        this.tieneChip = tieneChip;
    }

    public String getTipoPelaje() {
        return tipoPelaje;
    }

    public boolean isTieneChip() {
        return tieneChip;
    }

    @Override
    public double generarFichaMedica() {
        if ("Largo".equalsIgnoreCase(getTipoPelaje())) return TARIFABASE + 5000;
        return TARIFABASE;
    }
}
