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
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Arca
 */
public class abmTablas {

    public String path = "";

    public void abmTablas() {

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

    public DefaultTableModel tablaCargos() {
        DefaultTableModel modeloTabla = new DefaultTableModel();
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
            int contador = 0;
            int cont1 = 0;
            int cont2 = 0;
            int cont3 = 0;
            String matriz[][];
            matriz = new String[ultimoID][4];
            for (Row row : tablaCargos) {
                if (row.getInt("ID") > 0) {
                    matriz[contador][0] = String.valueOf(row.getInt("ID"));
                    contador = contador + 1;
                }
            }
            for (Row row : tablaCargos) {
                if (row.getString("Cargo").equals("")) {
                    //
                } else {
                    matriz[cont1][1] = row.getString("Cargo");
                    cont1 = cont1 + 1;
                }
            }
            for (Row row : tablaCargos) {
                if (row.getString("Funcionarios").equals("")) {
                    //
                } else {
                    matriz[row.getInt("ID") - 1][2] = row.getString("Funcionarios");
                }
            }
            for (Row row : tablaCargos) {
                if (row.getString("Accesos").equals("")) {
                    //
                } else {
                    matriz[cont3][3] = row.getString("Accesos");
                    cont3 = cont3 + 1;
                }
            }
            db.close();
            for (int i = 0; i < matriz.length; i++) {
                for (int f = 0; f < 4; f++) {
                    System.out.println("[" + matriz[i][f] + "]");
                }
                System.out.println(" - ");
            }
            String[] columnNames = {"ID", "Cargo", "Funcionarios", "Copia Acceso"};
            modeloTabla = new DefaultTableModel(matriz, columnNames) {
                public boolean isCellEditable(int row, int column) {
                    // Hacer que todas las celdas no sean editables
                    return false;
                }
            };
        } catch (Exception e) {
            System.out.println(e);
        }
        return modeloTabla;
    }

