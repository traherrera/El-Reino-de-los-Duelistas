package com.example.el_reino_de_los_duelistas.model;

import java.util.List;

public class CartaIndividual extends CartaColeccionable {
    public static final String TIPO = "Carta Individual";
    public static final List<String> CONDICIONES_VALIDAS = List.of("Nueva", "Casi nueva", "Usada", "Dañada");
    public static final List<String> ACABADOS_VALIDOS = List.of("Normal", "Especial", "Full Art");

    private String condicionFisica;
    private String acabado;

    public CartaIndividual(String codigoSku, String nombre, String franquicia, String idioma,
                           double precioBase, String estado, Proveedor proveedor,
                           String condicionFisica, String acabado) {
        super(codigoSku, nombre, franquicia, idioma, precioBase, estado, proveedor);
        setCondicionFisica(condicionFisica);
        setAcabado(acabado);
    }

    @Override
    public String getTipo() { return TIPO; }

    @Override
    public double calcularPrecioFinal() {
        double fCond = switch (condicionFisica) {
            case "Nueva" -> 1.0;
            case "Casi nueva" -> 0.85;
            case "Usada" -> 0.65;
            default -> 0.35;
        };
        double fAcab = switch (acabado) {
            case "Full Art" -> 1.25;
            case "Especial" -> 1.15;
            default -> 1.0;
        };
        return aplicarDescuentoSobre(getPrecioBase() * fCond * fAcab);
    }

    public String getCondicionFisica() { return condicionFisica; }
    public void setCondicionFisica(String condicionFisica) {
        if (!CONDICIONES_VALIDAS.contains(condicionFisica)) {
            throw new IllegalArgumentException("Condición física inválida.");
        }
        this.condicionFisica = condicionFisica;
    }

    public String getAcabado() { return acabado; }
    public void setAcabado(String acabado) {
        if (!ACABADOS_VALIDOS.contains(acabado)) {
            throw new IllegalArgumentException("Acabado inválido.");
        }
        this.acabado = acabado;
    }
}
