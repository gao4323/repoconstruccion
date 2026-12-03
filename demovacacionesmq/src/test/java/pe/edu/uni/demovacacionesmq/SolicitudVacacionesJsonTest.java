package pe.edu.uni.demovacacionesmq;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import pe.edu.uni.demovacacionesmq.mensaje.SolicitudVacaciones;
import pe.edu.uni.demovacacionesmq.mensaje.SolicitudVacaciones.PeriodoVacaciones;
import tools.jackson.databind.json.JsonMapper;

/** Verifica que el mensaje se serializa a JSON y se reconstruye igual (lo que hace el productor/consumidor). */
class SolicitudVacacionesJsonTest {

    @Test
    void serializaYDeserializaElMensaje() {
        JsonMapper mapper = JsonMapper.builder().build();
        SolicitudVacaciones original = new SolicitudVacaciones("Gabriel Jara", "Sistemas",
                LocalDate.of(2026, 12, 3),
                List.of(new PeriodoVacaciones(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 31), 11, "Fiestas"),
                        new PeriodoVacaciones(LocalDate.of(2027, 2, 1), LocalDate.of(2027, 2, 7), 7, "Viaje familiar")));

        String json = mapper.writeValueAsString(original);
        System.out.println(json);
        SolicitudVacaciones copia = mapper.readValue(json, SolicitudVacaciones.class);

        assertThat(copia).isEqualTo(original);
        assertThat(copia.periodos()).hasSize(2);
    }
}
