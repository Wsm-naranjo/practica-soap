package com.example.demosoap.wsdl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "getSaludoResponse", namespace = "http://example.com/saludo")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetSaludoResponse {

    @XmlElement(required = true)
    private String mensaje;

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}