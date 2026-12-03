package com.lubiasystem.medeord.clases;

import java.util.Arrays;

public class MetodosInternos {
    // 1. BURBUJA
    public static ResultadoOrdenamiento burbuja(int[] datosOriginales) {
        int[] arr = Arrays.copyOf(datosOriginales, datosOriginales.length);
        StringBuilder pasos = new StringBuilder("=== MÉTODO BURBUJA ===\n");
        long inicio = System.nanoTime();

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean huboCambio = false;
            pasos.append("Pasada ").append(i + 1).append(": ");
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    huboCambio = true;
                }
            }
            pasos.append(Arrays.toString(arr)).append("\n");
            if (!huboCambio) break;
        }

        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        return new ResultadoOrdenamiento(arr, pasos.toString(), tiempoMs);
    }

    // 2. QUICKSORT
    public static ResultadoOrdenamiento quickSort(int[] datosOriginales) {
        int[] arr = Arrays.copyOf(datosOriginales, datosOriginales.length);
        StringBuilder pasos = new StringBuilder("=== MÉTODO QUICKSORT ===\n");
        long inicio = System.nanoTime();

        quickSortRecursivo(arr, 0, arr.length - 1, pasos);

        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        return new ResultadoOrdenamiento(arr, pasos.toString(), tiempoMs);
    }

    private static void quickSortRecursivo(int[] arr, int bajo, int alto, StringBuilder pasos) {
        if (bajo < alto) {
            int pi = particion(arr, bajo, alto, pasos);
            quickSortRecursivo(arr, bajo, pi - 1, pasos);
            quickSortRecursivo(arr, pi + 1, alto, pasos);
        }
    }

    private static int particion(int[] arr, int bajo, int alto, StringBuilder pasos) {
        int pivote = arr[alto];
        int i = (bajo - 1);
        for (int j = bajo; j < alto; j++) {
            if (arr[j] <= pivote) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[alto];
        arr[alto] = temp;

        pasos.append("Pivote [").append(pivote).append("] -> ").append(Arrays.toString(arr)).append("\n");
        return i + 1;
    }

    // 3. RADIX
    public static ResultadoOrdenamiento radixSort(int[] datosOriginales) {
        int[] arr = Arrays.copyOf(datosOriginales, datosOriginales.length);
        StringBuilder pasos = new StringBuilder("=== MÉTODO RADIX SORT ===\n");
        long inicio = System.nanoTime();

        if (arr.length > 0) {
            int max = Arrays.stream(arr).max().getAsInt();
            int exp = 1;
            int pasada = 1;
            while (max / exp > 0) {
                countingSortPorDigito(arr, exp);
                pasos.append("Dígito (exp ").append(exp).append(") - Pasada ").append(pasada++)
                        .append(": ").append(Arrays.toString(arr)).append("\n");
                exp *= 10;
            }
        }

        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        return new ResultadoOrdenamiento(arr, pasos.toString(), tiempoMs);
    }

    private static void countingSortPorDigito(int[] arr, int exp) {
        int n = arr.length;
        int[] salida = new int[n];
        int[] conteo = new int[10];

        for (int j : arr) conteo[(j / exp) % 10]++;
        for (int i = 1; i < 10; i++) conteo[i] += conteo[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            int indice = (arr[i] / exp) % 10;
            salida[conteo[indice] - 1] = arr[i];
            conteo[indice]--;
        }
        System.arraycopy(salida, 0, arr, 0, n);
    }

    // 4. SHELLSORT
    public static ResultadoOrdenamiento shellSort(int[] datosOriginales) {
        int[] arr = Arrays.copyOf(datosOriginales, datosOriginales.length);
        StringBuilder pasos = new StringBuilder("=== MÉTODO SHELLSORT ===\n");
        long inicio = System.nanoTime();

        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }
            pasos.append("Brecha (gap = ").append(gap).append("): ").append(Arrays.toString(arr)).append("\n");
        }

        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0;
        return new ResultadoOrdenamiento(arr, pasos.toString(), tiempoMs);
    }
}