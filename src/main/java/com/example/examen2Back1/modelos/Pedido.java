package com.example.examen2Back1.modelos;

import jakarta.persistence.*;

@Entity
@Table(name="Pedido")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 50, nullable = false)
    private Long idCliente;
    @Column(length = 50, nullable = false)
    private Long idEmpleado;
    @Column(length = 50, nullable = false)
    private Long idComic;
    @Column(length = 50, nullable = false)
    private Integer cantidad;
    @Column(length = 50, nullable = false)
    private Double precioUnitario;
    @Column(length = 50, nullable = false)
    private Double total;
    @Column(length = 50, nullable = false)
    private String fechaPedido;
    @Column(length = 50, nullable = false)
    private String metodoPago;
    @Column(length = 50, nullable = false)
    private String estado;
    @Column(length = 50, nullable = false)
    private String comentarios;

    public Pedido() {
    }

    public Pedido(Long id, Long idCliente, Long idEmpleado, Long idComic, Integer cantidad, Double precioUnitario, Double total, String fechaPedido, String metodoPago, String estado, String comentarios) {
        this.id = id;
        this.idCliente = idCliente;
        this.idEmpleado = idEmpleado;
        this.idComic = idComic;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = total;
        this.fechaPedido = fechaPedido;
        this.metodoPago = metodoPago;
        this.estado = estado;
        this.comentarios = comentarios;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public Long getIdComic() {
        return idComic;
    }

    public void setIdComic(Long idComic) {
        this.idComic = idComic;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(Double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(String fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }
}
