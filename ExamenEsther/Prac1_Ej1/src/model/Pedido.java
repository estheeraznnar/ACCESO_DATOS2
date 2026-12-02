package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    String id_pedido;
    String cliente;
    String categoria;
    double importe;
    String estado;
    List<String> articulos = new ArrayList<>();

    public Pedido() {
    }

    public Pedido(String id_pedido, String cliente, String categoria, double importe, String estado, List<String> articulos) {
        this.id_pedido = id_pedido;
        this.cliente = cliente;
        this.categoria = categoria;
        this.importe = importe;
        this.estado = estado;
        this.articulos = articulos;
    }

    public String getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(String id_pedido) {
        this.id_pedido = id_pedido;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<String> getArticulos() {
        return articulos;
    }

    public void setArticulos(List<String> articulos) {
        this.articulos = articulos;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id_pedido='" + id_pedido + '\'' +
                ", cliente='" + cliente + '\'' +
                ", categoria='" + categoria + '\'' +
                ", importe=" + importe +
                ", estado='" + estado + '\'' +
                ", articulos=" + articulos +
                '}';
    }
}
