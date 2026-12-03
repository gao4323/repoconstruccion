package pe.edu.uni.demovacacionesmq.mensaje;

import java.time.LocalDate;
import java.util.List;

/**
 * Mensaje que viaja por la cola MQ.
 * Datos de cabecera: solicitante, area, fechaSolicitud.
 * Listado de items: periodos de vacaciones solicitados.
 */
public record SolicitudVacaciones(
        String solicitante,
        String area,
        LocalDate fechaSolicitud,
        List<PeriodoVacaciones> periodos) {

    /** Cada item del listado: un periodo de vacaciones. */
    public record PeriodoVacaciones(
            LocalDate fechaInicio,
            LocalDate fechaFin,
            int cantidadDias,
            String motivo) {
    }
}
