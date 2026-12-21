package org.clinicaOdontologico.logic.models;

import java.util.Date;

public class Responsable extends Persona{
    private int id_responsable;
    private String tipo_repo;
    
    public Responsable() {
    }
    
    public Responsable(String dni, String nombre, String apellido, String telefono, String direccion, Date fecha_nac,
            int id_responsable, String tipo_repo) {
        super(dni, nombre, apellido, telefono, direccion, fecha_nac);
        this.id_responsable = id_responsable;
        this.tipo_repo = tipo_repo;
    }

    public int getId_responsable() {
        return id_responsable;
    }

    public void setId_responsable(int id_responsable) {
        this.id_responsable = id_responsable;
    }

    public String getTipo_repo() {
        return tipo_repo;
    }

    public void setTipo_repo(String tipo_repo) {
        this.tipo_repo = tipo_repo;
    }

    


}
