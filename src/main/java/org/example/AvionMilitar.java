package org.example;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AvionMilitar extends Avion implements Ingresar{
    private int cantBalas;
    private SistemaArmas sistemaArmas;


    public AvionMilitar() {
        super();
    }

    public AvionMilitar(String modelo, String marca, int capacidadCombustible, String tipoMotor, int cantAsientos, int cantBalas, SistemaArmas sistemaArmas) {
        super(modelo, marca, capacidadCombustible, tipoMotor, cantAsientos);
        this.cantBalas = cantBalas;
        this.sistemaArmas = sistemaArmas;
    }


    public JSONObject serializar(AvionMilitar avion){
        JSONObject jsonObject= null;
        try{
            jsonObject= new JSONObject();
            jsonObject.put("cantBalas",cantBalas);
            jsonObject.put("sistemaArmas",sistemaArmas);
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

    public AvionMilitar deserializar(JSONObject jsonObject){
        AvionMilitar avion=new AvionMilitar();
        try{
            avion.setModelo(jsonObject.getString("modelo"));
            avion.setMarca(jsonObject.getString("marca"));
            avion.setTipoMotor(jsonObject.getString("tipoMotor"));
            avion.setCantBalas(jsonObject.getInt("cantBalas"));
            avion.setSistemaArmas(jsonObject.getEnum(SistemaArmas.class,"sistemaArmas"));
            avion.setCapacidadCombustible(jsonObject.getInt("capacidadCombustible"));
            avion.setCantAsientos(jsonObject.getInt("cantAsientos"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return avion;
    }





    @Override
    public boolean IngresarAlAvion(Boolean ingresa) {
        if(ingresa ){
            return true;
        }{
            return false;
        }
    }


    public int getCantBalas() {
        return cantBalas;
    }

    public void setCantBalas(int cantBalas) {
        this.cantBalas = cantBalas;
    }

    public SistemaArmas getSistemaArmas() {
        return sistemaArmas;
    }

    public void setSistemaArmas(SistemaArmas sistemaArmas) {
        this.sistemaArmas = sistemaArmas;
    }
}
