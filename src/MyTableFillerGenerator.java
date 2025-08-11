import javax.swing.*;
import java.util.Random;

interface MyTableFillerGenerator {
    default void fillMe(JTable table) {
        for (int i = 0; i < table.getRowCount(); i++) {
            for (int j = 0; j < table.getColumnCount(); j++) {
                if (j == table.getColumnCount() - 1 || i == table.getRowCount() - 1 || j == 0 || i == 0)
                    table.setValueAt(10, i, j);
                if (i % 2 == 0 && j % 2 == 0) table.setValueAt(10, i, j);
            }
        }
    }
}