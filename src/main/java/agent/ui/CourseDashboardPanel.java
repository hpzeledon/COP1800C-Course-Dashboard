    package agent.ui;

    import agent.controller.AgentController;

    import javax.swing.JTextField;
    import javax.swing.JPanel;
    import javax.swing.JButton;
    import javax.swing.JLabel;
    import java.awt.BorderLayout;
    import java.awt.FlowLayout;
    import javax.swing.JTable;
    import javax.swing.JScrollPane;
    import javax.swing.table.DefaultTableModel;
    import agent.model.CourseSummary;
    import javax.swing.JOptionPane;

    // Panel para mostrar el progreso de los cursos "extends" estamos utilizando inheritance capitulo 10
    public class CourseDashboardPanel extends JPanel {
        // Controlador para acceder a los datos de los cursos
        private final AgentController controller;

        // Campo de texto para ingresar el nombre del curso
        private final JTextField courseField = new JTextField(16);
        // Modelo para administrar los datos de la tabla
        private final DefaultTableModel tableModel;

        // Constructor del panel
        public CourseDashboardPanel(AgentController controller) {
            this.controller = controller;

            // Organizar los componentes del Dashboard
            setLayout(new BorderLayout());

    // Crear un panel para agregar cursos
            JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));

    // Agregar la etiqueta y el campo de texto
            form.add(new JLabel("Course:"));
            form.add(courseField);

    // Crear y agregar el boton para registrar cursos
            JButton addButton = new JButton("Add Course");
            form.add(addButton);
            // Ejecutar el metodo al presionar el boton
            addButton.addActionListener(e -> addCourse());

    // Colocar el formulario en la parte superior del Dashboard
            add(form, BorderLayout.NORTH);
            // Nombres de las columnas de la tabla
            String[] columns = {
                    "Course", "Total Tasks", "Pending", "Completed", "Progress"
            };

    // Crear el modelo de la tabla sin filas iniciales
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    // Crear la tabla utilizando el modelo
            JTable courseTable = new JTable(tableModel);

    // Colocar la tabla en el centro del Dashboard
            add(new JScrollPane(courseTable), BorderLayout.CENTER);
        }
        // Actualizar la tabla con los datos de los cursos
        public void refreshCourses() {

            // Limpiar las filas anteriores
            tableModel.setRowCount(0);

            // Recorrer los cursos obtenidos del controlador
            for (CourseSummary summary : controller.getCourseSummaries()) {

                // Agregar la informacion de cada curso a la tabla
                tableModel.addRow(new Object[]{
                        summary.getCourse(),
                        summary.getTotalTasks(),
                        summary.getPendingTasks(),
                        summary.getCompletedTasks(),
                        String.format("%.1f%%", summary.getProgressPercentage())

                });

            }

        }

        // Registrar un nuevo curso
        private void addCourse() {

            // Obtener el nombre del curso y eliminar espacios innecesarios
            String course = courseField.getText().trim();

            // Verificar que el campo no este vacio
            if (course.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter a course name.");
                return;
            }

            try {
                // Verificar si el curso ya existe
                if (!controller.addCourse(course)) {
                    JOptionPane.showMessageDialog(this, "This course already exists.");
                    return;
                }

                // Limpiar el campo despues de agregar el curso
                courseField.setText("");

            } catch (IllegalStateException ex) {
                // Mostrar un mensaje si ocurre un error de guardado
                JOptionPane.showMessageDialog(this, "Could not save the course.");
            }

            // Actualizar la tabla con los datos actuales
            refreshCourses();
        }
    }