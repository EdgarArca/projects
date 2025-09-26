/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package abm;

import com.healthmarketscience.jackcess.Database;
import com.healthmarketscience.jackcess.DatabaseBuilder;
import com.healthmarketscience.jackcess.Row;
import com.healthmarketscience.jackcess.Table;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 *
 * @author Arca
 */
public class abmConfiguracion {
    
    public String path = "";
    
    public abmConfiguracion(){}
    
    public void Path() {
        String rutaArchivo = "C:\\sysTach\\direcciones\\pathTach.txt";
        try {
            byte[] bytesArchivo = Files.readAllBytes(Paths.get(rutaArchivo));
            String contenidoArchivo = new String(bytesArchivo, "UTF-8");
            //System.out.println(contenidoArchivo);
            this.path = contenidoArchivo;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public String confCambiarMoneda(){
        String resultado = "";
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaConf = db.getTable("09Configuracion");
            for (Row row : tablaConf) {
                if(row.getString("CambiarMoneda").equals("SI")){
                    resultado = "SI";
                }else{
                    resultado = "NO";
                }
            }
            db.close();
        } catch (Exception e) {
        }
        return resultado;
    }
    
    public String confPideDeposito(){
        String resultado = "";
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaConf = db.getTable("09Configuracion");
            for (Row row : tablaConf) {
                if(row.getString("PideDeposito").equals("SI")){
                    resultado = "SI";
                }else{
                    resultado = "NO";
                }
            }
            db.close();
        } catch (Exception e) {
        }
        return resultado;
    }
}
