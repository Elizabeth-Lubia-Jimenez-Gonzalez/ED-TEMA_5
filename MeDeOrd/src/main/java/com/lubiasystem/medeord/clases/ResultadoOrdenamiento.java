package com.lubiasystem.medeord.clases;

public class ResultadoOrdenamiento {
    private final int[] arregloOrdenado;
    private final String procedimiento;
    private final double tiempoMs;

    public ResultadoOrdenamiento(int[] arregloOrdenado, String procedimiento, double tiempoMs) {
        this.arregloOrdenado = arregloOrdenado;
        this.procedimiento = procedimiento;
        this.tiempoMs = tiempoMs;
    }

    public int[] getArregloOrdenado() {
        return arregloOrdenado;
    }

    public String getProcedimiento() {
        return procedimiento;
    }

    public double getTiempoMs() {
        return tiempoMs;
    }
}
