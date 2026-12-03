package pe.edu.uni.demovacacionesmq.productor;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import pe.edu.uni.demovacacionesmq.consumidor.ComponentSolicitudVacacionesConsumidor;
import pe.edu.uni.demovacacionesmq.mensaje.SolicitudVacaciones;
import tools.jackson.databind.ObjectMapper;

@RestController
public class ControllerSolicitudVacaciones {

    private final JmsTemplate jmsTemplate;
    private final ObjectMapper objectMapper;
    private final ComponentSolicitudVacacionesConsumidor consumidor;
    private final String cola;

    public ControllerSolicitudVacaciones(JmsTemplate jmsTemplate,
            ObjectMapper objectMapper,
            ComponentSolicitudVacacionesConsumidor consumidor,
            @Value("${app.cola.vacaciones}") String cola) {
        this.jmsTemplate = jmsTemplate;
        this.objectMapper = objectMapper;
        this.consumidor = consumidor;
        this.cola = cola;
    }

    /** PRODUCTOR: recibe la solicitud por HTTP y la envia como JSON a la cola MQ. */
    @PostMapping("/vacaciones/solicitud")
    public SolicitudVacaciones enviar(@RequestBody SolicitudVacaciones solicitud) {
        String json = objectMapper.writeValueAsString(solicitud);
        jmsTemplate.convertAndSend(cola, json);
        System.out.println(">>> Solicitud de vacaciones enviada a MQ (" + cola + "): " + json);
        return solicitud;
    }

    /** Lista las solicitudes que el consumidor ya recibio desde la cola. */
    @GetMapping("/vacaciones/recibidas")
    public List<SolicitudVacaciones> recibidas() {
        return consumidor.getRecibidas();
    }
}
