package com.hospital.citas.app;

import com.hospital.citas.dao.CitaDAO;
import com.hospital.citas.model.Cita;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class AplicacionCitas {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CitaDAO citaDAO = new CitaDAO();

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE CITAS HOSPITALARIAS ===");
            System.out.println("1. Insertar cita");
            System.out.println("2. Listar citas");
            System.out.println("3. Actualizar cita");
            System.out.println("4. Eliminar cita");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(scanner.nextLine());

            try {
                switch (opcion) {
                    case 1:
                        insertarCita();
                        break;
                    case 2:
                        listarCitas();
                        break;
                    case 3:
                        actualizarCita();
                        break;
                    case 4:
                        eliminarCita();
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (SQLException e) {
                System.out.println("Error en la base de datos: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private static void insertarCita() throws SQLException {
        System.out.print("ID Paciente: ");
        int idPaciente = Integer.parseInt(scanner.nextLine());

        System.out.print("ID Médico: ");
        int idMedico = Integer.parseInt(scanner.nextLine());

        System.out.print("Fecha (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(scanner.nextLine());

        System.out.print("Hora (HH:MM): ");
        LocalTime hora = LocalTime.parse(scanner.nextLine() + ":00");

        System.out.print("Motivo de la cita: ");
        String motivo = scanner.nextLine();

        System.out.print("Estado (Programada / Cancelada / Atendida): ");
        String estado = scanner.nextLine();

        Cita cita = new Cita(0, idPaciente, idMedico, fecha, hora, motivo, estado);
        citaDAO.insertarCita(cita);

        System.out.println("✔ Cita registrada correctamente.");
    }

    private static void listarCitas() throws SQLException {
        List<Cita> citas = citaDAO.listarCitas();
        System.out.println("\n=== LISTA DE CITAS REGISTRADAS ===");

        for (Cita c : citas) {
            System.out.println("ID: " + c.getIdCita()
                    + " | Paciente: " + c.getIdPaciente()
                    + " | Médico: " + c.getIdMedico()
                    + " | Fecha: " + c.getFecha()
                    + " | Hora: " + c.getHora()
                    + " | Motivo: " + c.getMotivo()
                    + " | Estado: " + c.getEstado());
        }
    }

    private static void actualizarCita() throws SQLException {
        System.out.print("ID de la cita a actualizar: ");
        int idCita = Integer.parseInt(scanner.nextLine());

        System.out.print("Nuevo ID Paciente: ");
        int idPaciente = Integer.parseInt(scanner.nextLine());

        System.out.print("Nuevo ID Médico: ");
        int idMedico = Integer.parseInt(scanner.nextLine());

        System.out.print("Nueva Fecha (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(scanner.nextLine());

        System.out.print("Nueva Hora (HH:MM): ");
        LocalTime hora = LocalTime.parse(scanner.nextLine() + ":00");

        System.out.print("Nuevo Motivo: ");
        String motivo = scanner.nextLine();

        System.out.print("Nuevo Estado: ");
        String estado = scanner.nextLine();

        Cita cita = new Cita(idCita, idPaciente, idMedico, fecha, hora, motivo, estado);
        citaDAO.actualizarCita(cita);

        System.out.println("✔ Cita actualizada correctamente.");
    }

    private static void eliminarCita() throws SQLException {
        System.out.print("ID de la cita a eliminar: ");
        int idCita = Integer.parseInt(scanner.nextLine());

        citaDAO.eliminarCita(idCita);
        System.out.println("✔ Cita eliminada correctamente.");
    }
}
