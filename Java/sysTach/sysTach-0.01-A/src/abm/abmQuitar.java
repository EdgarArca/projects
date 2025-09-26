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
import java.util.Arrays;
import java.util.Comparator;
import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author Arca
 */
public class abmQuitar {

    public String path = "";

    public void abmQuitar() {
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

    public DefaultComboBoxModel quitarClientes() {
        //String[] elementos = {"Elemento 1", "Elemento 2", "Elemento 3"};
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        //System.out.println("HOLA FUNCIOANRIO");
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            int contador = 0;
            Table tablaEmpresa = db.getTable("04Clientes");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaEmpresa) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID = ultimoID + 1;
            String[] valores = new String[ultimoID];
            valores[0] = "0 - Aa";
            contador = 1;
            for (Row row : tablaEmpresa) {
                //System.out.println("Tabla: " + row.getString("Usuario"));
                valores[contador] = row.getInt("ID") + " - " + row.getString("Nombre");
                contador = contador + 1;
            }
            //System.out.println("[" + valores[1] + "]");
            db.close();

            // Definir el comparador personalizado
            Comparator<String> comparador = new Comparator<String>() {
                @Override
                public int compare(String o1, String o2) {
                    // Obtener solo el texto sin el número al principio
                    String texto1 = o1.substring(o1.indexOf(" ") + 3);
                    String texto2 = o2.substring(o2.indexOf(" ") + 3);
                    // Comparar los textos alfabéticamente
                    return texto1.compareTo(texto2);
                }
            };

            // Ordenar el vector utilizando el comparador
            Arrays.sort(valores, comparador);

            valores[0] = "";

            modelo = new DefaultComboBoxModel<>(valores);
        } catch (Exception e) {
        }

        return modelo;
    }

    public DefaultComboBoxModel quitarFuncionarios(String especial) {
        //String[] elementos = {"Elemento 1", "Elemento 2", "Elemento 3"};
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        System.out.println("HOLA FUNCIOANRIO");
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            int contador = 0;
            Table tablaUsuarios = db.getTable("01Usuarios");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaUsuarios) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID = ultimoID + 1;
            String[] valores = new String[ultimoID];
            if (especial.equals("SI")) {
                valores[0] = "";
            } else {
                valores[0] = "TODOS";
            }
            contador = 1;
            for (Row row : tablaUsuarios) {
                //System.out.println("Tabla: " + row.getString("Usuario"));
                valores[contador] = row.getString("Usuario");
                contador = contador + 1;
            }
            //System.out.println("[" + valores[1] + "]");
            db.close();
            modelo = new DefaultComboBoxModel<>(valores);
        } catch (Exception e) {
        }

        return modelo;
    }

    public DefaultComboBoxModel quitarFuncionariosNumeros(String especial) {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            int contador = 0;
            Table tablaUsuarios = db.getTable("01Usuarios");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaUsuarios) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID = ultimoID + 1;
            String[] valores = new String[ultimoID];
            if (especial.equals("SI")) {
                valores[0] = "";
            } else {
                valores[0] = "TODOS";
            }
            contador = 1;
            for (Row row : tablaUsuarios) {
                //System.out.println("Tabla: " + row.getString("Usuario"));
                valores[contador] = String.valueOf(row.getInt("ID")) + " - " + row.getString("Usuario");
                contador = contador + 1;
            }
            //System.out.println("[" + valores[1] + "]");
            db.close();
            modelo = new DefaultComboBoxModel<>(valores);
        } catch (Exception e) {
        }

        return modelo;
    }

    public DefaultComboBoxModel quitarCargos() {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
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
            ultimoID = ultimoID + 1;
            String[] valores = new String[ultimoID];
            valores[0] = "Sin Especificar";
            int contador = 1;
            for (Row row : tablaCargos) {
                valores[contador] = row.getString("Cargo");
                contador = contador + 1;
            }
            //System.out.println("[" + valores[1] + "]");
            db.close();
            modelo = new DefaultComboBoxModel<>(valores);
        } catch (Exception e) {
        }
        return modelo;
    }

    public DefaultComboBoxModel quitarMoneda() {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaMoneda = db.getTable("10Moneda");
            Table tablaConf = db.getTable("09Configuracion");
            String moneda = "";
            for (Row row : tablaConf) {
                moneda = row.getString("MonedaSistema");
            }
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaMoneda) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID = ultimoID;
            String[] valores = new String[ultimoID];
            int contador = 1;
            for (Row row : tablaMoneda) {
                if (row.getString("Moneda").equals(moneda)) {
                    valores[0] = row.getString("Moneda");
                } else {
                    valores[contador] = row.getString("Moneda");
                    contador = contador + 1;
                }
            }
            int val = 0;
            for (Row row : tablaMoneda) {
                if (valores[val].equals(row.getString("Moneda"))) {
                    if (row.getInt("Cotizacion") == 0) {
                        val = val + 1;
                    } else {
                        valores[val] = valores[val] + " (" + String.valueOf(row.getInt("Cotizacion") + ")");
                        val = val + 1;
                    }
                }
            }
            db.close();
            modelo = new DefaultComboBoxModel<>(valores);
        } catch (Exception e) {
        }
        return modelo;
    }

    public DefaultComboBoxModel quitarEmpresa() {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaCargos = db.getTable("03Empresa");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaCargos) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID = ultimoID + 1;
            String[] valores = new String[ultimoID];
            valores[0] = "Sin Especificar";
            int contador = 1;
            for (Row row : tablaCargos) {
                valores[contador] = row.getString("Empresa");
                contador = contador + 1;
            }
            //System.out.println("[" + valores[1] + "]");
            db.close();
            modelo = new DefaultComboBoxModel<>(valores);
        } catch (Exception e) {
        }
        return modelo;
    }

}
