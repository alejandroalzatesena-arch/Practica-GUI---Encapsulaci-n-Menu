package clases;
import java.util.HashMap;
import java.util.ArrayList;
import entidades.Estudiante;

public class ModeloDatos {
    private HashMap<String, Estudiante> estudiantesMap;

    public ModeloDatos() {
        estudiantesMap = new HashMap<>();
    }

    public String registrarEstudiante(Estudiante est) {
        if (estudiantesMap.containsKey(est.getDocumento())) {
            return "Existe";
        }
        estudiantesMap.put(est.getDocumento(), est);
        return "ok";
    }

    public Estudiante consultarEstudiante(String documento) {
        return estudiantesMap.get(documento);
    }

    public String actualizarEstudiante(Estudiante est) {
        if (estudiantesMap.containsKey(est.getDocumento())) {
            estudiantesMap.put(est.getDocumento(), est);
            return "Actualizado";
        }
        return "No encontrado";
    }

    public String eliminarEstudiante(String documento) {
        if (estudiantesMap.remove(documento) != null) {
            return "Eliminado";
        }
        return "No existe";
    }

    public ArrayList<Estudiante> getListaEstudiantes() {
        return new ArrayList<>(estudiantesMap.values());
    }
}