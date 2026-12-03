package com.lubiasystem.medeord.controller;

import com.lubiasystem.medeord.clases.MetodosExternos;
import com.lubiasystem.medeord.clases.MetodosInternos;
import com.lubiasystem.medeord.clases.ResultadoOrdenamiento;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class OrdenamientoController {
    @FXML private TextField txtIngresoManual;
    @FXML private ComboBox<String> cmbRango;
    @FXML private TextArea txtNumerosAgregados;
    @FXML private TextArea txtProcedimiento;
    @FXML private TextArea txtResultado;
    @FXML private Label lblTiempo;
    @FXML private Label lblMensajes;
    @FXML private Label lblCantidadDatos;

    private final List<Integer> listaNumeros = new ArrayList<>();

    @FXML
    public void initialize() {
        cmbRango.getItems().addAll(
                "10 números (1 - 100)",
                "25 números (1 - 500)",
                "50 números (1 - 1000)",
                "100 números (1 - 5000)"
        );
    }
    @FXML
    private void onAgregarManual() {
        String entrada = txtIngresoManual.getText().trim();
        if (entrada.isEmpty()) {
            mostrarMensaje("Ingresa al menos un número.", true);
            return;
        }

        // Permite ingresar uno o varios números separados por coma o espacio
        String[] partes = entrada.split("[,\\s]+");
        int agregados = 0;
        for (String parte : partes) {
            try {
                int num = Integer.parseInt(parte);
                if (num < 0) {
                    mostrarMensaje("Solo números positivos (Radix requiere >= 0).", true);
                    return;
                }
                listaNumeros.add(num);
                agregados++;
            } catch (NumberFormatException e) {
                mostrarMensaje("Dato inválido: '" + parte + "'", true);
                return;
            }
        }
        txtIngresoManual.clear();
        actualizarVistaDatos();
        mostrarMensaje("Se agregaron " + agregados + " dato(s) correctamente.", false);
    }

    @FXML
    private void onGenerarRango() {
        String seleccion = cmbRango.getValue();
        if (seleccion == null) {
            mostrarMensaje("Selecciona un rango primero.", true);
            return;
        }

        int cantidad = 10;
        int maxValor = 100;

        if (seleccion.startsWith("25")) { cantidad = 25; maxValor = 500; }
        else if (seleccion.startsWith("50")) { cantidad = 50; maxValor = 1000; }
        else if (seleccion.startsWith("100")) { cantidad = 100; maxValor = 5000; }

        Random rand = new Random();
        for (int i = 0; i < cantidad; i++) {
            listaNumeros.add(rand.nextInt(maxValor) + 1);
        }

        actualizarVistaDatos();
        mostrarMensaje("Generados " + cantidad + " números aleatorios.", false);
    }

    // --- BOTONES MÉTODOS INTERNOS ---
    @FXML private void onBurbuja() { ejecutarMetodo("Burbuja"); }
    @FXML private void onQuickSort() { ejecutarMetodo("QuickSort"); }
    @FXML private void onRadix() { ejecutarMetodo("Radix"); }
    @FXML private void onShellSort() { ejecutarMetodo("ShellSort"); }

    // --- BOTONES MÉTODOS EXTERNOS ---
    @FXML private void onIntercalacion() { ejecutarMetodo("Intercalación"); }
    @FXML private void onMezclaDirecta() { ejecutarMetodo("Mezcla Directa"); }
    @FXML private void onMezclaNatural() { ejecutarMetodo("Mezcla Natural"); }

    private void ejecutarMetodo(String nombreMetodo) {
        if (listaNumeros.isEmpty()) {
            mostrarMensaje("Error: Agrega números antes de ordenar.", true);
            return;
        }

        int[] datos = listaNumeros.stream().mapToInt(Integer::intValue).toArray();
        ResultadoOrdenamiento res = switch (nombreMetodo) {
            case "Burbuja" -> MetodosInternos.burbuja(datos);
            case "QuickSort" -> MetodosInternos.quickSort(datos);
            case "Radix" -> MetodosInternos.radixSort(datos);
            case "ShellSort" -> MetodosInternos.shellSort(datos);
            case "Intercalación" -> MetodosExternos.intercalacion(datos);
            case "Mezcla Directa" -> MetodosExternos.mezclaDirecta(datos);
            case "Mezcla Natural" -> MetodosExternos.mezclaNatural(datos);
            default -> null;
        };

        if (res != null) {
            lblTiempo.setText(String.format("%.3f ms", res.getTiempoMs()));
            txtProcedimiento.setText(res.getProcedimiento());
            txtResultado.setText(Arrays.stream(res.getArregloOrdenado())
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining(", ")));
            mostrarMensaje("Ordenado con " + nombreMetodo + " exitosamente.", false);
        }
    }
    @FXML
    private void onLimpiar() {
        listaNumeros.clear();
        txtIngresoManual.clear();
        txtNumerosAgregados.clear();
        txtProcedimiento.clear();
        txtResultado.clear();
        lblTiempo.setText("0.000 ms");
        lblCantidadDatos.setText("0");
        cmbRango.getSelectionModel().clearSelection();
        mostrarMensaje("Esperando selección de método...", false);
    }

    @FXML
    private void onRegresar() {
        Platform.exit();
    }

    private void actualizarVistaDatos() {
        lblCantidadDatos.setText(String.valueOf(listaNumeros.size()));
        String texto = listaNumeros.stream()
                .map(String::valueOf)
                .collect(Collectors.joining("  |  "));
        txtNumerosAgregados.setText(texto);
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensajes.setText(texto);
        if (esError) {
            lblMensajes.setStyle("-fx-text-fill: #ff5555; -fx-font-weight: bold;");
        } else {
            lblMensajes.setStyle("-fx-text-fill: #50fa7b; -fx-font-weight: bold;");
        }
    }
}