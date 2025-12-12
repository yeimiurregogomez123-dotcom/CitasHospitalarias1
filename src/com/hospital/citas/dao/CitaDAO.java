package com.hospital.citas.dao;

import com.hospital.citas.model.Cita;
import com.hospital.citas.util.ConexionBD;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    // INSERTAR cita
    public void insertarCita(Cita cita) throws SQLException {
        String sql = "INSERT INTO citas (id_paciente, id_medico, fecha_cita, hora_cita, motivo, estado) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cita.getIdPaciente());
            stmt.setInt(2, cita.getIdMedico());
            stmt.setDate(3, Date.valueOf(cita.getFecha()));
            stmt.setTime(4, Time.valueOf(cita.getHora()));
            stmt.setString(5, cita.getMotivo());
            stmt.setString(6, cita.getEstado());

            stmt.executeUpdate();
        }
    }

    // CONSULTAR todas las citas
    public List<Cita> listarCitas() throws SQLException {
        List<Cita> lista = new ArrayList<>();

        String sql = "SELECT * FROM citas";

        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cita c = new Cita();
                c.setIdCita(rs.getInt("id_cita"));
                c.setIdPaciente(rs.getInt("id_paciente"));
                c.setIdMedico(rs.getInt("id_medico"));
                c.setFecha(rs.getDate("fecha_cita").toLocalDate());
                c.setHora(rs.getTime("hora_cita").toLocalTime());
                c.setMotivo(rs.getString("motivo"));
                c.setEstado(rs.getString("estado"));
                lista.add(c);
            }
        }

        return lista;
    }

    // ACTUALIZAR cita
    public void actualizarCita(Cita cita) throws SQLException {
        String sql = "UPDATE citas SET id_paciente = ?, id_medico = ?, fecha_cita = ?, hora_cita = ?, " +
                     "motivo = ?, estado = ? WHERE id_cita = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cita.getIdPaciente());
            stmt.setInt(2, cita.getIdMedico());
            stmt.setDate(3, Date.valueOf(cita.getFecha()));
            stmt.setTime(4, Time.valueOf(cita.getHora()));
            stmt.setString(5, cita.getMotivo());
            stmt.setString(6, cita.getEstado());
            stmt.setInt(7, cita.getIdCita());

            stmt.executeUpdate();
        }
    }

    // ELIMINAR cita
    public void eliminarCita(int idCita) throws SQLException {
        String sql = "DELETE FROM citas WHERE id_cita = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCita);
            stmt.executeUpdate();
        }
    }
}
