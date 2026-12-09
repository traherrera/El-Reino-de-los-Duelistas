package com.example.el_reino_de_los_duelistas.model;

import java.util.List;

public class CartaGradeada extends CartaColeccionable {
    public static final String TIPO = "Carta Gradeada";
    public static final List<String> CERTIFICADORAS_VALIDAS = List.of("PSA", "Beckett", "CGC");

    private String empresaCertificadora;
    private int calificacion;

    public CartaGradeada(String codigoSku, String nombre, String franquicia, String idioma,
                         double precioBase, String estado, Proveedor proveedor,
                         String empresaCertificadora, int calificacion) {
        super(codigoSku, nombre, franquicia, idioma, precioBase, estado, proveedor);
        setEmpresaCertificadora(empresaCertificadora);
        setCalificacion(calificacion);
    }

    @Override
    public String getTipo() { return TIPO; }

    @Override
    public double calcularPrecioFinal() {
        double mult = calificacion == 10 ? 1.5 : calificacion == 9 ? 1.25 : calificacion >= 7 ? 1.05 : 0.85;
        return aplicarDescuentoSobre(getPrecioBase() * mult);
    }

    public String getEmpresaCertificadora() { return empresaCertificadora; }
    public void setEmpresaCertificadora(String empresaCertificadora) {
        if (!CERTIFICADORAS_VALIDAS.contains(empresaCertificadora)) {
            throw new IllegalArgumentException("Certificadora inválida.");
        }
        this.empresaCertificadora = empresaCertificadora;
    }

    public int getCalificacion() { return calificacion; }
    public void setCalificacion(int calificacion) {
        if (calificacion < 1 || calificacion > 10) {
            throw new IllegalArgumentException("Calificación debe estar entre 1 y 10.");
        }
        this.calificacion = calificacion;
    }
}

