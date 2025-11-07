package org.example;

import org.json.JSONException;
import org.json.JSONObject;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Hangar <T extends Avion>{
   private List<T> listaAviones;

   public Hangar(){
      listaAviones= new ArrayList<>();
   }

   public void agregarAvion (T avion){
      listaAviones.add(avion);
   }

   public String despegarAviones(){
      String mensaje= "Despegan aviones del hangar...";
      for(T avion: listaAviones){
         mensaje+= avion.despegar();
      }
      return mensaje;
   }


   public JSONObject serializar(){
      JSONObject jsonObject=null;
              try{
                 jsonObject= new JSONObject();
                 jsonObject.put("listaAviones",listaAviones);
              } catch (JSONException e) {
                  throw new RuntimeException(e);
              }
              return jsonObject;
   }

   public Hangar deserializar(JSONObject jsonObject){
      Hangar hangar=null;
   try{
      for (int i = 0; i < jsonObject.length(); i++) {

      }
   } catch (Exception e) {
      throw new RuntimeException(e);
   }
   return hangar;
   }

   @Override
   public String toString() {
      return "Hangar{" +
              "listaAviones=" + listaAviones +
              '}';
   }
}
