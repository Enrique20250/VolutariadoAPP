package com.udh.pomostudy.model;
public class Objetivo {
    private final int id;
    private final Asignatura asignatura;
    private final String descripcion;
    private final int metaMinutos;
    private int minutosDedicados;

    public Objetivo(
            int id,
            Asignatura asignatura,
            String descripcion,
            int metaMinutos
    ) {
        this.id = id;
        this.asignatura = asignatura;
        this.descripcion = descripcion;
        this.metaMinutos = metaMinutos;
        this.minutosDedicados = 0;
    }
    public Objetivo(
            int id,
            Asignatura asignatura,
            String descripcion,
            int metaMinutos,
            int minutosDedicados
    ) {
        this.id = id;
        this.asignatura = asignatura;
        this.descripcion = descripcion;
        this.metaMinutos = metaMinutos;
        this.minutosDedicados = minutosDedicados;
    }
    public int getId() {
        return id;
    }
    public Asignatura getAsignatura() {
        return asignatura;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public int getMetaMinutos() {
        return metaMinutos;
    }
    public int getMinutosDedicados() {
        return minutosDedicados;
    }
    public void sumarMinutos(int minutos) {
        minutosDedicados += minutos;
        asignatura.sumarMinutos(minutos);
    }
    public int getProgreso() {
        if (metaMinutos <= 0) {
            return 0;
        }
        return Math.min(
                minutosDedicados * 100 / metaMinutos,
                100
        );
    }
    public String getEtiqueta() {
        return asignatura.getNombre() + " - " + descripcion;
    }
}