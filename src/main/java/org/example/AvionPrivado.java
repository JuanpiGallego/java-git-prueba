package org.example;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AvionPrivado extends Avion{
    private boolean tieneJacuzzi;
    private String claveWifi;

    public AvionPrivado() {
        super();
    }

    public AvionPrivado(String modelo, String marca, int capacidadCombustible, String tipoMotor, int cantAsientos, boolean tieneJacuzzi, String claveWifi) {
        super(modelo, marca, capacidadCombustible, tipoMotor, cantAsientos);
        this.tieneJacuzzi = tieneJacuzzi;
        this.claveWifi = claveWifi;
    }

    public JSONObject serializar(AvionPrivado avion){
        JSONObject jsonObject= null;
        try{
            jsonObject= new JSONObject();
            jsonObject.put("tieneJacuzzi",tieneJacuzzi);
            jsonObject.put("claveWifi",claveWifi);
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

    public AvionPrivado deserializar(JSONObject jsonObject){
        AvionPrivado avion=new AvionPrivado();

        try{
            avion.setModelo(jsonObject.getString("modelo"));
            avion.setMarca(jsonObject.getString("marca"));
            avion.setTipoMotor(jsonObject.getString("tipoMotor"));
            avion.setCapacidadCombustible(jsonObject.getInt("capacidadCombustible"));
            avion.setCantAsientos(jsonObject.getInt("cantAsientos"));
            avion.setClaveWifi(jsonObject.getString("claveWifi"));
            avion.setTieneJacuzzi(jsonObject.getBoolean("tieneJacuzzi"));

        } catch (JSONException e) {
            e.printStackTrace();
        }
        return avion;
    }


    public String verMundial(){
        return "Ver el mundial";
    }


    public boolean isTieneJacuzzi() {
        return tieneJacuzzi;
    }

    public void setTieneJacuzzi(boolean tieneJacuzzi) {
        this.tieneJacuzzi = tieneJacuzzi;
    }

    public String getClaveWifi() {
        return claveWifi;
    }

    public void setClaveWifi(String claveWifi) {
        this.claveWifi = claveWifi;
    }
}
