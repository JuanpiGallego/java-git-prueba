package org.example;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class Aeropuerto {
    private String nombre;
    private int codigoInternacional;
    private String direccion;
    private int capacidadAvionesMaxima;
    private int capacidadAvionesActual;

    private Hangar<AvionComercial> hangarComercial = new Hangar<>();
    private Hangar<AvionPrivado> hangarPrivado = new Hangar<>();
    private Hangar<AvionDeCarga> hangarDeCarga = new Hangar<>();
    private Hangar<AvionMilitar> hangarMilitar = new Hangar<>();




    public Aeropuerto(String nombre, int codigoInternacional, String direccion, int capacidadAvionesMaxima) {
        this.nombre = nombre;
        this.codigoInternacional = codigoInternacional;
        this.direccion = direccion;
        this.capacidadAvionesMaxima = capacidadAvionesMaxima;
        this.capacidadAvionesActual = 0;
    }

    public void agregarAvion(AvionComercial avion)throws SuperaCapacidadException{
        if(capacidadAvionesActual == capacidadAvionesMaxima) throw new SuperaCapacidadException();
        capacidadAvionesActual++;
        hangarComercial.agregarAvion(avion);

    }
    public void agregarAvion(AvionPrivado avion)throws SuperaCapacidadException{
        if(capacidadAvionesActual == capacidadAvionesMaxima) throw new SuperaCapacidadException();
        capacidadAvionesActual++;
        hangarPrivado.agregarAvion(avion);

    }public void agregarAvion(AvionMilitar avion)throws SuperaCapacidadException{
        if(capacidadAvionesActual == capacidadAvionesMaxima) throw new SuperaCapacidadException();
        capacidadAvionesActual++;
        hangarMilitar.agregarAvion(avion);

    }public void agregarAvion(AvionDeCarga avion)throws SuperaCapacidadException{
        if(capacidadAvionesActual == capacidadAvionesMaxima) throw new SuperaCapacidadException();
        capacidadAvionesActual++;
        hangarDeCarga.agregarAvion(avion);
    }


    public JSONObject serializar(){
        JSONObject jsonObject=null;
        try{
            jsonObject= new JSONObject();
            jsonObject.put("nombre",nombre);
            jsonObject.put("codigoInternacional",codigoInternacional);
            jsonObject.put("direccion",direccion);
            jsonObject.put("capacidadAvionesMaxima",capacidadAvionesMaxima);
            jsonObject.put("capacidadAvionesActual",capacidadAvionesActual);
            jsonObject.put("hangarComercial",hangarComercial.serializar());
            jsonObject.put("hangarPrivado", hangarPrivado.serializar());
            jsonObject.put("hangarDeCarga",hangarDeCarga.serializar());
            jsonObject.put("hangarMilitar",hangarMilitar.serializar());

        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
        return jsonObject;
    }

    public static Aeropuerto deserializar(){

    }










    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCodigoInternacional() {
        return codigoInternacional;
    }

    public void setCodigoInternacional(int codigoInternacional) {
        this.codigoInternacional = codigoInternacional;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getCapacidadAvionesMaxima() {
        return capacidadAvionesMaxima;
    }

    public void setCapacidadAvionesMaxima(int capacidadAvionesMaxima) {
        this.capacidadAvionesMaxima = capacidadAvionesMaxima;
    }

    public int getCapacidadAvionesActual() {
        return capacidadAvionesActual;
    }

    public void setCapacidadAvionesActual(int capacidadAvionesActual) {
        capacidadAvionesActual = capacidadAvionesActual;
    }
}
