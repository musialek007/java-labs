package edu.lab08;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class SwingGUIAdapter {
    private SwingGUIAdapter() {}

    public static void objectToTable(AbstractSolid solid, JTable table) {
        DefaultTableModel model = new DefaultTableModel(null, new String[]{"Nazwa", "Wartość"}) {
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return columnIndex == 1; // edytowalne tylko wartości
            }
        };
        model.setRowCount(0);
        for (Map.Entry<String, Integer> entry : solid.params.entrySet()) {
            model.addRow(new Object[]{entry.getKey(), entry.getValue()});
        }
        table.setModel(model);
    }

    public static void tableToObject(JTable table, AbstractSolid solid) {
        int rowCount = table.getRowCount();
        List<String> names = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        for (int row = 0; row < rowCount; row++) {
            Object key = table.getValueAt(row, 0);
            Object value = table.getValueAt(row, 1);
            if (key == null || value == null)
                throw new IllegalArgumentException("Nieprawidłowa wartość parametru");
            names.add(key.toString());
            values.add(Integer.parseInt(value.toString()));
        }
        solid.setParams(names, values);
    }
}
