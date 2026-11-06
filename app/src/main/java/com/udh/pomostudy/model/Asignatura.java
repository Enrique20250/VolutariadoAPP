package com.udh.pomostudy.model;
public class Asignatura {
    private final int id;
    private final String nombre;
    private final String tipo;
    private final String prioridad;
    private final String objetivo;
    private final int metaMinutos;
    private final int minutosDedicados;
    public Asignatura(int id, String nombre, String tipo, String prioridad,
                      String objetivo, int metaMinutos, int minutosDedicados) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.prioridad = prioridad;
        this.objetivo = objetivo;
        this.metaMinutos = metaMinutos;
        this.minutosDedicados = minutosDedicados;
    }
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public String getPrioridad() { return prioridad; }
    public String getObjetivo() { return objetivo; }
    public int getMetaMinutos() { return metaMinutos; }
    public int getMinutosDedicados() { return minutosDedicados; }
    public int getProgreso() {
        if (metaMinutos <= 0) {
            return 0;
        }
        int porcentaje = minutosDedicados * 100 / metaMinutos;
        return Math.min(porcentaje, 100);
    }
}
