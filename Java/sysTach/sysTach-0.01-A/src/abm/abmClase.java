/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package abm;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.healthmarketscience.jackcess.Database;
import com.healthmarketscience.jackcess.DatabaseBuilder;
import com.healthmarketscience.jackcess.Row;
import com.healthmarketscience.jackcess.Table;
import java.beans.Statement;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.Comparator;
import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author Arca
 */
public class abmClase {

    public String path = "";
    public String usuario = "";
    public String fecha = "";
    public int id = 0;
    public String fecha_c;
    public String hora_c;
    public String ventanaCompleta = "";
    public String ventana = "";
    public int idEmpresa = 0;
    public String empresa = "";
    public int idVendedor = 0;
    public String vendedorId = "";
    public String departamento = "";
    public String[][] empresa1 = new String[5][5];
    public String[][] empresa2 = new String[5][5];
    public String[][] empresa3 = new String[5][5];
    public String[][] empresa4 = new String[5][5];
    public String[][] empresa5 = new String[5][5];
    public String[][] empresa6 = new String[5][5];
    public String[][] empresa7 = new String[5][5];
    public String cargo, funcionarios, acceso;

    public void abmClase() {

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

    public void ObtenerFechaWindows() {
        TimeZone zonaHoraria = TimeZone.getDefault();
        Calendar calendario = Calendar.getInstance(zonaHoraria);
        int año = calendario.get(Calendar.YEAR);
        int mes = calendario.get(Calendar.MONTH) + 1; // El mes se cuenta desde 0 (enero) hasta 11 (diciembre)
        int dia = calendario.get(Calendar.DAY_OF_MONTH);
        String Fecha = String.valueOf(dia) + "/" + String.valueOf(mes) + "/" + String.valueOf(año);
        this.fecha_c = Fecha;
    }

    public void ObtenerHora() {
        LocalDateTime horaActual = LocalDateTime.now();
        int hora = horaActual.getHour();
        int minuto = horaActual.getMinute();
        int segundo = horaActual.getSecond();
        String Hora_Actual = String.valueOf(hora) + ":" + String.valueOf(minuto) + ":" + String.valueOf(segundo);
        this.hora_c = Hora_Actual;
    }

    public void compLogin(String user, String pw) {
        Path();
        int c = 0;
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaUser = db.getTable("01Usuarios");
            for (Row row : tablaUser) {
                if (user.equals(row.getString("Usuario"))) {
                    c = 1;
                    if (pw.equals(row.getString("Password"))) {
                        this.usuario = row.getString("Usuario");
                        //registroLogin();
                    } else {
                        JOptionPane.showMessageDialog(null, "CONTRASEÑA INCORRECTA");
                    }
                }
            }
            if (c == 0) {
                JOptionPane.showMessageDialog(null, "USUARIO INCORRECTO");
            }
            db.close();
        } catch (Exception e) {
        }
    }

