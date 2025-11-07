package org.example;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class AvionComercial extends Avion{
    private int cantAzafatas;
    private ArrayList<String> servicios;


    public AvionComercial() {
        super();
    }

    public AvionComercial(String modelo, String marca, int capacidadCombustible, String tipoMotor, int cantAsientos, int cantAzafatas) {
        super(modelo, marca, capacidadCombustible, tipoMotor, cantAsientos);
        this.cantAzafatas = cantAzafatas;
        this.servicios = new ArrayList<>();
    }

    public JSONObject serializar(AvionComercial avion){
        JSONObject jsonObject= null;
        try{
            jsonObject= new JSONObject();
            jsonObject.put("cantAzafatas",cantAzafatas);
            jsonObject.put("servicios",servicios);
            jsonObject.put("modelo",getModelo());
            jsonObject.put("marca",getMarca());
            jsonObject.put("capacidadCombustible",getCapacidadCombustible());
            jsonObject.put("tipoMotor",getTipoMotor());
            jsonObject.put("cantAsientos",getCantAsientos());

        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
        return jsonObject;
    }

    public AvionComercial deserializar(JSONObject jsonObject){
        AvionComercial avion=new AvionComercial();
        String servicio;
        try{
            avion.setModelo(jsonObject.getString("modelo"));
            avion.setMarca(jsonObject.getString("marca"));
            avion.setTipoMotor(jsonObject.getString("tipoMotor"));
            avion.setCantAzafatas(jsonObject.getInt("cantAzafatas"));
            JSONArray jsonArray=jsonObject.getJSONArray("servicios");
            for (int i = 0; i < jsonArray.length(); i++) {
                servicio= jsonArray.getString(i);
                avion.agregarServicio(servicio);
            }


        } catch (JSONException e) {
            e.printStackTrace();
        }
        return avion;
    }


    public String servicio(){
        return "Comida servida y mantas de frio dadas";
    }


    public int getCantAzafatas() {
        return cantAzafatas;
    }

    public void setCantAzafatas(int cantAzafatas) {
        this.cantAzafatas = cantAzafatas;
    }

    public ArrayList<String> getServicios() {
        return servicios;
    }

    public void agregarServicio(String servicio) {
        servicios.add(servicio);
    }
}
