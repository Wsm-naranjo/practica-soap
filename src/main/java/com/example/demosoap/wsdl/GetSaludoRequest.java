package com.example.demosoap.wsdl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "getSaludoRequest", namespace = "http://example.com/saludo")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetSaludoRequest {

    @XmlElement(name = "nombre", namespace = "http://example.com/saludo", required = true)
    private String nombre;

    @XmlElement(name = "edad", namespace = "http://example.com/saludo", required = true)
    private Integer edad;

    @XmlElement(name = "correo", namespace = "http://example.com/saludo", required = true)
    private String correo;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}