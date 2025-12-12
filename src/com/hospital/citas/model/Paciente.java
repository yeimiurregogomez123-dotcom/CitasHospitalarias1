package com.hospital.citas.model;

public class Paciente {

    private int idPaciente;
    private String documento;
    private String nombre;
    private String telefono;
    private String correo;

    public Paciente() {}

    public Paciente(int idPaciente, String documento, String nombre, String telefono, String correo) {
        this.idPaciente = idPaciente;
        this.documento = documento;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    public int getIdPaciente() { return idPaciente; }
    public void setIdPaciente(int idPaciente) { this.idPaciente = idPaciente; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
