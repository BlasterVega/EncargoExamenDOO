package cl.encargoexamendoo.model;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import cl.encargoexamendoo.model.*;

public class Tutor {
    private String rut;
    private String nombreCompleto;
    private int telefono;
    private int cantMascota = 0;
    private final List<Mascota> mascotas;

    public Tutor(String rut, String nombreCompleto, int telefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        mascotas = Arrays.asList(new Mascota[3]);
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) return; //TODO Alertar argumento invalido
        this.rut = rut;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) return; //TODO Alertar argumento invalido
        this.nombreCompleto = nombreCompleto;
    }

    public void setTelefono(int telefono) {
        if (telefono < 100000000 || telefono > 999999999) throw new IllegalArgumentException("Debe ingresar un teléfono válido");
        this.telefono = telefono;
    }

    public String getRut() {
        return rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public int getTelefono() {
        return telefono;
    }

    public int getCantMascota() {
        return cantMascota;
    }

    public void setCantMascota(int cantMascota) {
        this.cantMascota = cantMascota;
    }
}
