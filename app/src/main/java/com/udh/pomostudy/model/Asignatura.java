package com.udh.pomostudy.model;
public class Asignatura {
    private final int id;
    private final String nombre;
    private final String tipo;        // Asignatura o Proyecto
    private final String prioridad;   // Alta, Media o Baja
    private final boolean recordatorio;
    private int minutosAcumulados;
    public Asignatura(int id, String nombre, String tipo, String prioridad, boolean recordatorio) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.prioridad = prioridad;
        this.recordatorio = recordatorio;
        this.minutosAcumulados = 0;
    }
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public String getPrioridad() { return prioridad; }
    public boolean isRecordatorio() { return recordatorio; }
    public int getMinutosAcumulados() { return minutosAcumulados; }
    public void sumarMinutos(int minutos) {
        minutosAcumulados += minutos;
    }
}