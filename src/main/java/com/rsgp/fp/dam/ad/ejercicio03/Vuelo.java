package com.rsgp.fp.dam.ad.ejercicio03;

public class Vuelo {

    private String codVuelo;
    private String horaSalida;
    private String destino;
    private String procedencia;
    private int plazasFumador;
    private int plazasNoFumador;
    private int plazasTurista;
    private int plazasPrimera;

    public Vuelo() {
    }

    public Vuelo(String codVuelo, String horaSalida, String destino, String procedencia,
                 int plazasFumador, int plazasNoFumador, int plazasTurista, int plazasPrimera) {
        this.codVuelo = codVuelo;
        this.horaSalida = horaSalida;
        this.destino = destino;
        this.procedencia = procedencia;
        this.plazasFumador = plazasFumador;
        this.plazasNoFumador = plazasNoFumador;
        this.plazasTurista = plazasTurista;
        this.plazasPrimera = plazasPrimera;
    }

    public String getCodVuelo() {
        return codVuelo;
    }

    public void setCodVuelo(String codVuelo) {
        this.codVuelo = codVuelo;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getProcedencia() {
        return procedencia;
    }

    public void setProcedencia(String procedencia) {
        this.procedencia = procedencia;
    }

    public int getPlazasFumador() {
        return plazasFumador;
    }

    public void setPlazasFumador(int plazasFumador) {
        this.plazasFumador = plazasFumador;
    }

    public int getPlazasNoFumador() {
        return plazasNoFumador;
    }

    public void setPlazasNoFumador(int plazasNoFumador) {
        this.plazasNoFumador = plazasNoFumador;
    }

    public int getPlazasTurista() {
        return plazasTurista;
    }

    public void setPlazasTurista(int plazasTurista) {
        this.plazasTurista = plazasTurista;
    }

    public int getPlazasPrimera() {
        return plazasPrimera;
    }

    public void setPlazasPrimera(int plazasPrimera) {
        this.plazasPrimera = plazasPrimera;
    }

    @Override
    public String toString() {
        return "Vuelo{codVuelo='" + codVuelo + '\'' +
                ", horaSalida='" + horaSalida + '\'' +
                ", destino='" + destino + '\'' +
                ", procedencia='" + procedencia + '\'' +
                ", plazasFumador=" + plazasFumador +
                ", plazasNoFumador=" + plazasNoFumador +
                ", plazasTurista=" + plazasTurista +
                ", plazasPrimera=" + plazasPrimera +
                '}';
    }
}
