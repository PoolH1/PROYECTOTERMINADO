package Clase;

import java.util.Date;

/**
 * Clase que representa la relación entre Cliente y Producto
 * Registra qué productos ha comprado cada cliente
 */
public class ClienteProducto {
    private int idRelacion;
    private String codCliente;
    private String nombreCliente;
    private String codProducto;
    private String nombreProducto;
    private boolean productoFavorito;
    private int totalComprado;
    private Date fechaPrimeraCompra;
    private String observaciones;
    private String estado;

    // Constructor completo
    public ClienteProducto(int idRelacion, String codCliente, String nombreCliente,
                          String codProducto, String nombreProducto, 
                          boolean productoFavorito, int totalComprado,
                          Date fechaPrimeraCompra, String observaciones, String estado) {
        this.idRelacion = idRelacion;
        this.codCliente = codCliente;
        this.nombreCliente = nombreCliente;
        this.codProducto = codProducto;
        this.nombreProducto = nombreProducto;
        this.productoFavorito = productoFavorito;
        this.totalComprado = totalComprado;
        this.fechaPrimeraCompra = fechaPrimeraCompra;
        this.observaciones = observaciones;
        this.estado = estado;
    }

    // Constructor simplificado para insertar
    public ClienteProducto(String codCliente, String codProducto, 
                          boolean productoFavorito, int totalComprado) {
        this.codCliente = codCliente;
        this.codProducto = codProducto;
        this.productoFavorito = productoFavorito;
        this.totalComprado = totalComprado;
        this.estado = "Activo";
        this.fechaPrimeraCompra = new Date();
    }

    // Getters y Setters
    public int getIdRelacion() {
        return idRelacion;
    }

    public void setIdRelacion(int idRelacion) {
        this.idRelacion = idRelacion;
    }

    public String getCodCliente() {
        return codCliente;
    }

    public void setCodCliente(String codCliente) {
        this.codCliente = codCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(String codProducto) {
        this.codProducto = codProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public boolean isProductoFavorito() {
        return productoFavorito;
    }

    public void setProductoFavorito(boolean productoFavorito) {
        this.productoFavorito = productoFavorito;
    }

    public int getTotalComprado() {
        return totalComprado;
    }

    public void setTotalComprado(int totalComprado) {
        this.totalComprado = totalComprado;
    }

    public Date getFechaPrimeraCompra() {
        return fechaPrimeraCompra;
    }

    public void setFechaPrimeraCompra(Date fechaPrimeraCompra) {
        this.fechaPrimeraCompra = fechaPrimeraCompra;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Métodos de negocio
    public String getEtiquetaFavorito() {
        return productoFavorito ? "★ Favorito" : "";
    }

    @Override
    public String toString() {
        return "Cliente: " + nombreCliente + 
               " | Producto: " + nombreProducto + 
               " | Comprado: " + totalComprado + " veces" +
               (productoFavorito ? " ★" : "");
    }
}