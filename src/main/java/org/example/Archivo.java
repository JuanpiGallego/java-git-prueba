package org.example;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Archivo {


    public static void grabarArchivo(JSONArray jsonArray,String nombreArchivo){
        try{
            FileWriter file = new FileWriter(nombreArchivo);
            file.write(jsonArray.toString(4));
        } catch (IOException | JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static void grabarArchivo(JSONObject jsonObject,String nombreArchivo){
        try{
            FileWriter file = new FileWriter(nombreArchivo);
            file.write(jsonObject.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }






    public static JSONTokener leerArchivoJson(String nombreArchivo){
        JSONTokener jsonTokener = null;
        try{
            jsonTokener = new JSONTokener(new FileReader(nombreArchivo));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        return jsonTokener;
    }




}
