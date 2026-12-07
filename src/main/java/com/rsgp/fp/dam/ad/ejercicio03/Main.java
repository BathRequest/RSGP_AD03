package com.rsgp.fp.dam.ad.ejercicio03;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        mostrarInfoBaseDatos();
        mostrarInfoTablaPasajeros();
        infoPasajerosPorVuelo("AV-DC9-233");
        insertarVuelo("SA-123-RT", "12:00", "Albacete", "Las Palmas", 70, 110,140,40);
        eliminarVuelo("SA-123-RT");

        //Se inserta de nuevo para modificar posteriormente las plazas fumador a no fumador
        insertarVuelo("SA-123-RT", "12:00", "Albacete", "Las Palmas", 70, 110,140,40);
        modificarVuelo(new Vuelo("SA-123-RT", "12:00", "Albacete", "Las Palmas", 0, 180,140,40));

        //Se elimina el vuelo para evitar errores en sucesivas ejecuciones, ya que daría error por violar la restricción de clave primaria
        eliminarVuelo("SA-123-RT");
    }

    //Mostrar información de la base de datos en general y de sus tablas.
    private static void mostrarInfoBaseDatos() {
        try(Connection conexion = ProveedorConexion.getConnection()) {
            System.out.println("=== INFORMACIÓN DE LA BASE DE DATOS ===");
            System.out.println("URL de la base de datos: " + conexion.getMetaData().getURL());
            System.out.println("Proveedor de la base de datos: " + conexion.getMetaData().getDatabaseProductName());
            System.out.println("Nombre del esquema: " + conexion.getSchema());
            System.out.println("Nombre de la base de datos: " + conexion.getCatalog());
        } catch (SQLException e) {
            System.err.println("Ha ocurrido algún error al conectar con la base de datos" + e.getMessage());
        }

        try(Connection conexion = ProveedorConexion.getConnection()) {
            System.out.println("Tablas de la BD:");
            ResultSet rs = conexion.getMetaData().getTables("defaultdb", "public",null, null);
            while (rs.next()) {
                System.out.println("- " + rs.getString("TABLE_NAME"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void mostrarInfoTablaPasajeros() {
        PasajeroDAO pasajeroDAO = new PasajeroDAO();
        System.out.println("===== INFORMACIÓN DE LA TABLA PASAJEROS =====");

        try {
            String formato = "%-12s %-12s %-12s %-12s%n";
            System.out.printf(formato, "NUM", "COD_VUELO", "TIPO_PLAZA", "FUMADOR");
            for (Pasajero p : pasajeroDAO.listarTodos()) {
                System.out.printf(formato, p.getNum(), p.getCodVuelo(), p.getTipoPlaza(), p.getFumador());
            }
        } catch (SQLException e) {
            System.err.println("Ha ocurrido algún error al consultar los pasajeros: " + e.getMessage());
        }
    }

    private static void infoPasajerosPorVuelo(String codVuelo) {
        PasajeroDAO pasajeroDAO = new PasajeroDAO();
        System.out.println("===== PASAJEROS DEL VUELO " + codVuelo + " =====");

        try {
            List<Pasajero> pasajeros = pasajeroDAO.listarPorVuelo(codVuelo);
            if (pasajeros.isEmpty()) {
                System.out.println("No hay pasajeros en el vuelo " + codVuelo);
                return;
            }
            String formato = "%-12s %-12s %-12s %-12s%n";
            System.out.printf(formato, "NUM", "COD_VUELO", "TIPO_PLAZA", "FUMADOR");
            for (Pasajero p : pasajeros) {
                System.out.printf(formato, p.getNum(), p.getCodVuelo(), p.getTipoPlaza(), p.getFumador());
            }
        } catch (SQLException e) {
            System.err.println("Ha ocurrido algún error al consultar los pasajeros del vuelo: " + e.getMessage());
        }
    }

    private static void insertarVuelo(String codVuelo, String horaSalida, String destino, String procedencia,
                                      int plazasFumador, int plazasNoFumador, int plazasTurista, int plazasPrimera) {
        VueloDAO vueloDAO = new VueloDAO();
        Vuelo vuelo = new Vuelo(codVuelo, horaSalida, destino, procedencia,
                plazasFumador, plazasNoFumador, plazasTurista, plazasPrimera);

        try {
            if (vueloDAO.insert(vuelo)) {
                System.out.println("Vuelo " + codVuelo + " insertado correctamente.");
            } else {
                System.out.println("No se ha insertado el vuelo " + codVuelo);
            }
        } catch (SQLException e) {
            System.err.println("Ha ocurrido algún error al insertar el vuelo: " + e.getMessage());
        }
    }

    private static void eliminarVuelo(String codVuelo) {
        VueloDAO vueloDAO = new VueloDAO();
        try {
            if (vueloDAO.delete(codVuelo)) {
                System.out.println("Vuelo " + codVuelo + " eliminado correctamente.");
            } else {
                System.out.println("No se ha eliminado el vuelo " + codVuelo);
            }
        } catch (SQLException e) {
            System.err.println("Ha ocurrido algún error al eliminar el vuelo: " + e.getMessage());
        }
    }

    private static void modificarVuelo(Vuelo vuelo){
        VueloDAO vueloDAO = new VueloDAO();
        try {
            System.out.println("===== ANTES DE LA MODIFICACIÓN =====");
            mostrarVuelo(vueloDAO.buscar(vuelo.getCodVuelo()));

            if (vueloDAO.update(vuelo)) {
                System.out.println("Vuelo " + vuelo.getCodVuelo() + " modificado correctamente.");
                System.out.println("===== DESPUÉS DE LA MODIFICACIÓN =====");
                mostrarVuelo(vueloDAO.buscar(vuelo.getCodVuelo()));
            } else {
                System.out.println("No se ha modificado el vuelo " + vuelo.getCodVuelo());
            }
        } catch (SQLException e) {
            System.err.println("Ha ocurrido algún error al modificar el vuelo: " + e.getMessage());
        }
    }

    private static void mostrarVuelo(Vuelo v) {
        if (v == null) {
            System.out.println("El vuelo no existe.");
            return;
        }
        System.out.println("Código de vuelo: " + v.getCodVuelo());
        System.out.println("Hora de salida: " + v.getHoraSalida());
        System.out.println("Destino: " + v.getDestino());
        System.out.println("Procedencia: " + v.getProcedencia());
        System.out.println("Plazas fumador: " + v.getPlazasFumador());
        System.out.println("Plazas no fumador: " + v.getPlazasNoFumador());
        System.out.println("Plazas turista: " + v.getPlazasTurista());
        System.out.println("Plazas primera: " + v.getPlazasPrimera());
    }



}