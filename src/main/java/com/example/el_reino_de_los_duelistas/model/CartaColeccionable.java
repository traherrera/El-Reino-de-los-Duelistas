package com.example.el_reino_de_los_duelistas.model;

import java.util.List;

public abstract class CartaColeccionable implements Promocionable {
    public static final List<String> FRANQUICIAS_VALIDAS = List.of("Magic", "Pokémon", "Yu-Gi-Oh!");
    public static final List<String> IDIOMAS_VALIDOS = List.of("Español", "Inglés", "Japonés");
    public static final List<String> ESTADOS_VALIDOS = List.of("En revisión", "Disponible", "Reservada", "Vendida");

    private int id;
    private String codigoSku;
    private String nombre;
    private String franquicia;
    private String idioma;
    private double precioBase;
    private String estado;
    private double porcentajeDescuento;
    private Proveedor proveedor;

    protected CartaColeccionable(String codigoSku, String nombre, String franquicia, String idioma,
                                 double precioBase, String estado, Proveedor proveedor) {
        setCodigoSku(codigoSku);
        setNombre(nombre);
        setFranquicia(franquicia);
        setIdioma(idioma);
        setPrecioBase(precioBase);
        setEstado(estado);
        setProveedor(proveedor);
    }

    public abstract String getTipo();

    public abstract double calcularPrecioFinal();

    @Override
    public void aplicarDescuentoPromocional(double porcentajeDescuento) {
        if (porcentajeDescuento < 0 || porcentajeDescuento > 90) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 90.");
        }
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    protected double aplicarDescuentoSobre(double monto) {
        return monto * (1.0 - (porcentajeDescuento / 100.0));
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCodigoSku() { return codigoSku; }

    public void setCodigoSku(String codigoSku) {
        if (codigoSku == null || !codigoSku.trim().matches("[A-Z]{3}-\\d{4}")) {
            throw new IllegalArgumentException("SKU inválido (formato AAA-0000).");
        }
        this.codigoSku = codigoSku.trim();
    }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public String getFranquicia() { return franquicia; }

    public void setFranquicia(String franquicia) {
        if (!FRANQUICIAS_VALIDAS.contains(franquicia)) {
            throw new IllegalArgumentException("Franquicia inválida.");
        }
        this.franquicia = franquicia;
    }

    public String getIdioma() { return idioma; }

    public void setIdioma(String idioma) {
        if (!IDIOMAS_VALIDOS.contains(idioma)) {
            throw new IllegalArgumentException("Idioma inválido.");
        }
        this.idioma = idioma;
    }

    public double getPrecioBase() { return precioBase; }

    public void setPrecioBase(double precioBase) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException("El precio base debe ser mayor a 0.");
        }
        this.precioBase = precioBase;
    }

    public String getEstado() { return estado; }

    public void setEstado(String estado) {
        if (!ESTADOS_VALIDOS.contains(estado)) {
            throw new IllegalArgumentException("Estado inválido.");
        }
        this.estado = estado;
    }

    public Proveedor getProveedor() { return proveedor; }

    public void setProveedor(Proveedor proveedor) {
        if (proveedor == null) {
            throw new IllegalArgumentException("El proveedor es obligatorio.");
        }
        this.proveedor = proveedor;
    }
}