    public void registroLogin() {
        Path();
        ObtenerFechaWindows();
        ObtenerHora();
        String fec = fecha_c + "::" + hora_c;
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaConexiones = db.getTable("02Conexiones");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaConexiones) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID++;
            tablaConexiones.addRow(ultimoID, usuario, fec, "Activo");
            db.close();
        } catch (Exception e) {
        }
    }

    public void extraerConexion() {
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaConexiones = db.getTable("02Conexiones");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaConexiones) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            for (Row row : tablaConexiones) {
                if (row.getInt("ID") == ultimoID) {
                    usuario = row.getString("Usuario");
                    id = row.getInt("ID");
                    fecha = row.getString("Fecha");
                }
            }
            db.close();
        } catch (Exception e) {
        }
    }

    public void cerrarConexion(int secion) {
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaConexiones = db.getTable("02Conexiones");
            for (Row row : tablaConexiones) {
                if (secion == row.getInt("ID")) {
                    row.put("Estado", "Inactivo");
                    tablaConexiones.updateRow(row);
                }
            }
            db.close();
        } catch (Exception e) {
        }
    }

    public DefaultTableModel prueba() {
        // Crear datos de ejemplo en una matriz de String
        String[][] data = {
            {"1", "John", "Doe"},
            {"2", "Jane", "Doe"},
            {"3", "Bob", "Smith"}
        };
        // Crear un modelo de tabla
        String[] columnNames = {"ID", "Nombre", "Apellido"};
        DefaultTableModel tableModel = new DefaultTableModel(data, columnNames);
        return tableModel;
    }

    public DefaultTableModel tablaFuncionarios() {
        //int contador = 0;
        //String matriz[][];
        //matriz = new String[100][4];
        DefaultTableModel modeloTabla = new DefaultTableModel();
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
            int contador = 0;
            int cont1 = 0;
            String matriz[][];
            //ultimoID = ultimoID - 1;
            matriz = new String[ultimoID][2];
            for (Row row : tablaUsuarios) {
                if (row.getInt("ID") > 0) {
                    matriz[contador][0] = String.valueOf(row.getInt("ID"));
                    System.out.print(contador + " [" + matriz[contador][0] + "] ");
                    contador = contador + 1;
                }
            }
            for (Row row : tablaUsuarios) {
                if (row.getString("Usuario").equals("")) {
                    //
                } else {
                    System.out.print(row.getString("Usuario"));
                    matriz[cont1][1] = row.getString("Usuario");
                    System.out.print(cont1 + " [" + matriz[cont1][1] + "] ");
                    cont1 = cont1 + 1;
                }
            }
            db.close();
            System.out.println("ID:" + ultimoID);
            System.out.print(matriz[0][0]);
            System.out.print(matriz[0][1]);
            //System.out.print(matriz[1][0]);
            //System.out.print(matriz[1][1]);
            String[] columnNames = {"ID", "Funcionario"};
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

    //
    public DefaultComboBoxModel quitarEmpresas() {
        //String[] elementos = {"Elemento 1", "Elemento 2", "Elemento 3"};
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        //System.out.println("HOLA FUNCIOANRIO");
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            int contador = 0;
            Table tablaEmpresa = db.getTable("03Empresa");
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
            valores[0] = "Todos";
            contador = 1;
            for (Row row : tablaEmpresa) {
                //System.out.println("Tabla: " + row.getString("Usuario"));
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

    public void cargarEmpresas() {
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaEmpresa = db.getTable("03Empresa");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaEmpresa) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            this.idEmpresa = ultimoID;
            int f = 0;
            if (this.idEmpresa == 1) {
                for (Row row : tablaEmpresa) {
                    this.empresa1[f][0] = row.getString("Empresa");
                    this.empresa1[f][1] = row.getString("RazonSocial");
                    this.empresa1[f][2] = row.getString("RUC");
                    this.empresa1[f][3] = row.getString("Representante");
                    this.empresa1[f][4] = row.getString("Moneda");
                }
            }
            if (this.idEmpresa == 2) {
                for (Row row : tablaEmpresa) {
                    if (row.getInt("ID") == 1) {
                        this.empresa1[f][0] = row.getString("Empresa");
                        this.empresa1[f][1] = row.getString("RazonSocial");
                        this.empresa1[f][2] = row.getString("RUC");
                        this.empresa1[f][3] = row.getString("Representante");
                        this.empresa1[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 2) {
                        this.empresa2[f][0] = row.getString("Empresa");
                        this.empresa2[f][1] = row.getString("RazonSocial");
                        this.empresa2[f][2] = row.getString("RUC");
                        this.empresa2[f][3] = row.getString("Representante");
                        this.empresa2[f][4] = row.getString("Moneda");
                    }
                }
            }
            if (this.idEmpresa == 3) {
                for (Row row : tablaEmpresa) {
                    if (row.getInt("ID") == 1) {
                        this.empresa1[f][0] = row.getString("Empresa");
                        this.empresa1[f][1] = row.getString("RazonSocial");
                        this.empresa1[f][2] = row.getString("RUC");
                        this.empresa1[f][3] = row.getString("Representante");
                        this.empresa1[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 2) {
                        this.empresa2[f][0] = row.getString("Empresa");
                        this.empresa2[f][1] = row.getString("RazonSocial");
                        this.empresa2[f][2] = row.getString("RUC");
                        this.empresa2[f][3] = row.getString("Representante");
                        this.empresa2[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 3) {
                        this.empresa3[f][0] = row.getString("Empresa");
                        this.empresa3[f][1] = row.getString("RazonSocial");
                        this.empresa3[f][2] = row.getString("RUC");
                        this.empresa3[f][3] = row.getString("Representante");
                        this.empresa3[f][4] = row.getString("Moneda");
                    }
                }
            }
            if (this.idEmpresa == 4) {
                for (Row row : tablaEmpresa) {
                    if (row.getInt("ID") == 1) {
                        this.empresa1[f][0] = row.getString("Empresa");
                        this.empresa1[f][1] = row.getString("RazonSocial");
                        this.empresa1[f][2] = row.getString("RUC");
                        this.empresa1[f][3] = row.getString("Representante");
                        this.empresa1[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 2) {
                        this.empresa2[f][0] = row.getString("Empresa");
                        this.empresa2[f][1] = row.getString("RazonSocial");
                        this.empresa2[f][2] = row.getString("RUC");
                        this.empresa2[f][3] = row.getString("Representante");
                        this.empresa2[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 3) {
                        this.empresa3[f][0] = row.getString("Empresa");
                        this.empresa3[f][1] = row.getString("RazonSocial");
                        this.empresa3[f][2] = row.getString("RUC");
                        this.empresa3[f][3] = row.getString("Representante");
                        this.empresa3[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 4) {
                        this.empresa4[f][0] = row.getString("Empresa");
                        this.empresa4[f][1] = row.getString("RazonSocial");
                        this.empresa4[f][2] = row.getString("RUC");
                        this.empresa4[f][3] = row.getString("Representante");
                        this.empresa4[f][4] = row.getString("Moneda");
                    }
                }
            }
            if (this.idEmpresa == 5) {
                for (Row row : tablaEmpresa) {
                    if (row.getInt("ID") == 1) {
                        this.empresa1[f][0] = row.getString("Empresa");
                        this.empresa1[f][1] = row.getString("RazonSocial");
                        this.empresa1[f][2] = row.getString("RUC");
                        this.empresa1[f][3] = row.getString("Representante");
                        this.empresa1[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 2) {
                        this.empresa2[f][0] = row.getString("Empresa");
                        this.empresa2[f][1] = row.getString("RazonSocial");
                        this.empresa2[f][2] = row.getString("RUC");
                        this.empresa2[f][3] = row.getString("Representante");
                        this.empresa2[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 3) {
                        this.empresa3[f][0] = row.getString("Empresa");
                        this.empresa3[f][1] = row.getString("RazonSocial");
                        this.empresa3[f][2] = row.getString("RUC");
                        this.empresa3[f][3] = row.getString("Representante");
                        this.empresa3[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 4) {
                        this.empresa4[f][0] = row.getString("Empresa");
                        this.empresa4[f][1] = row.getString("RazonSocial");
                        this.empresa4[f][2] = row.getString("RUC");
                        this.empresa4[f][3] = row.getString("Representante");
                        this.empresa4[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 5) {
                        this.empresa5[f][0] = row.getString("Empresa");
                        this.empresa5[f][1] = row.getString("RazonSocial");
                        this.empresa5[f][2] = row.getString("RUC");
                        this.empresa5[f][3] = row.getString("Representante");
                        this.empresa5[f][4] = row.getString("Moneda");
                    }
                }
            }
            if (this.idEmpresa == 6) {
                for (Row row : tablaEmpresa) {
                    if (row.getInt("ID") == 1) {
                        this.empresa1[f][0] = row.getString("Empresa");
                        this.empresa1[f][1] = row.getString("RazonSocial");
                        this.empresa1[f][2] = row.getString("RUC");
                        this.empresa1[f][3] = row.getString("Representante");
                        this.empresa1[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 2) {
                        this.empresa2[f][0] = row.getString("Empresa");
                        this.empresa2[f][1] = row.getString("RazonSocial");
                        this.empresa2[f][2] = row.getString("RUC");
                        this.empresa2[f][3] = row.getString("Representante");
                        this.empresa2[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 3) {
                        this.empresa3[f][0] = row.getString("Empresa");
                        this.empresa3[f][1] = row.getString("RazonSocial");
                        this.empresa3[f][2] = row.getString("RUC");
                        this.empresa3[f][3] = row.getString("Representante");
                        this.empresa3[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 4) {
                        this.empresa4[f][0] = row.getString("Empresa");
                        this.empresa4[f][1] = row.getString("RazonSocial");
                        this.empresa4[f][2] = row.getString("RUC");
                        this.empresa4[f][3] = row.getString("Representante");
                        this.empresa4[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 5) {
                        this.empresa5[f][0] = row.getString("Empresa");
                        this.empresa5[f][1] = row.getString("RazonSocial");
                        this.empresa5[f][2] = row.getString("RUC");
                        this.empresa5[f][3] = row.getString("Representante");
                        this.empresa5[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 6) {
                        this.empresa6[f][0] = row.getString("Empresa");
                        this.empresa6[f][1] = row.getString("RazonSocial");
                        this.empresa6[f][2] = row.getString("RUC");
                        this.empresa6[f][3] = row.getString("Representante");
                        this.empresa6[f][4] = row.getString("Moneda");
                    }
                }
            }
            if (this.idEmpresa == 7) {
                for (Row row : tablaEmpresa) {
                    if (row.getInt("ID") == 1) {
                        this.empresa1[f][0] = row.getString("Empresa");
                        this.empresa1[f][1] = row.getString("RazonSocial");
                        this.empresa1[f][2] = row.getString("RUC");
                        this.empresa1[f][3] = row.getString("Representante");
                        this.empresa1[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 2) {
                        this.empresa2[f][0] = row.getString("Empresa");
                        this.empresa2[f][1] = row.getString("RazonSocial");
                        this.empresa2[f][2] = row.getString("RUC");
                        this.empresa2[f][3] = row.getString("Representante");
                        this.empresa2[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 3) {
                        this.empresa3[f][0] = row.getString("Empresa");
                        this.empresa3[f][1] = row.getString("RazonSocial");
                        this.empresa3[f][2] = row.getString("RUC");
                        this.empresa3[f][3] = row.getString("Representante");
                        this.empresa3[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 4) {
                        this.empresa4[f][0] = row.getString("Empresa");
                        this.empresa4[f][1] = row.getString("RazonSocial");
                        this.empresa4[f][2] = row.getString("RUC");
                        this.empresa4[f][3] = row.getString("Representante");
                        this.empresa4[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 5) {
                        this.empresa5[f][0] = row.getString("Empresa");
                        this.empresa5[f][1] = row.getString("RazonSocial");
                        this.empresa5[f][2] = row.getString("RUC");
                        this.empresa5[f][3] = row.getString("Representante");
                        this.empresa5[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 6) {
                        this.empresa6[f][0] = row.getString("Empresa");
                        this.empresa6[f][1] = row.getString("RazonSocial");
                        this.empresa6[f][2] = row.getString("RUC");
                        this.empresa6[f][3] = row.getString("Representante");
                        this.empresa6[f][4] = row.getString("Moneda");
                    }
                    if (row.getInt("ID") == 7) {
                        this.empresa7[f][0] = row.getString("Empresa");
                        this.empresa7[f][1] = row.getString("RazonSocial");
                        this.empresa7[f][2] = row.getString("RUC");
                        this.empresa7[f][3] = row.getString("Representante");
                        this.empresa7[f][4] = row.getString("Moneda");
                    }
                }
            }
            db.close();
        } catch (Exception e) {
        }
    }

    public void agregarEmpresa(String empresa, String rs, String ruc, String rl, String moneda) {
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaEmpresa = db.getTable("03Empresa");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaEmpresa) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID++;
            tablaEmpresa.addRow(ultimoID, empresa, rs, ruc, rl, moneda);
            db.close();
        } catch (Exception e) {
        }
    }

    public void agregarUsuario(String nombre, String rs, String telefono, String persona, String cedula, String ruc, String fecha, String barrio, String ciudad, String pais, String departamento2, String exento, String vendedor, String empresa, String nivel, String precio, String email) {
        Path();
        idVendedores(vendedor);
        sacarDepartamento(ciudad);
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaEmpresa = db.getTable("04Clientes");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaEmpresa) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ultimoID++;
            tablaEmpresa.addRow(ultimoID, nombre, rs, telefono, persona, cedula, ruc, fecha, barrio, ciudad, pais, this.departamento, exento, this.idVendedor, empresa, nivel, precio, email);
            db.close();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        agregarFechaUsuario();
    }

    public void agregarFechaUsuario() {
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaEmpresa = db.getTable("05ClientesDatos");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaEmpresa) {
                idActual = (Integer) row.get("ID");
                if (idActual > ultimoID) {
                    ultimoID = idActual;
                }
            }
            ObtenerFechaWindows();
            ultimoID++;
            tablaEmpresa.addRow(ultimoID, fecha_c, "");
            db.close();
        } catch (Exception e) {
        }
    }

    public void idVendedores(String vendedor) {
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaUser = db.getTable("01Usuarios");
            for (Row row : tablaUser) {
                if (vendedor.equals(row.getString("Usuario"))) {
                    this.idVendedor = row.getInt("ID");
                }
            }
            this.vendedorId = String.valueOf(idVendedor);
            db.close();
        } catch (Exception e) {
        }
    }

    public void sacarDepartamento(String ciudad) {
        String[] ciudades = {"Ciudad del Este", "Presidente Franco", "Hernandarias", "Minga Guazú", "Asuncion", "Doctor Juan León Mallorquín", "Doctor Raúl Peña", "Domingo Martínez de Irala", "Iruña", "Itakyry", "Juan Emilio O'Leary", "Los Cedrales", "Mbaracayú", "Minga Porá", "Naranjal", "Ñacunday", "San Alberto", "San Cristóbal", "Santa Fe del Paraná", "Santa Rita", "Santa Rosa del Monday", "Tavapy", "Yguazú", "Areguá", "Capiatá", "Fernando de la Mora", "Guarambaré", "Itá", "Itauguá", "J. Augusto Saldivar", "Lambaré", "Limpio", "Luque", "Mariano Roque Alonso", "Nueva Italia", "Ñemby", "San Antonio", "San Lorenzo", "Villa Elisa", "Villeta", "Ypacaraí", "Ypané", "3 de Febrero", "Caaguazú Carayao", "Coronel Oviedo Dr.", "Cecilio Baez", "Dr.J.Eulogio Estigarribia", "Dr.Juan Manuel Frutos Jose Domingo Ocampos", "La Pastora", "Mcal.Francisco Solano Lopez", "Nueva Londres", "Nueva Toledo", "R.I. 3 Corrales", "Raul Arsenio Oviedo", "Repatriacion", "San Joaquin", "San Jose de los Arroyos", "Santa Rosa del Mbutuy", "Simon Bolivar", "Tembiapora", "Vaqueria", "Yhu", "Arroyito", "Azote'y", "Belén", "Concepción", "Horqueta", "Loreto", "Paso Barreto", "Paso Horqueta", "San Alfredo", "San Lázaro", "San Carlos del Apa", "Sargento Jose Felix Lopez", "Yby Ya'u", "Altos", "Arroyos y Esteros", "Atyrá", "Caacupé", "Caraguatay", "Emboscada", "Eusebio Ayala", "Isla Pucú", "Itacurubí de la Cordillera", "Juan de Mena", "Loma Grande", "Mbocayaty del Yhaguy", "Nueva Colombia", "Piribebuy", "Primero de Marzo", "San Bernardino", "San José Obrero", "Santa Elena", "Tobatí", "Valenzuela", "Bella Vista Norte", "Capitán Bado", "Cerro Cora", "Karapaí", "Pedro Juan Caballero", "Zanja Pyta", "Boquerón", "Filadelfia", "Loma Plata", "Mariscal José Félix Estigarribia", "3 de Mayo", "Abai", "Buena Vista", "Caazapá", "Coronel Maciel", "Doctor Moises S. Bertoni", "Fulgencio Yegros", "General Higinio Morínigo", "San Juan Nepomuceno", "Tavaí", "Yuty", "Corpus Christi", "Curuguaty", "Gral. Francisco Caballero Álvarez", "Itanará", "Katueté", "La Paloma", "Maracaná", "Pto. Adela", "Laurel", "Nueva Esperanza", "Salto del Guaira", "Villa Ygatimí", "Yasy Cañy", "Itanará", "Yby Pyta", "Ypejhú", "Ybyrarobaná", "Coronel Martinez", "Borja", "Doctor Botrell", "Eugenio A. Garay", "Félix Pérez Cardozo", "Independencia", "Itapé", "Iturbe", "José Fassardi", "Jose Mauricio Troche", "Mbocayaty del Guairá", "Villa Ygatimí", "Natalicio Talavera", "Ñumi", "Paso Yobai", "San Salvador", "Tebicuary", "Villarrica", "Yataity", "Alto Vera", "Bella Vista", "Cambyreta", "Capitan Meza", "Carlos Antonio López", "Carmen del Parana", "Coronel Bogado", "Edelira", "Encarnación", "Fram", "General Jose Maria Delgado", "Gral. Artigas", "Hohenau", "Itapua Poty", "Jesús de Tavarangué", "Jose Leandro Oviedo", "La Paz", "Mayor Otaño", "Natalio", "Nueva Alborada", "Pirapo", "San Cosme y Damián", "San Juan del Paraná", "San Pedro del Paraná", "San Rafael del Parana", "Tomas R. Pereira", "Trinidad", "Yatytay", "Ayolas", "San Ignacio Guazú", "San Juan Bautista", "San Miguel", "San Patricio", "Santa María de Fé", "Santa Rosa Misiones", "Santiago", "Villa Florida", "Yabebyry", "Alberdi", "Cerrito", "Desmochados", "Gral. José E. Díaz", "Guazucuá", "Humaitá", "Isla Umbú", "Laureles", "Mayor José D. Martínez", "Paso de Patria", "Pilar", "San Juan Bautista del Ñeembucú", "Tacuaras", "Villa Franca", "Villa Oliva", "Villalbin", "Acahay", "Caapucú", "Carapeguá", "Escobar", "Guazucuá", "Gral. Bernardino Caballero", "La Colmena", "María Antonia", "Mbuyapey", "Paso de Patria", "Paraguarí", "Pirayú", "Quiindy", "Quyquyhó", "San Roque González de Santa Cruz", "Sapucai", "Tebicuarymí", "Yaguarón", "Ybycuí", "Ybytymí", "Benjamin Aceval", "Campo Aceval", "Gral. Jose Maria Bruguez", "José Falcón", "Nueva Asunción", "Nanawa", "Puerto Pinasco", "Tte. 1ro Manuel Irala Fernandez", "Tte. Esteban Martinez", "Villa Hayes", "25 de Diciembre", "Antequera", "Capiibary", "Choré", "Gral. Elizardo Aquino", "Gral. Resquín", "Guayaibí", "Itacurubí del Rosario", "Liberación", "Lima", "Nueva Germania", "San Estanislao", "San Pablo", "San Pedro de Ycuamandyyu", "San Vicente Pancholo", "Santa Rosa del Aguaray", "Tacuatí", "San Estanislao", "Unión", "Villa del Rosario", "Yataity del Norte", "Yrybucuá", "San José del Rosario", "Bahía Negra", "Capitán Carmelo Peralta", "Fuerte Olimpo", "Puerto Casado"};
        String[] capital = {"Asuncion"};
        String[] altoparana = {"Ciudad del Este", "Doctor Juan León Mallorquín", "Doctor Raúl Peña", "Domingo Martínez de Irala", "Hernandarias", "Iruña", "Itakyry", "Juan Emilio O'Leary", "Los Cedrales", "Mbaracayú", "Minga Guazú", "Minga Porá", "Naranjal", "Ñacunday", "Presidente Franco", "San Alberto", "San Cristóbal", "Santa Fe del Paraná", "Santa Rita", "Santa Rosa del Monday", "Tavapy", "Yguazú"};
        String[] central = {"Areguá", "Capiatá", "Fernando de la Mora", "Guarambaré", "Itá", "Itauguá", "J. Augusto Saldivar", "Lambaré", "Limpio", "Luque", "Mariano Roque Alonso", "Nueva Italia", "Ñemby", "San Antonio", "San Lorenzo", "Villa Elisa", "Villeta", "Ypacaraí", "Ypané"};
        String[] caaguazu = {"3 de Febrero", "Caaguazú Carayao", "Coronel Oviedo Dr.", "Cecilio Baez", "Dr.J.Eulogio Estigarribia", "Dr.Juan Manuel Frutos Jose Domingo Ocampos", "La Pastora", "Mcal.Francisco Solano Lopez", "Nueva Londres", "Nueva Toledo", "R.I. 3 Corrales", "Raul Arsenio Oviedo", "Repatriacion", "San Joaquin", "San Jose de los Arroyos", "Santa Rosa del Mbutuy", "Simon Bolivar", "Tembiapora", "Vaqueria", "Yhu"};
        String[] concepcion = {"Arroyito", "Azote'y", "Belén", "Concepción", "Horqueta", "Loreto", "Paso Barreto", "Paso Horqueta", "San Alfredo", "San Lázaro", "San Carlos del Apa", "Sargento Jose Felix Lopez", "Yby Ya'u"};
        String[] cordillera = {"Altos", "Arroyos y Esteros", "Atyrá", "Caacupé", "Caraguatay", "Emboscada", "Eusebio Ayala", "Isla Pucú", "Itacurubí de la Cordillera", "Juan de Mena", "Loma Grande", "Mbocayaty del Yhaguy", "Nueva Colombia", "Piribebuy", "Primero de Marzo", "San Bernardino", "San José Obrero", "Santa Elena", "Tobatí", "Valenzuela"};
        String[] amambay = {"Bella Vista Norte", "Capitán Bado", "Cerro Cora", "Karapaí", "Pedro Juan Caballero", "Zanja Pyta"};
        String[] boqueron = {"Boquerón", "Filadelfia", "Loma Plata", "Mariscal José Félix Estigarribia"};
        String[] caazapa = {"3 de Mayo", "Abai", "Buena Vista", "Caazapá", "Coronel Maciel", "Doctor Moises S. Bertoni", "Fulgencio Yegros", "General Higinio Morínigo", "San Juan Nepomuceno", "Tavaí", "Yuty"};
        String[] canindeyu = {"Corpus Christi", "Curuguaty", "Gral. Francisco Caballero Álvarez", "Itanará", "Katueté", "La Paloma", "Maracaná", "Pto. Adela", "Laurel", "Nueva Esperanza", "Salto del Guaira", "Villa Ygatimí", "Yasy Cañy", "Itanará", "Yby Pyta", "Ypejhú", "Ybyrarobaná"};
        String[] guaira = {"Coronel Martinez", "Borja", "Doctor Botrell", "Eugenio A. Garay", "Félix Pérez Cardozo", "Independencia", "Itapé", "Iturbe", "José Fassardi", "Jose Mauricio Troche", "Mbocayaty del Guairá", "Villa Ygatimí", "Natalicio Talavera", "Ñumi", "Paso Yobai", "San Salvador", "Tebicuary", "Villarrica", "Yataity"};
        String[] itapua = {"Alto Vera", "Bella Vista", "Cambyreta", "Capitan Meza", "Carlos Antonio López", "Carmen del Parana", "Coronel Bogado", "Edelira", "Encarnación", "Fram", "General Jose Maria Delgado", "Gral. Artigas", "Hohenau", "Itapua Poty", "Jesús de Tavarangué", "Jose Leandro Oviedo", "La Paz", "Mayor Otaño", "Natalio", "Nueva Alborada", "Pirapo", "San Cosme y Damián", "San Juan del Paraná", "San Pedro del Paraná", "San Rafael del Parana", "Tomas R. Pereira", "Trinidad", "Yatytay"};
        String[] misiones = {"Ayolas", "San Ignacio Guazú", "San Juan Bautista", "San Miguel", "San Patricio", "Santa María de Fé", "Santa Rosa Misiones", "Santiago", "Villa Florida", "Yabebyry"};
        String[] neembucu = {"Alberdi", "Cerrito", "Desmochados", "Gral. José E. Díaz", "Guazucuá", "Humaitá", "Isla Umbú", "Laureles", "Mayor José D. Martínez", "Paso de Patria", "Pilar", "San Juan Bautista del Ñeembucú", "Tacuaras", "Villa Franca", "Villa Oliva", "Villalbin"};
        String[] paraguari = {"Acahay", "Caapucú", "Carapeguá", "Escobar", "Guazucuá", "Gral. Bernardino Caballero", "La Colmena", "María Antonia", "Mbuyapey", "Paso de Patria", "Paraguarí", "Pirayú", "Quiindy", "Quyquyhó", "San Roque González de Santa Cruz", "Sapucai", "Tebicuarymí", "Yaguarón", "Ybycuí", "Ybytymí"};
        String[] presidentehayes = {"Benjamin Aceval", "Campo Aceval", "Gral. Jose Maria Bruguez", "José Falcón", "Nueva Asunción", "Nanawa", "Puerto Pinasco", "Tte. 1ro Manuel Irala Fernandez", "Tte. Esteban Martinez", "Villa Hayes"};
        String[] sanpedro = {"25 de Diciembre", "Antequera", "Capiibary", "Choré", "Gral. Elizardo Aquino", "Gral. Resquín", "Guayaibí", "Itacurubí del Rosario", "Liberación", "Lima", "Nueva Germania", "San Estanislao", "San Pablo", "San Pedro de Ycuamandyyu", "San Vicente Pancholo", "Santa Rosa del Aguaray", "Tacuatí", "San Estanislao", "Unión", "Villa del Rosario", "Yataity del Norte", "Yrybucuá", "San José del Rosario"};
        String[] altoparaguay = {"Bahía Negra", "Capitán Carmelo Peralta", "Fuerte Olimpo", "Puerto Casado"};

        boolean encontrado = false;
        do {
            for (String a : altoparana) {
                if (ciudad.equals(a)) {
                    departamento = "Alto Parana";
                    encontrado = true;
                    break; // Si encontramos la ciudad, salimos del bucle
                }
                for (String b : capital) {
                    if (ciudad.equals(b)) {
                        departamento = "Capital";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : central) {
                    if (ciudad.equals(c)) {
                        departamento = "Central";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : caaguazu) {
                    if (ciudad.equals(c)) {
                        departamento = "Caaguazu";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : concepcion) {
                    if (ciudad.equals(c)) {
                        departamento = "Concepcion";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : cordillera) {
                    if (ciudad.equals(c)) {
                        departamento = "Ccordillera";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : amambay) {
                    if (ciudad.equals(c)) {
                        departamento = "Amambay";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : boqueron) {
                    if (ciudad.equals(c)) {
                        departamento = "boqueron";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : caazapa) {
                    if (ciudad.equals(c)) {
                        departamento = "Caazapa";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : canindeyu) {
                    if (ciudad.equals(c)) {
                        departamento = "Canindeyu";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : guaira) {
                    if (ciudad.equals(c)) {
                        departamento = "Guaira";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : itapua) {
                    if (ciudad.equals(c)) {
                        departamento = "Itapua";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : misiones) {
                    if (ciudad.equals(c)) {
                        departamento = "Misiones";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : neembucu) {
                    if (ciudad.equals(c)) {
                        departamento = "Ñeembucu";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : paraguari) {
                    if (ciudad.equals(c)) {
                        departamento = "Paraguari";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : presidentehayes) {
                    if (ciudad.equals(c)) {
                        departamento = "Presidente Hayes";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : sanpedro) {
                    if (ciudad.equals(c)) {
                        departamento = "San Pedro";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
                for (String c : altoparaguay) {
                    if (ciudad.equals(c)) {
                        departamento = "Alto Paraguay";
                        encontrado = true;
                        break; // Si encontramos la ciudad, salimos del bucle
                    }
                }
            }
        } while (encontrado = false);
        System.out.println("Depar: " + departamento);
    }

    public DefaultComboBoxModel quitarCiudades() {
        //String[] elementos = {"Elemento 1", "Elemento 2", "Elemento 3"};
        String[] ciudades = {"Ciudad del Este", "Presidente Franco", "Hernandarias", "Minga Guazú", "Asuncion", "Doctor Juan León Mallorquín", "Doctor Raúl Peña", "Domingo Martínez de Irala", "Iruña", "Itakyry", "Juan Emilio O'Leary", "Los Cedrales", "Mbaracayú", "Minga Porá", "Naranjal", "Ñacunday", "San Alberto", "San Cristóbal", "Santa Fe del Paraná", "Santa Rita", "Santa Rosa del Monday", "Tavapy", "Yguazú", "Areguá", "Capiatá", "Fernando de la Mora", "Guarambaré", "Itá", "Itauguá", "J. Augusto Saldivar", "Lambaré", "Limpio", "Luque", "Mariano Roque Alonso", "Nueva Italia", "Ñemby", "San Antonio", "San Lorenzo", "Villa Elisa", "Villeta", "Ypacaraí", "Ypané", "3 de Febrero", "Caaguazú Carayao", "Coronel Oviedo Dr.", "Cecilio Baez", "Dr.J.Eulogio Estigarribia", "Dr.Juan Manuel Frutos Jose Domingo Ocampos", "La Pastora", "Mcal.Francisco Solano Lopez", "Nueva Londres", "Nueva Toledo", "R.I. 3 Corrales", "Raul Arsenio Oviedo", "Repatriacion", "San Joaquin", "San Jose de los Arroyos", "Santa Rosa del Mbutuy", "Simon Bolivar", "Tembiapora", "Vaqueria", "Yhu", "Arroyito", "Azote'y", "Belén", "Concepción", "Horqueta", "Loreto", "Paso Barreto", "Paso Horqueta", "San Alfredo", "San Lázaro", "San Carlos del Apa", "Sargento Jose Felix Lopez", "Yby Ya'u", "Altos", "Arroyos y Esteros", "Atyrá", "Caacupé", "Caraguatay", "Emboscada", "Eusebio Ayala", "Isla Pucú", "Itacurubí de la Cordillera", "Juan de Mena", "Loma Grande", "Mbocayaty del Yhaguy", "Nueva Colombia", "Piribebuy", "Primero de Marzo", "San Bernardino", "San José Obrero", "Santa Elena", "Tobatí", "Valenzuela", "Bella Vista Norte", "Capitán Bado", "Cerro Cora", "Karapaí", "Pedro Juan Caballero", "Zanja Pyta", "Boquerón", "Filadelfia", "Loma Plata", "Mariscal José Félix Estigarribia", "3 de Mayo", "Abai", "Buena Vista", "Caazapá", "Coronel Maciel", "Doctor Moises S. Bertoni", "Fulgencio Yegros", "General Higinio Morínigo", "San Juan Nepomuceno", "Tavaí", "Yuty", "Corpus Christi", "Curuguaty", "Gral. Francisco Caballero Álvarez", "Itanará", "Katueté", "La Paloma", "Maracaná", "Pto. Adela", "Laurel", "Nueva Esperanza", "Salto del Guaira", "Villa Ygatimí", "Yasy Cañy", "Itanará", "Yby Pyta", "Ypejhú", "Ybyrarobaná", "Coronel Martinez", "Borja", "Doctor Botrell", "Eugenio A. Garay", "Félix Pérez Cardozo", "Independencia", "Itapé", "Iturbe", "José Fassardi", "Jose Mauricio Troche", "Mbocayaty del Guairá", "Villa Ygatimí", "Natalicio Talavera", "Ñumi", "Paso Yobai", "San Salvador", "Tebicuary", "Villarrica", "Yataity", "Alto Vera", "Bella Vista", "Cambyreta", "Capitan Meza", "Carlos Antonio López", "Carmen del Parana", "Coronel Bogado", "Edelira", "Encarnación", "Fram", "General Jose Maria Delgado", "Gral. Artigas", "Hohenau", "Itapua Poty", "Jesús de Tavarangué", "Jose Leandro Oviedo", "La Paz", "Mayor Otaño", "Natalio", "Nueva Alborada", "Pirapo", "San Cosme y Damián", "San Juan del Paraná", "San Pedro del Paraná", "San Rafael del Parana", "Tomas R. Pereira", "Trinidad", "Yatytay", "Ayolas", "San Ignacio Guazú", "San Juan Bautista", "San Miguel", "San Patricio", "Santa María de Fé", "Santa Rosa Misiones", "Santiago", "Villa Florida", "Yabebyry", "Alberdi", "Cerrito", "Desmochados", "Gral. José E. Díaz", "Guazucuá", "Humaitá", "Isla Umbú", "Laureles", "Mayor José D. Martínez", "Paso de Patria", "Pilar", "San Juan Bautista del Ñeembucú", "Tacuaras", "Villa Franca", "Villa Oliva", "Villalbin", "Acahay", "Caapucú", "Carapeguá", "Escobar", "Guazucuá", "Gral. Bernardino Caballero", "La Colmena", "María Antonia", "Mbuyapey", "Paso de Patria", "Paraguarí", "Pirayú", "Quiindy", "Quyquyhó", "San Roque González de Santa Cruz", "Sapucai", "Tebicuarymí", "Yaguarón", "Ybycuí", "Ybytymí", "Benjamin Aceval", "Campo Aceval", "Gral. Jose Maria Bruguez", "José Falcón", "Nueva Asunción", "Nanawa", "Puerto Pinasco", "Tte. 1ro Manuel Irala Fernandez", "Tte. Esteban Martinez", "Villa Hayes", "25 de Diciembre", "Antequera", "Capiibary", "Choré", "Gral. Elizardo Aquino", "Gral. Resquín", "Guayaibí", "Itacurubí del Rosario", "Liberación", "Lima", "Nueva Germania", "San Estanislao", "San Pablo", "San Pedro de Ycuamandyyu", "San Vicente Pancholo", "Santa Rosa del Aguaray", "Tacuatí", "San Estanislao", "Unión", "Villa del Rosario", "Yataity del Norte", "Yrybucuá", "San José del Rosario", "Bahía Negra", "Capitán Carmelo Peralta", "Fuerte Olimpo", "Puerto Casado"};
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        modelo = new DefaultComboBoxModel<>(ciudades);

        return modelo;
    }

    public String colocarEmpresa(String usuario) {
        String emp = "";
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaUser = db.getTable("01Usuarios");
            for (Row row : tablaUser) {
                if (usuario.equals(row.getString("Usuario"))) {
                    emp = row.getString("Empresa");
                }
            }
            db.close();
        } catch (Exception e) {
        }
        this.empresa = emp;
        return emp;
    }

    public DefaultTableModel tablaClientes() {
        DefaultTableModel modeloTabla = new DefaultTableModel();
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaClientes = db.getTable("04Clientes");
            Table tablaClientesDatos = db.getTable("05ClientesDatos");
            int ultimoID = 0;
            int idActual;
            for (Row row : tablaClientes) {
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
            //ultimoID = ultimoID - 1;
            matriz = new String[ultimoID][4];
            for (Row row : tablaClientes) {
                if (row.getInt("ID") > 0) {
                    matriz[contador][0] = String.valueOf(row.getInt("ID"));
                    System.out.print(contador + " [" + matriz[contador][0] + "] ");
                    contador = contador + 1;
                }
            }
            for (Row row : tablaClientes) {
                System.out.print(row.getString("Nombre"));
                matriz[cont1][1] = row.getString("Nombre");
                System.out.print(cont1 + " [" + matriz[cont1][1] + "] ");
                cont1 = cont1 + 1;
            }
            for (Row row : tablaClientesDatos) {
                System.out.print(row.getString("Cadastro"));
                matriz[cont2][2] = row.getString("Cadastro");
                System.out.print(cont2 + " [" + matriz[cont2][2] + "] ");
                cont2 = cont2 + 1;
            }
            for (Row row : tablaClientesDatos) {
                System.out.print(row.getString("UltMov"));
                matriz[cont3][3] = row.getString("UltMov");
                System.out.print(cont3 + " [" + matriz[cont3][3] + "] ");
                cont3 = cont3 + 1;

            }
            db.close();
            String[] columnNames = {"ID", "Cliente", "Registro", "Ultimo Movimiento"};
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

    public String condicion() {
        String variable = "";
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaCondicion = db.getTable("06Condicion");
            for (Row row : tablaCondicion) {
                variable = row.getString("Condicion");
            }
            db.close();
        } catch (Exception e) {
        }
        return variable;
    }

    public String cambiarCondicion(String hola) {
        String variable = "";
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaCondicion = db.getTable("06Condicion");
            for (Row row : tablaCondicion) {
                row.put("Condicion", hola);
                tablaCondicion.updateRow(row);
            }
            //
            db.close();
        } catch (Exception e) {
        }
        return variable;
    }

    public void espCargo(int linea) {
        Path();
        try {
            String dbFilePath = this.path;
            File dbFile = new File(dbFilePath);
            Database db = DatabaseBuilder.open(dbFile);
            Table tablaCondicion = db.getTable("07Cargos");
            for (Row row : tablaCondicion) {
                if (row.getInt("ID") == linea) {
                    this.cargo = row.getString("Cargo");
                    this.funcionarios = row.getString("Funcionarios");
                    this.acceso = row.getString("Accesos");
                }
            }
            db.close();
        } catch (Exception e) {
        }
        System.out.println("Cargo: " + cargo);
        System.out.println("Funcionarios: " + funcionarios);
        System.out.println("Accesos: " + acceso);

    }
}
