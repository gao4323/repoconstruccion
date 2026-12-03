# demovacacionesmq — Solicitud de vacaciones por cola MQ (Spring Boot + Artemis)

Mensaje: **Solicitud de vacaciones**
- Datos: `solicitante`, `area`, `fechaSolicitud`
- Ítems (`periodos`): `fechaInicio`, `fechaFin`, `cantidadDias`, `motivo`

Flujo: `POST /vacaciones/solicitud` → productor (`JmsTemplate`) envía JSON a `cola.vacaciones`
→ consumidor (`@JmsListener`) lo recibe, lo convierte a `SolicitudVacaciones` e imprime los datos.
`GET /vacaciones/recibidas` muestra lo que llegó al consumidor.

## Pasos (Codespace con Artemis)

```bash
# 1. Crear la cola (si el broker no la crea solo)
~/artemis-broker/bin/artemis queue create --name cola.vacaciones --address cola.vacaciones --anycast --durable --preserve-on-no-consumers --user admin --password admin

# 2. Levantar la app
cd demovacacionesmq
./gradlew bootRun

# 3. Enviar el mensaje con http.http (REST Client) y revisar la consola

# 4. Ver estadísticas de la cola
~/artemis-broker/bin/artemis queue stat --user admin --password admin
```
