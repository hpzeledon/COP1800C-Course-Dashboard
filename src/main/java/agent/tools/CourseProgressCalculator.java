package agent.tools;



import agent.model.Assignment;
import agent.model.CourseSummary;

import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

// Esta clase se encarga de hacer los calculos para el dashboard utilizando las tareas existentes.
// La dejamos separada de la parte visual para poder probar los resultados sin abrir Swing.
public class CourseProgressCalculator {
    // Este metodo recibe un curso y la lista de tareas para sacar el resumen de ese curso en particular.
    public static CourseSummary calculateCourseSummary(
            String course,
            List<Assignment> assignments
    ) {

        // Revisamos que se haya proporcionado un nombre de curso antes de empezar a calcular.
        if (course == null || course.isBlank()) {
            throw new IllegalArgumentException(
                    "Course must not be blank."
            );
        }

        // Una lista vacia si es valida, pero necesitamos que la lista exista para poder recorrerla.
        if (assignments == null) {
            throw new IllegalArgumentException(
                    "Assignments list must not be null."
            );
        }

        // Iniciamos los contadores y las horas en cero para que cada curso tenga sus propios resultados.
        int totalTasks = 0;
        int completedTasks = 0;
        double completedHours = 0.0;
        double pendingHours = 0.0;

        // Convertimos el nombre a un formato comun para comparar sin problemas de mayusculas o espacios.
        String normalizedCourse = course.trim().toUpperCase(Locale.ROOT);

        // En esta parte recorremos todas las tareas para saber cuales son las que pertenecen al curso.
        // El ciclo termina cuando ya pasamos por todos los elementos de la lista.
        for (Assignment a : assignments) {
            String assignmentCourse = a.getCourse().trim().toUpperCase(Locale.ROOT);

            // Solo contamos la tarea si los nombres de los cursos coinciden, las demas no se toman en cuenta.
            if (assignmentCourse.equals(normalizedCourse)) {
                totalTasks++;

                // Si la tarea esta completada aumentamos el contador y acumulamos sus horas estimadas.
                // De lo contrario esas horas se suman a las pendientes.
                if (a.isCompleted()) {
                    completedTasks++;
                    completedHours += a.getEstimatedHours();

                } else {
                    pendingHours += a.getEstimatedHours();
                }

            }
        }

        // Cuando ya recorrimos la lista creamos un objeto con los resultados del curso.
        // El mismo objeto se puede utilizar para consultar sus tareas pendientes y su porcentaje.
        return new CourseSummary(
                course,
                totalTasks,
                completedTasks,
                completedHours,
                pendingHours
        );
    }

    // Este otro metodo hace el resumen de todos los cursos registrados, incluyendo los que no tienen tareas.
    // Reutilizamos el metodo anterior para no escribir otra vez los mismos calculos.
    public static List<CourseSummary> calculateAllCourseSummaries(
            List<String> registeredCourses,
            List<Assignment> assignments
    )
    {
        // Las dos listas deben existir para poder hacer el recorrido, aunque no tengan elementos.
        if (registeredCourses == null || assignments == null) {
            throw new IllegalArgumentException("Lists must not be null.");
        }


        // Aqui creamos la lista donde se van a guardar los resumenes que vamos obteniendo.
        List<CourseSummary> summaries = new ArrayList<>();
        // Recorremos los nombres de los cursos, calculamos un resumen por cada uno y lo agregamos a la lista.
        for (String course : registeredCourses) {

            CourseSummary summary = calculateCourseSummary(
                    course, assignments
            );
            summaries.add(summary);

        }
        // Al final devolvemos todos los resultados para que el dashboard pueda mostrarlos.
        return summaries;
    }
}