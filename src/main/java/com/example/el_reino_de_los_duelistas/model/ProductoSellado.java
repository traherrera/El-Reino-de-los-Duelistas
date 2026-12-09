package com.example.el_reino_de_los_duelistas.model;

import java.util.List;

public class ProductoSellado extends CartaColeccionable {
    public static final String TIPO = "Producto Sellado";
    public static final List<String> FORMATOS_VALIDOS = List.of(
            "Sobre individual", "Mazo preconstruido", "Caja de sobres");

    private String formato;
    private int cantidadCartas;

    public ProductoSellado(String codigoSku, String nombre, String franquicia, String idioma,
                           double precioBase, String estado, Proveedor proveedor,
                           String formato, int cantidadCartas) {
        super(codigoSku, nombre, franquicia, idioma, precioBase, estado, proveedor);
        setFormato(formato);
        setCantidadCartas(cantidadCartas);
    }

    @Override
    public String getTipo() { return TIPO; }

    @Override
    public double calcularPrecioFinal() {
        double recargo = "Caja de sobres".equals(formato) ? 1.05 : 1.0;
        return aplicarDescuentoSobre(getPrecioBase() * recargo);
    }

    public String getFormato() { return formato; }
    public void setFormato(String formato) {
        if (!FORMATOS_VALIDOS.contains(formato)) {
            throw new IllegalArgumentException("Formato inválido.");
        }
        this.formato = formato;
    }

    public int getCantidadCartas() { return cantidadCartas; }
    public void setCantidadCartas(int cantidadCartas) {
        if (cantidadCartas < 5 || cantidadCartas > 360) {
            throw new IllegalArgumentException("Cantidad de cartas debe estar entre 5 y 360.");
        }
        this.cantidadCartas = cantidadCartas;
    }
}