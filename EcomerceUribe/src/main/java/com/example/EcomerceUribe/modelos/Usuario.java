package com.example.EcomerceUribe.modelos;

import com.example.EcomerceUribe.ayudas.EstadosUsuario;
import com.example.EcomerceUribe.ayudas.TipoDocumento;
import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table (name = "usuario")
public class Usuario {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
@Column(name = "name",nullable = false, unique = false, length = 50)
    private String nombres;
    @Column(name = "email",nullable = false, unique = true, length = 50)
    private String correo;
    @Column(name = "password",nullable = false, unique = false, length = 10)
    private String contarseña;
@Enumerated(EnumType.STRING)
@Column(name = "status", nullable = false, unique = false)
    private EstadosUsuario estado;

@Column(name="date")
    private LocalDate fechaNacimiento;
@Enumerated(EnumType.STRING)
@Column(name = "idType")
    private TipoDocumento tipoDocumento;
@Column(name="document")
    private String documento;

    public Usuario(Integer id) {
        this.id = id;
    }

    public Usuario(Integer id, String nombres, String correo, String contarseña, EstadosUsuario estado, LocalDate fechaNacimiento, TipoDocumento tipoDocumento, String documento) {
        this.id = id;
        this.nombres = nombres;
        this.correo = correo;
        this.contarseña = contarseña;
        this.estado = estado;
        this.fechaNacimiento = fechaNacimiento;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContarseña() {
        return contarseña;
    }

    public void setContarseña(String contarseña) {
        this.contarseña = contarseña;
    }

    public EstadosUsuario getEstado() {
        return estado;
    }

    public void setEstado(EstadosUsuario estado) {
        this.estado = estado;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }
}
