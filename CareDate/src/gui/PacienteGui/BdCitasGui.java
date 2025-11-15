package gui.PacienteGui;

import java.util.ArrayList;
import java.util.List;

public class BdCitasGui {

    private static final List<String> citas = new ArrayList<>();

    public static List<String> obtenerCitas(String clinicaSeleccionada) {
        List<String> resultado = new ArrayList<>();

        // Aquí solo agregamos citas que coincidan con la clínica seleccionada
        for (String cita : citas) {
            if (cita.contains(clinicaSeleccionada)) {
                resultado.add(cita);
            }
        }

        return resultado;
    }

    public static void agregarCita(String clinicaSeleccionada, String citaDetalle) {
        citas.add("[" + clinicaSeleccionada + "] " + citaDetalle);
    }

    public static void eliminarCita(String clinicaSeleccionada, String citaDetalle) {
        citas.remove("[" + clinicaSeleccionada + "] " + citaDetalle);
    }
}
