package org.example;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class AvionDeCarga extends Avion implements Ingresar{
    private int capacidadCarga;
    private ArrayList<String> productosATransportar;

    public AvionDeCarga() {
        super();
    }

    public AvionDeCarga(String modelo, String marca, int capacidadCombustible, String tipoMotor, int cantAsientos, int capacidadCarga) {
        super(modelo, marca, capacidadCombustible, tipoMotor, cantAsientos);
        this.capacidadCarga = capacidadCarga;
        this.productosATransportar = new ArrayList<>();
    }


    public JSONObject serializar(AvionDeCarga avion){
        JSONObject jsonObject= null;
        try{
            jsonObject= new JSONObject();
            jsonObject.put("capacidadCarga",capacidadCarga);
            jsonObject.put("productosATransportar",productosATransportar);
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

    public AvionDeCarga deserializar(JSONObject jsonObject){
        AvionDeCarga avion=new AvionDeCarga();
        String producto;
        try{
            avion.setModelo(jsonObject.getString("modelo"));
            avion.setMarca(jsonObject.getString("marca"));
            avion.setTipoMotor(jsonObject.getString("tipoMotor"));
            avion.setCapacidadCarga(jsonObject.getInt("capacidadCarga"));
            avion.setCapacidadCombustible(jsonObject.getInt("capacidadCombustible"));
            avion.setCantAsientos(jsonObject.getInt("cantAsientos"));
            JSONArray jsonArray=jsonObject.getJSONArray("productosATransportar");
            for (int i = 0; i < jsonArray.length(); i++) {
                producto= jsonArray.getString(i);
                avion.agregarProductoATransportar(producto);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return avion;
    }






    public String descargarContenido(){
        return "Contenido Descargado";
    }

    @Override
    public boolean IngresarAlAvion(Boolean ingresa) {
        if(ingresa ){
            return true;
        }{
            return false;
        }
    }


    public ArrayList<String> getProductosATransportar() {
        return productosATransportar;
    }

    public void agregarProductoATransportar(String productoATransportar) {
        productosATransportar.add(productoATransportar);
    }

    public int getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(int capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }
}
