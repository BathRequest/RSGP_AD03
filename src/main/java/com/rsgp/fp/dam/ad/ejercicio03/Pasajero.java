package com.rsgp.fp.dam.ad.ejercicio03;

public class Pasajero {

    private int num;
    private String codVuelo;
    private String tipoPlaza; // 'TU': turista, 'PR': primera
    private String fumador;   // 'SI' o 'NO'

    public Pasajero() {
    }

    public Pasajero(int num, String codVuelo, String tipoPlaza, String fumador) {
        this.num = num;
        this.codVuelo = codVuelo;
        this.tipoPlaza = tipoPlaza;
        this.fumador = fumador;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getCodVuelo() {
        return codVuelo;
    }

    public void setCodVuelo(String codVuelo) {
        this.codVuelo = codVuelo;
    }

    public String getTipoPlaza() {
        return tipoPlaza;
    }

    public void setTipoPlaza(String tipoPlaza) {
        this.tipoPlaza = tipoPlaza;
    }

    public String getFumador() {
        return fumador;
    }

    public void setFumador(String fumador) {
        this.fumador = fumador;
    }

    @Override
    public String toString() {
        return "Pasajero{num=" + num +
                ", codVuelo='" + codVuelo + '\'' +
                ", tipoPlaza='" + tipoPlaza + '\'' +
                ", fumador='" + fumador + '\'' +
                '}';
    }
}
