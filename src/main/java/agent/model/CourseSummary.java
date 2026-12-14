package agent.model;

import java.util.Locale;

// Esta clase representa el resumen de un curso, no una tarea individual.
// Aqui guardamos los resultados que despues se utilizan para mostrar la tabla del dashboard.
public class CourseSummary {

    // Los atributos son privados y final porque el resumen se crea con ciertos valores
    // y no necesitamos que otra clase los cambie por separado.
    private final String course;
    private final int totalTasks;
    private final int completedTasks;
    private final double completedHours;
    private final double pendingHours;

    // En el constructor recibimos los datos que vienen de la calculadora.
// Antes de asignarlos revisamos que tengan sentido para un curso.
    public CourseSummary(
            String course,
            int totalTasks,
            int completedTasks,
            double completedHours,
            double pendingHours

    ) {
        // Primero revisamos que el nombre del curso exista y que no sean solamente espacios.
        // Si no cumple con esto no se crea el objeto y se devuelve un error.
        if (course == null || course.isBlank())
        {
            throw new IllegalArgumentException("Course must not be in blank");
        }
// En esta condicion revisamos que la cantidad de tareas hechas no sea mayor al total,
// ya que de otra forma podriamos terminar con un progreso mayor al 100%.
        if  (completedTasks > totalTasks) {
            throw new IllegalArgumentException(
                    "Completed tasks cannot exceed total tasks");
        }
// Las cantidades de tareas tampoco pueden ser negativas. Se permite el cero
// porque es posible registrar un curso que todavia no tenga tareas.
        if (totalTasks < 0 || completedTasks < 0) {
            throw new IllegalArgumentException
                    ("Tasks cannot be negative");
        }

// Para las horas usamos double porque pueden existir cantidades decimales.
// Comprobamos que no sean negativas ni valores infinitos o NaN, incluyendo la suma.
        if (!Double.isFinite(completedHours)
                || !Double.isFinite(pendingHours)
                || completedHours < 0
                || pendingHours < 0
                || !Double.isFinite(completedHours + pendingHours)) {

            throw new IllegalArgumentException(
                    "Hours must be finite and non-negative."
            );
        }

// Esta parte revisa que las horas completadas coincidan con la existencia de tareas hechas.
// Si no hay tareas hechas no deberian existir horas completadas, y al contrario.
        if (completedTasks == 0 && completedHours > 0 || completedTasks > 0 && completedHours == 0) {
            throw new IllegalArgumentException(
                    "Inconsistent completed hours and tasks"
            );
        }

// Las tareas pendientes se obtienen restando las completadas del total.
        int pendingTasks = totalTasks - completedTasks;

// Hacemos una validacion parecida para las horas pendientes, para que los datos
// que recibe el resumen no se contradigan entre ellos.
        if (pendingTasks == 0 && pendingHours > 0 || pendingTasks > 0 && pendingHours == 0) {
            throw new IllegalArgumentException(
                    "Inconsistent pending tasks and hours"
            );
        }

// Una vez que se hicieron las validaciones podemos inicializar los atributos.
// El nombre se guarda en mayusculas y sin espacios de los extremos para usar un mismo formato.
        this.course = course.trim().toUpperCase(Locale.ROOT);
        this.totalTasks = totalTasks;
        this.completedTasks = completedTasks;
        this.completedHours = completedHours;
        this.pendingHours = pendingHours;
    }

    // Con los getters podemos consultar los datos desde otras clases sin cambiar los atributos.
    public String getCourse() {
        return course;
    }

    public int getTotalTasks() {
        return totalTasks;
    }

    // No guardamos otra variable para las tareas pendientes, se calcula cada vez que se pide.
    public int getPendingTasks() {
        return totalTasks - completedTasks;
    }

    public int getCompletedTasks() {
        return completedTasks;
    }

    public double getCompletedHours() {
        return completedHours;

    }

    public double getPendingHours() {
        return pendingHours;
    }

    // Las horas totales salen de sumar las horas de las tareas hechas y las pendientes.
    public double getTotalHours() {
        return  completedHours + pendingHours;
    }

    // El progreso se basa en la cantidad de tareas, no en las horas de cada una.
    public double getProgressPercentage() {
        // Si no hay tareas proporcionadas devolvemos 0 para evitar dividir entre cero.
        if (totalTasks == 0) {
            return 0.0;
        }
        // Multiplicamos por 100.0 para obtener el porcentaje y mantener la division decimal.
        return (completedTasks * 100.0) / totalTasks;
    }
}