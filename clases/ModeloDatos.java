package clases;

import java.util.HashMap;
import entidades.Estudiante;

public class ModeloDatos {

    private HashMap<String, Estudiante> estudiantes;

    public ModeloDatos() {
        estudiantes = new HashMap<>();
    }

    public String registrar(Estudiante est) {
        if (!estudiantes.containsKey(est.getDocumento())) {
            estudiantes.put(est.getDocumento(), est);
            return "ok";
        }
        return "Estudiante ya existe";
    }

    public Estudiante consultar(String documento) {
        return estudiantes.get(documento);
    }

    public String eliminar(String documento) {
        if (estudiantes.containsKey(documento)) {
            estudiantes.remove(documento);
            return "Eliminado correctamente";
        }
        return "No existe el estudiante";
    }

    public String actualizar(Estudiante est) {
        if (estudiantes.containsKey(est.getDocumento())) {
            estudiantes.put(est.getDocumento(), est);
            return "Actualizado correctamente";
        }
        return "No existe el estudiante";
    }

    public String listar() {
        String msj = "LISTA DE ESTUDIANTES\n\n";
        for (Estudiante e : estudiantes.values()) {
            msj += "Doc: " + e.getDocumento() +
                    " | Nombre: " + e.getNombre() +
                    " | Promedio: " + e.getPromedio() + "\n";
        }
        return msj;
    }
}
