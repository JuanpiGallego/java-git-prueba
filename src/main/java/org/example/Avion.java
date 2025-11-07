package org.example;

public abstract class Avion {
    private String modelo;
    private String marca;
    private int capacidadCombustible;
    private String tipoMotor;
    private int cantAsientos;


    public Avion() {
    }

    public Avion(String modelo, String marca, int capacidadCombustible, String tipoMotor, int cantAsientos) {
        this.modelo = modelo;
        this.marca = marca;
        this.capacidadCombustible = capacidadCombustible;
        this.tipoMotor = tipoMotor;
        this.cantAsientos = cantAsientos;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getCapacidadCombustible() {
        return capacidadCombustible;
    }

    public void setCapacidadCombustible(int capacidadCombustible) {
        this.capacidadCombustible = capacidadCombustible;
    }

    public String getTipoMotor() {
        return tipoMotor;
    }

    public void setTipoMotor(String tipoMotor) {
        this.tipoMotor = tipoMotor;
    }

    public int getCantAsientos() {
        return cantAsientos;
    }

    public void setCantAsientos(int cantAsientos) {
        this.cantAsientos = cantAsientos;
    }

    public String despegar(){
        return "Avion despegado";
    }
    public String aterrizar(){
        return "Aterrizado";
    }
    public String volar(){
        return "Volar";
    }







    @Override
    public String toString() {
        return "Avion{" +
                "modelo='" + modelo + '\'' +
                ", marca='" + marca + '\'' +
                ", capacidadCombustible=" + capacidadCombustible +
                ", tipoMotor='" + tipoMotor + '\'' +
                ", cantAsientos=" + cantAsientos +
                '}';
    }
}
