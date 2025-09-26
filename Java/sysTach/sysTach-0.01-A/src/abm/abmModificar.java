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
public class abmModificar {

     public String path = "";
    
    public abmModificar() {
    }

    ;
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
    
    public void modificarCargo(int id, String descripcion, String combo, String usuarios){
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaCargos = db.getTable("07Cargos");
            for (Row row : tablaCargos){
                if(row.getInt("ID") == id){
                    row.put("Cargo", descripcion);
                    row.put("Funcionarios", usuarios);
                    row.put("Accesos", combo);
                    tablaCargos.updateRow(row);
                }
            }
            db.close();
        } catch (Exception e) {
        }
    }
    public void modificarMoneda(int id, String moneda, int cotizacion){
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaMoneda = db.getTable("10Moneda");
            for (Row row : tablaMoneda){
                if(row.getInt("ID") == id){
                    row.put("Moneda", moneda);
                    row.put("Cotizacion", cotizacion);
                    tablaMoneda.updateRow(row);
                }
            }
            db.close();
        } catch (Exception e) {
        }
    }
}
