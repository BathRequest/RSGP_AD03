package com.rsgp.fp.dam.ad.ejercicio03;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VueloDAO {

    private static final String INSERT =
            "INSERT INTO VUELOS (COD_VUELO, HORA_SALIDA, DESTINO, PROCEDENCIA, PLAZAS_FUMADOR, " +
            "PLAZAS_NO_FUMADOR, PLAZAS_TURISTA, PLAZAS_PRIMERA) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SELECT_BY_ID =
            "SELECT COD_VUELO, HORA_SALIDA, DESTINO, PROCEDENCIA, PLAZAS_FUMADOR, PLAZAS_NO_FUMADOR, " +
            "PLAZAS_TURISTA, PLAZAS_PRIMERA FROM VUELOS WHERE COD_VUELO = ?";
    private static final String UPDATE =
            "UPDATE VUELOS SET HORA_SALIDA = ?, DESTINO = ?, PROCEDENCIA = ?, PLAZAS_FUMADOR = ?, " +
            "PLAZAS_NO_FUMADOR = ?, PLAZAS_TURISTA = ?, PLAZAS_PRIMERA = ? WHERE COD_VUELO = ?";
    private static final String DELETE =
            "DELETE FROM VUELOS WHERE COD_VUELO = ?";

    /** Inserta un vuelo. Devuelve true si se insertó. */
    public boolean insert(Vuelo v) throws SQLException {
        try (Connection con = ProveedorConexion.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT)) {
            ps.setString(1, v.getCodVuelo());
            ps.setString(2, v.getHoraSalida());
            ps.setString(3, v.getDestino());
            ps.setString(4, v.getProcedencia());
            ps.setInt(5, v.getPlazasFumador());
            ps.setInt(6, v.getPlazasNoFumador());
            ps.setInt(7, v.getPlazasTurista());
            ps.setInt(8, v.getPlazasPrimera());
            return ps.executeUpdate() == 1;
        }
    }

    /** Busca por clave primaria (codVuelo). Devuelve null si no existe. */
    public Vuelo buscar(String codVuelo) throws SQLException {
        try (Connection con = ProveedorConexion.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)) {
            ps.setString(1, codVuelo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    /** Actualiza todos los campos salvo la clave codVuelo. */
    public boolean update(Vuelo v) throws SQLException {
        try (Connection con = ProveedorConexion.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE)) {
            ps.setString(1, v.getHoraSalida());
            ps.setString(2, v.getDestino());
            ps.setString(3, v.getProcedencia());
            ps.setInt(4, v.getPlazasFumador());
            ps.setInt(5, v.getPlazasNoFumador());
            ps.setInt(6, v.getPlazasTurista());
            ps.setInt(7, v.getPlazasPrimera());
            ps.setString(8, v.getCodVuelo());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(String codVuelo) throws SQLException {
        try (Connection con = ProveedorConexion.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE)) {
            ps.setString(1, codVuelo);
            return ps.executeUpdate() == 1;
        }
    }

    private Vuelo mapear(ResultSet rs) throws SQLException {
        return new Vuelo(
                rs.getString("COD_VUELO"),
                rs.getString("HORA_SALIDA"),
                rs.getString("DESTINO"),
                rs.getString("PROCEDENCIA"),
                rs.getInt("PLAZAS_FUMADOR"),
                rs.getInt("PLAZAS_NO_FUMADOR"),
                rs.getInt("PLAZAS_TURISTA"),
                rs.getInt("PLAZAS_PRIMERA"));
    }
}
