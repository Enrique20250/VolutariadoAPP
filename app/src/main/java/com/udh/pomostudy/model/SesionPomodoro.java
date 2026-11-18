package com.udh.pomostudy.model;

public class SesionPomodoro {
    private final int id;
    private final Objetivo objetivo;
    private final String tema;
    private final int pomodoros;
    private final int trabajoMin;
    private final int descansoMin;
    private final boolean sonido;
    private boolean finalizada;
    private boolean completa;
    private int minutosReales;
    public SesionPomodoro(int id, Objetivo objetivo, String tema, int pomodoros,
                          int trabajoMin, int descansoMin, boolean sonido) {
        this.id = id;
        this.objetivo = objetivo;
        this.tema = tema;
        this.pomodoros = pomodoros;
        this.trabajoMin = trabajoMin;
        this.descansoMin = descansoMin;
        this.sonido = sonido;
        this.finalizada = false;
        this.completa = false;
        this.minutosReales = 0;
    }
    public SesionPomodoro(int id, Objetivo objetivo, String tema, int pomodoros,
                          int trabajoMin, int descansoMin, boolean sonido,
                          boolean finalizada, boolean completa, int minutosReales) {
        this.id = id;
        this.objetivo = objetivo;
        this.tema = tema;
        this.pomodoros = pomodoros;
        this.trabajoMin = trabajoMin;
        this.descansoMin = descansoMin;
        this.sonido = sonido;
        this.finalizada = finalizada;
        this.completa = completa;
        this.minutosReales = minutosReales;
    }
    public int getId() { return id; }
    public Objetivo getObjetivo() { return objetivo; }
    public String getTema() { return tema; }
    public int getPomodoros() { return pomodoros; }
    public int getTrabajoMin() { return trabajoMin; }
    public int getDescansoMin() { return descansoMin; }
    public boolean isSonido() { return sonido; }
    public boolean isFinalizada() { return finalizada; }
    public boolean isCompleta() { return completa; }
    public int getMinutosReales() { return minutosReales; }
    public int getMinutosPlanificados() {
        return pomodoros * trabajoMin;
    }
    public void finalizar(int minutos, boolean completa) {
        this.finalizada = true;
        this.completa = completa;
        this.minutosReales = minutos;
        objetivo.sumarMinutos(minutos);
    }
}