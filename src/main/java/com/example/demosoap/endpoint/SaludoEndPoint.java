package com.example.demosoap.endpoint;

import com.example.demosoap.wsdl.GetSaludoRequest;
import com.example.demosoap.wsdl.GetSaludoResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class SaludoEndPoint {

    private static final String NAMESPACE_URI = "http://example.com/saludo";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getSaludoRequest")
    @ResponsePayload
    public GetSaludoResponse saludar(@RequestPayload GetSaludoRequest request) {
        GetSaludoResponse response = new GetSaludoResponse();

        if (request.getNombre() != null && request.getNombre().matches(".*\\d.*")) {
            response.setMensaje("El nombre no debe contener numeros.");
            return response;
        }

        if (request.getEdad() != null && request.getEdad() <= 0) {
            response.setMensaje("La edad debe ser mayor que 0.");
            return response;
        }

        if (request.getCorreo() != null && !request.getCorreo().isBlank() && !request.getCorreo().contains("@")) {
            response.setMensaje("El correo no es valido.");
            return response;
        }

        StringBuilder mensaje = new StringBuilder();

        if (request.getNombre() != null && !request.getNombre().isBlank()) {
            mensaje.append("Hola ").append(request.getNombre());
        } else {
            mensaje.append("Datos recibidos");
        }

        if (request.getEdad() != null) {
            mensaje.append(mensaje.length() > 0 ? ", edad: " : "edad: ").append(request.getEdad());
        }

        if (request.getCorreo() != null && !request.getCorreo().isBlank()) {
            mensaje.append(mensaje.length() > 0 ? ", correo: " : "correo: ").append(request.getCorreo());
        }

        response.setMensaje(mensaje.toString());
        return response;
    }
}