package com.lubiasystem.medeord.clases;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MetodosExternos {

    // 1. INTERCALACIÓN (Divide en 2 bloques ordenados y los intercala)
    public static ResultadoOrdenamiento intercalacion(int[] datosOriginales) {
        int[] arr = Arrays.copyOf(datosOriginales, datosOriginales.length);
        StringBuilder pasos = new StringBuilder("=== MÉTODO INTERCALACIÓN ===\n");
        long inicio = System.nanoTime();

        int mitad = arr.length / 2;
        int[] bloque1 = Arrays.copyOfRange(arr, 0, mitad);
        int[] bloque2 = Arrays.copyOfRange(arr, mitad, arr.length);

        Arrays.sort(bloque1);
        Arrays.sort(bloque2);
        pasos.append("Archivo F1 ordenado: ").append(Arrays.toString(bloque1)).append("\n");
        pasos.append("Archivo F2 ordenado: ").append(Arrays.toString(bloque2)).append("\n");

        int i = 0, j = 0, k = 0;
        while (i < bloque1.length && j < bloque2.length) {
            if (bloque1[i] <= bloque2[j]) {
                arr[k++] = bloque1[i++];7
            } else {
                arr[k++] = bloque2[j++];
            }
        }
        while (i < bloque1.length) arr[k++] = bloque1[i++];
        while (j < bloque2.length) arr[k++] = bloque2[j++];

        pasos.append("Intercalación final: ").append(Arrays.toString(arr)).append("\n");

        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        return new ResultadoOrdenamiento(arr, pasos.toString(), tiempoMs);
    }

    // 2. MEZCLA DIRECTA (Merge Sort iterativo por bloques)
    public static ResultadoOrdenamiento mezclaDirecta(int[] datosOriginales) {
        int[] arr = Arrays.copyOf(datosOriginales, datosOriginales.length);
        StringBuilder pasos = new StringBuilder("=== MÉTODO MEZCLA DIRECTA ===\n");
        long inicio = System.nanoTime();

        int n = arr.length;
        for (int tamBloque = 1; tamBloque < n; tamBloque *= 2) {
            for (int izq = 0; izq < n - 1; izq += 2 * tamBloque) {
                int medio = Math.min(izq + tamBloque - 1, n - 1);
                int der = Math.min(izq + 2 * tamBloque - 1, n - 1);
                fusionar(arr, izq, medio, der);
            }
            pasos.append("Sub-bloques tamaño ").append(tamBloque).append(": ")
                    .append(Arrays.toString(arr)).append("\n");
        }

        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        return new ResultadoOrdenamiento(arr, pasos.toString(), tiempoMs);
    }

    // 3. MEZCLA NATURAL (Detecta secuencias ya ordenadas)
    public static ResultadoOrdenamiento mezclaNatural(int[] datosOriginales) {
        int[] arr = Arrays.copyOf(datosOriginales, datosOriginales.length);
        StringBuilder pasos = new StringBuilder("=== MÉTODO MEZCLA NATURAL ===\n");
        long inicio = System.nanoTime();

        int n = arr.length;
        boolean ordenado = false;
        int pasada = 1;

        while (!ordenado && n > 1) {
            List<Integer> inicios = new ArrayList<>();
            inicios.add(0);
            for (int i = 1; i < n; i++) {
                if (arr[i] < arr[i - 1]) {
                    inicios.add(i);
                }
            }

            if (inicios.size() <= 1) {
                ordenado = true;
            } else {
                for (int i = 0; i < inicios.size() - 1; i += 2) {
                    int izq = inicios.get(i);
                    int medio = inicios.get(i + 1) - 1;
                    int der = (i + 2 < inicios.size()) ? inicios.get(i + 2) - 1 : n - 1;
                    fusionar(arr, izq, medio, der);
                }
                pasos.append("Pasada natural ").append(pasada++).append(": ")
                        .append(Arrays.toString(arr)).append("\n");
            }
        }

        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        return new ResultadoOrdenamiento(arr, pasos.toString(), tiempoMs);
    }

    private static void fusionar(int[] arr, int izq, int medio, int der) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;
        int[] L = new int[n1];
        int[] R = new int[n2];

        System.arraycopy(arr, izq, L, 0, n1);
        System.arraycopy(arr, medio + 1, R, 0, n2);

        int i = 0, j = 0, k = izq;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
}