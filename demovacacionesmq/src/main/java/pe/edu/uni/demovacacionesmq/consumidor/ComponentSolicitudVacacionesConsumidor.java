package pe.edu.uni.demovacacionesmq.consumidor;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import pe.edu.uni.demovacacionesmq.mensaje.SolicitudVacaciones;
import pe.edu.uni.demovacacionesmq.mensaje.SolicitudVacaciones.PeriodoVacaciones;
import tools.jackson.databind.ObjectMapper;

@Component
public class ComponentSolicitudVacacionesConsumidor {

    private final ObjectMapper objectMapper;
    private final List<SolicitudVacaciones> recibidas = new CopyOnWriteArrayList<>();

    public ComponentSolicitudVacacionesConsumidor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /** CONSUMIDOR: escucha la cola MQ y convierte el JSON a SolicitudVacaciones. */
    @JmsListener(destination = "${app.cola.vacaciones}")
    public void recibirMensaje(String mensaje) {
        System.out.println("<<< Mensaje recibido: " + mensaje);
        SolicitudVacaciones solicitud = objectMapper.readValue(mensaje, SolicitudVacaciones.class);

        System.out.println("Solicitante    : " + solicitud.solicitante());
        System.out.println("Area           : " + solicitud.area());
        System.out.println("Fecha solicitud: " + solicitud.fechaSolicitud());
        int totalDias = 0;
        for (PeriodoVacaciones p : solicitud.periodos()) {
            System.out.println("  - " + p.fechaInicio() + " al " + p.fechaFin()
                    + " | " + p.cantidadDias() + " dias | " + p.motivo());
            totalDias += p.cantidadDias();
        }
        System.out.println("Total de dias solicitados: " + totalDias);

        recibidas.add(solicitud);
    }

    public List<SolicitudVacaciones> getRecibidas() {
        return List.copyOf(recibidas);
    }
}
