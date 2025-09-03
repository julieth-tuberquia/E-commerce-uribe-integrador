package com.example.EcomerceUribe.modelos;

import java.time.LocalDate;

public class Pedido {
    //Intger id
    private Integer id;
    //Integer montoTotal
    private  Integer montoTotal;
    //LocalDate fechaCreacion
    private LocalDate fechaCreacion;
    //LocalDate fechaEntrega
    private LocalDate getFechaCreacionEntrega;
    //Integer costoEnvio
    private Integer costoEnvio;

    public Pedido(Integer id) {
        this.id = id;
    }

    public Pedido(Integer id, Integer montoTotal, LocalDate fechaCreacion, LocalDate getFechaCreacionEntrega, Integer costoEnvio) {
        this.id = id;
        this.montoTotal = montoTotal;
        this.fechaCreacion = fechaCreacion;
        this.getFechaCreacionEntrega = getFechaCreacionEntrega;
        this.costoEnvio = costoEnvio;
    }
}
