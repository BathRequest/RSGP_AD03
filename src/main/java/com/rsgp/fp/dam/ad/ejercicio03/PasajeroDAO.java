package com.rsgp.fp.dam.ad.ejercicio03;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PasajeroDAO {

    private static final String SELECT_ALL =
            "SELECT NUM, COD_VUELO, TIPO_PLAZA, FUMADOR FROM PASAJEROS ORDER BY COD_VUELO, NUM";
    private static final String SELECT_BY_VUELO =
            "SELECT NUM, COD_VUELO, TIPO_PLAZA, FUMADOR FROM PASAJEROS WHERE COD_VUELO = ? ORDER BY NUM";

    public List<Pasajero> listarTodos() throws SQLException {
        List<Pasajero> lista = new ArrayList<>();
        try (Connection con = ProveedorConexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(SELECT_ALL)) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public List<Pasajero> listarPorVuelo(String codVuelo) throws SQLException {
        List<Pasajero> lista = new ArrayList<>();
        try (Connection con = ProveedorConexion.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_VUELO)) {
            ps.setString(1, codVuelo);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }
        return lista;
    }

    private Pasajero mapear(ResultSet rs) throws SQLException {
        return new Pasajero(
                rs.getInt("NUM"),
                rs.getString("COD_VUELO"),
                rs.getString("TIPO_PLAZA"),
                rs.getString("FUMADOR"));
    }
}
