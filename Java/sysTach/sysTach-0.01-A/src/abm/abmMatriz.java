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
public class abmMatriz {
    
    public String path = "";
    public int ultimo = 0;
    
    public void abmMatriz(){
    }
    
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
    
    public String[][] matrizMoneda(){
        Path();
        int ultimoID = 0;
        int idActual;
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaMoneda = db.getTable("10Moneda");
            for (Row row : tablaMoneda) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            db.close();
            //ultimoID = ultimoID + 1;
            this.ultimo = ultimoID;
        } catch (Exception e) {
        }
        String[][] matriz = new String[ultimoID][3];
        int x = 0;
        int y = 0;
        int id = 0;
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaMoneda = db.getTable("10Moneda");
            for (Row row : tablaMoneda) {
                matriz[id][0] = String.valueOf(row.getInt("ID"));
                id = id + 1;
            }
            for (Row row : tablaMoneda) {
                matriz[x][1] = row.getString("Moneda");
                x = x + 1;
            }
            for (Row row : tablaMoneda) {
                matriz[y][2] = String.valueOf(row.getInt("Cotizacion"));
                y = y + 1;
            }
            db.close();
        } catch (Exception e) {
        }
        return matriz;
    }
}
