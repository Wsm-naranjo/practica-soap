# Demo SOAP

Proyecto Spring Boot con un servicio SOAP para enviar datos de una persona y responder con un mensaje de saludo.

## Requisitos

- Java 21 o superior.
- Gradle.
- Postman o SoapUI para probar el servicio.

## Ejecutar el proyecto

```bash
./gradlew bootRun
```

En Windows también puedes usar:

```bash
gradlew.bat bootRun
```

## URL del WSDL

Cuando la aplicación esté levantada, el WSDL se expone en:

```text
http://localhost:8080/ws/saludos.wsdl
```

El endpoint SOAP queda disponible en:

```text
http://localhost:8080/ws
```

## Probar en Postman

1. Crea una petición nueva.
2. Cambia el método a `POST`.
3. Usa esta URL:

```text
http://localhost:8080/ws
```

4. En Headers agrega:

- `Content-Type: text/xml`
- `SOAPAction:` vacío si Postman te lo pide

5. En Body selecciona `raw` y pega uno de los ejemplos XML de abajo.

## Aclaración sobre get y set

En SOAP no se usa `GET` de HTTP para enviar estos datos. La prueba se hace con `POST` y el XML va en el body.

- `getNombre`, `getEdad` y `getCorreo` son los métodos Java para leer datos.
- `setNombre`, `setEdad` y `setCorreo` se usan en Java para construir la respuesta o asignar valores dentro del endpoint.
- Si quisieras un servicio con otra acción, por ejemplo un `set`, tendrías que crear otra operación SOAP en el endpoint y su elemento correspondiente en el XSD.

## Como hice el extra

La practica original era el servicio SOAP basico. El extra que agregue fue una validacion simple para que el servicio no acepte datos incorrectos.

El flujo quedo asi:

1. El XSD define el request con `nombre`, `edad` y `correo`.
2. El endpoint recibe esos datos desde SOAP.
3. Primero valida:
   - que `nombre` no tenga numeros,
   - que `edad` sea mayor que 0 si se envia,
   - que `correo` tenga el simbolo `@` si se envia.
4. Si algo falla, responde con un mensaje claro.
5. Si todo esta bien, arma el saludo solo con los datos que llegaron, sin poner `null` cuando un campo no se envio.

Esto se hizo con codigo sencillo, usando `if` normales y `StringBuilder`, para que sea facil de explicar en clase.

## Que hago con el WSDL

La URL `http://localhost:8080/ws/saludos.wsdl` se usa para ver o consultar el contrato del servicio.

- Esa URL normalmente se abre con `GET` en el navegador o en Postman si solo quieres ver el WSDL.
- El servicio SOAP real no se prueba con esa URL.
- Para enviar datos, usas `POST` a `http://localhost:8080/ws` y mandas el XML en el body.

En resumen:

- `saludos.wsdl` = consultar el contrato.
- `/ws` = enviar la peticion SOAP.

## Ejemplo completo

Este es el caso normal, enviando nombre, edad y correo:

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:sal="http://example.com/saludo">
   <soapenv:Header/>
   <soapenv:Body>
      <sal:getSaludoRequest>
         <sal:nombre>Juan Perez</sal:nombre>
         <sal:edad>25</sal:edad>
         <sal:correo>juan@gmail.com</sal:correo>
      </sal:getSaludoRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

Respuesta esperada:

```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:getSaludoResponse xmlns:ns2="http://example.com/saludo">
         <mensaje>Hola Juan Perez, edad: 25, correo: juan@gmail.com</mensaje>
      </ns2:getSaludoResponse>
   </soap:Body>
</soap:Envelope>
```

## Variaciones de envío

Con la configuración actual del XSD, los 3 campos son obligatorios. Si quieres enviar solo 1 o 2 datos, debes marcar esos elementos como opcionales en el XSD y en las clases Java.

### Solo nombre

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:sal="http://example.com/saludo">
   <soapenv:Header/>
   <soapenv:Body>
      <sal:getSaludoRequest>
         <sal:nombre>Juan Perez</sal:nombre>
      </sal:getSaludoRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### Nombre y edad

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:sal="http://example.com/saludo">
   <soapenv:Header/>
   <soapenv:Body>
      <sal:getSaludoRequest>
         <sal:nombre>Juan Perez</sal:nombre>
         <sal:edad>25</sal:edad>
      </sal:getSaludoRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### Nombre y correo

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:sal="http://example.com/saludo">
   <soapenv:Header/>
   <soapenv:Body>
      <sal:getSaludoRequest>
         <sal:nombre>Juan Perez</sal:nombre>
         <sal:correo>juan@gmail.com</sal:correo>
      </sal:getSaludoRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

## Si quieres que acepte campos opcionales

Para permitir enviar solo nombre o solo 2 datos, puedes cambiar el XSD así:

```xml
<xs:element name="nombre" type="xs:string" minOccurs="0" />
<xs:element name="edad" type="xs:int" minOccurs="0" />
<xs:element name="correo" type="xs:string" minOccurs="0" />
```

Y en Java usar `String` para nombre y correo, y `Integer` para edad, para que puedan quedar en `null` cuando no se envíen.

## Archivos principales

- Configuración SOAP: [src/main/java/com/example/demosoap/config/WebServiceConfig.java](src/main/java/com/example/demosoap/config/WebServiceConfig.java)
- Endpoint: [src/main/java/com/example/demosoap/endpoint/SaludoEndPoint.java](src/main/java/com/example/demosoap/endpoint/SaludoEndPoint.java)
- Request: [src/main/java/com/example/demosoap/wsdl/GetSaludoRequest.java](src/main/java/com/example/demosoap/wsdl/GetSaludoRequest.java)
- Response: [src/main/java/com/example/demosoap/wsdl/GetSaludoResponse.java](src/main/java/com/example/demosoap/wsdl/GetSaludoResponse.java)
- XSD: [src/main/resources/wsdl/saludo.xsd](src/main/resources/wsdl/saludo.xsd)