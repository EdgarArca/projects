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
public class abmAgregar {

    public String path = "";

    public void abmAgregar() {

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

    public void agregarCargo(String cargo, String acceso, String usuarios) {
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaCargos = db.getTable("07Cargos");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaCargos) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID++;
            tablaCargos.addRow(ultimoID, cargo, usuarios, acceso);
            db.close();
        } catch (Exception e) {
        }
    }
    
    public void agregarMoneda(String id, String moneda, int cotizacion) {
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaMoneda = db.getTable("10Moneda");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaMoneda) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID++;
            tablaMoneda.addRow(ultimoID, moneda, cotizacion);
            db.close();
        } catch (Exception e) {
        }
    }
    
    public void agregarUsuario(String nombre, String contra ,String empresa, String cargo){
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaUsuarios = db.getTable("01Usuarios");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaUsuarios) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID++;
            tablaUsuarios.addRow(ultimoID, nombre, contra, empresa, cargo);
            db.close();
        } catch (Exception e) {
        }
    }
    
    public void agregarDeposito(String nombre, String usuarios){
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaDepositos = db.getTable("08Depositos");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaDepositos){
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID++;
            tablaDepositos.addRow(ultimoID, nombre, 0, usuarios);
            db.close();
        } catch (Exception e) {
        }
    }
}