    public DefaultTableModel tablaDepositos() {
        DefaultTableModel modeloTabla = new DefaultTableModel();
        System.out.println("ENTRO DEPOSITOS");
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaDepositos = db.getTable("08Depositos");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaDepositos) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            int contador = 0;
            int cont1 = 0;
            int cont2 = 0;
            int cont3 = 0;
            String matriz[][];
            matriz = new String[ultimoID][4];
            for (Row row : tablaDepositos) {
                if (row.getInt("ID") > 0) {
                    matriz[contador][0] = String.valueOf(row.getInt("ID"));
                    contador = contador + 1;
                }
            }
            for (Row row : tablaDepositos) {
                if (row.getString("Deposito").equals("")) {
                    //
                } else {
                    matriz[cont1][1] = row.getString("Deposito");
                    cont1 = cont1 + 1;
                }
            }
            for (Row row : tablaDepositos) {
                if (row.getString("Accesos").equals("")) {
                    //
                } else {
                    matriz[cont2][2] = row.getString("Accesos");
                    cont2 = cont2 + 1;
                }
            }
            for (Row row : tablaDepositos) {
                if (row.getInt("CantidadMercaderias") == 0) {
                    matriz[cont3][3] = String.valueOf(0);
                    cont3 = cont3 + 1;
                } else {
                    matriz[cont3][3] = String.valueOf(row.getInt("CantidadMercaderias"));
                    cont3 = cont3 + 1;
                }
            }
            String[] columnNames = {"ID", "Deposito", "Accesos", "Cantidad de Mercaderias"};
            modeloTabla = new DefaultTableModel(matriz, columnNames) {
                public boolean isCellEditable(int row, int column) {
                    // Hacer que todas las celdas no sean editables
                    return false;
                }
            };
        } catch (Exception e) {
        }
        return modeloTabla;
    }

    public DefaultTableModel tablaMercaderias() {
        DefaultTableModel modeloTabla = new DefaultTableModel();
        System.out.println("ENTRO DEPOSITOS");
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaMercaderias = db.getTable("11Mercaderias");
            Table tablaMercaderiasDeposito = db.getTable("12MercaderiasDeposito");
            String no = "NO";
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaMercaderias) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            if (ultimoID == 0) {
                no = "NO";
            } else {
                no = "SI";
            }
            int cont1 = 0, cont2 = 0, cont3 = 0, cont4 = 0, cont5 = 0, cont6 = 0, cont7 = 0, cont8 = 0, cont9 = 0, cont10 = 0, cont11 = 0, cont12 = 0, cont13 = 0, cont14 = 0, cont15 = 0, cont16 = 0, cont17 = 0, cont18 = 0, cont19 = 0, cont20 = 0;
            int contador = 0, contID = 0, contMer = 0, contID2 = 0, contTotal = 0;
            String matriz[][];
            String mercaderias[][];
            matriz = new String[ultimoID][3];
            mercaderias = new String[ultimoID][21];
            for (Row row : tablaMercaderias) {
                if (row.getInt("ID") > 0) {
                    matriz[contID][0] = String.valueOf(row.getInt("ID"));
                    contID = contID + 1;
                }
            }
            for (Row row : tablaMercaderias) {
                if (row.getString("Descripcion").equals("")) {
                    //
                } else {
                    matriz[contMer][1] = row.getString("Descripcion");
                    contMer = contMer + 1;
                }
            }
            for (Row row : tablaMercaderiasDeposito) {
                if (row.getInt("IDMercaderia") > 0) {
                    mercaderias[contID2][0] = String.valueOf(row.getInt("IDMercaderia"));
                    contID2 = contID2 + 1;
                }
            }
            for (Row row : tablaMercaderiasDeposito) {
                if (row.getInt("Dep01") == 0) {
                    System.out.println("ENTRO 1");
                } else {
                    mercaderias[cont1][1] = row.getString("Dep01");
                    cont1 = cont1 + 1;
                    contador = contador + 1;
                }
            }
            for (Row row : tablaMercaderiasDeposito) {
                if (row.getInt("Dep02") == 0) {
                    System.out.println("ENTRO 2");
                } else {
                    mercaderias[cont2][1] = row.getString("Dep02");
                    cont2 = cont2 + 1;
                    contador = contador + 1;
                }
            }
            String total[][];
            int f2 = 0;
            int totalContador = 0;
            //contador = 1;
            if (contador == 0) {
                for (int f = 0; f < ultimoID; f++) {
                    matriz[f][2] = "";
                }
            } else {
                for (int f = 0; f < ultimoID; f++) {
                    matriz[f][2] = "";
                }
                total = new String[ultimoID][contador];
                for (int f = 0; f < ultimoID; f++) {
                    for (int c = 1; c < 21; c++) {
                        if (matriz[f][0].equals(mercaderias[f][0])) {
                            if (mercaderias[f][c].equals("")) {
                                //
                            } else {
                                total[f][totalContador] = mercaderias[f][c];
                                totalContador = totalContador + 1;
                            }
                        }
                    }
                }
                String ultimo[][];
                ultimo = new String[ultimoID][22];
                for (int i = 0; i < ultimoID; i++) {
                    int k = 0;
                    for (int j = 0; j < matriz.length; j++) {
                        ultimo[i][k++] = matriz[i][j];
                    }
                    for (int j = 0; j < total.length; j++) {
                        ultimo[i][k++] = total[i][j];
                    }
                }
                for (int f = 0; f < ultimoID; f++) {
                    for (int c = 1; c < ultimo.length; c++) {
                        System.out.println("[" + ultimo[f][c] + "]");
                    }
                }
            }
            String[] columnNames = {"ID", "Descripcion", "Total"};
            modeloTabla = new DefaultTableModel(matriz, columnNames) {
                public boolean isCellEditable(int row, int column) {
                    // Hacer que todas las celdas no sean editables
                    return false;
                }
            };
        } catch (Exception e) {
        }
        return modeloTabla;
    }
}
