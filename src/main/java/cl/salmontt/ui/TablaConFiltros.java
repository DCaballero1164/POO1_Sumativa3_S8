package cl.salmontt.ui;

import cl.salmontt.model.*;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class TablaConFiltros {

    // Estructuras estáticas para la tabla y los títulos
    private static JTable tabla;
    private static DefaultTableModel modelo;
    private static TableRowSorter<TableModel> sorter;

    // Define los títulos específicos para Dato1 y Dato2 en la tabla según el Tipo
    private static final Map<String, String[]> TITULOS_ESPECIFICOS = new HashMap<>();

    //Se definen los titulos especificos de cada tabla
    static {
        TITULOS_ESPECIFICOS.put("CentroCultivo", new String[]{"Comuna", "Producción [Toneladas]"});
        TITULOS_ESPECIFICOS.put("PlantaProceso", new String[]{"Comuna", "Capacidad Proceso [Toneladas/mes]"});
        TITULOS_ESPECIFICOS.put("Empleado", new String[]{"Cargo", "Correo"});
        TITULOS_ESPECIFICOS.put("Proveedor", new String[]{"Rubro", "Correo"});
        // Títulos por defecto para cuando se muestran todos
        TITULOS_ESPECIFICOS.put("Todos", new String[]{"[ - ]", "[ - ]"});
    }

    /**
     * Función auxiliar para actualizar los encabezados de la tabla.
     * @param tipo El tipo de entidad o "Todos".
     */
    private static void actualizarTitulos(String tipo) {
        String[] nuevosTitulos = TITULOS_ESPECIFICOS.getOrDefault(tipo, TITULOS_ESPECIFICOS.get("Todos"));

        TableColumnModel columnModel = tabla.getColumnModel();

        // Columna 2 (Índice 2, que es la columna "Dato1")
        TableColumn colDato1 = columnModel.getColumn(2);    // Obtiene el dato de la columna en una variable
        colDato1.setHeaderValue(nuevosTitulos[0]);  // Cambia el valor del titulo general por el título especifico

        // Columna 3 (Índice 3, que es la columna "Dato2")
        TableColumn colDato2 = columnModel.getColumn(3);    // Obtiene el dato de la columna en una variable
        colDato2.setHeaderValue(nuevosTitulos[1]);  // Cambia el valor del titulo general por el título especifico

        // Forzar la actualización visual de los encabezados
        tabla.getTableHeader().repaint();
    }


    // Metodo que es llamado por el main para mostrar la tabla de datos
    public static void mostrarTabla(List<Registrable> entidades) {
        String[] columnas = {"Tipo", "Nombre", "Dato 1", "Dato 2"}; // Títulos iniciales

        // Estructura tabular de los datos , filtrados con instanceof
        Object[][] filas = entidades.stream()
                .map(e -> {
                    if (e instanceof CentroCultivo cc) {
                        return new Object[]{"CentroCultivo", cc.getNombre(), cc.getComuna(), cc.getToneladasProduccion()};
                    } else if (e instanceof PlantaProceso pp) {
                        return new Object[]{"PlantaProceso", pp.getNombre(), pp.getComuna(), pp.getCapacidadProceso()};
                    } else if (e instanceof Empleado em) {
                        return new Object[]{"Empleado", em.getNombre(), em.getCargo(), em.getCorreo()};
                    } else if (e instanceof Proveedor pr) {
                        return new Object[]{"Proveedor", pr.getNombre(), pr.getRubro(), pr.getCorreo()};
                    }
                    return new Object[]{"?", "?", "?", "?"};
                })
                .toArray(Object[][]::new);

        // Inicialización de las variables estáticas
        modelo = new DefaultTableModel(filas, columnas);
        tabla = new JTable(modelo);
        sorter = new TableRowSorter<>(modelo); //filtro de datos
        tabla.setRowSorter(sorter);

        // El estado inicial es "Todos"
        actualizarTitulos("Todos");

        // Definicion de botones
        JPanel panelBotones = new JPanel();
        JButton btnTodos = new JButton("Todos");
        JButton btnCultivos = new JButton("Centros de Cultivo");
        JButton btnPlantas = new JButton("Plantas de Proceso");
        JButton btnEmpleados = new JButton("Empleados");
        JButton btnProveedores = new JButton("Proveedores");

        // Modificación de los ActionListeners para incluir la actualización de títulos

        btnTodos.addActionListener(e -> {
            sorter.setRowFilter(null);
            actualizarTitulos("Todos");
        });

        btnCultivos.addActionListener(e -> {
            sorter.setRowFilter(RowFilter.regexFilter("CentroCultivo", 0));
            actualizarTitulos("CentroCultivo");
        });

        btnPlantas.addActionListener(e -> {
            sorter.setRowFilter(RowFilter.regexFilter("PlantaProceso", 0));
            actualizarTitulos("PlantaProceso");
        });

        btnEmpleados.addActionListener(e -> {
            sorter.setRowFilter(RowFilter.regexFilter("Empleado", 0));
            actualizarTitulos("Empleado");
        });

        btnProveedores.addActionListener(e -> {
            sorter.setRowFilter(RowFilter.regexFilter("Proveedor", 0));
            actualizarTitulos("Proveedor");
        });

        // Se agregan los botones al panel de botones
        panelBotones.add(btnTodos);
        panelBotones.add(btnCultivos);
        panelBotones.add(btnPlantas);
        panelBotones.add(btnEmpleados);
        panelBotones.add(btnProveedores);

        JScrollPane scroll = new JScrollPane(tabla);    // Scroll del recuadro
        scroll.setPreferredSize(new Dimension(900, 400));   //Tamaño del recuadro

        // Se agrega el panel de botones y el scroll al recuadro (Jpanel)
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(panelBotones, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        JOptionPane.showMessageDialog(null, panel, "SalmonttApp - Entidades registradas", JOptionPane.PLAIN_MESSAGE);
    }
}