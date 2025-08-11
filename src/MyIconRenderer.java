import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.Map;

public class MyIconRenderer extends DefaultTableCellRenderer {
    private Map<Integer, ImageIcon> images;

    public MyIconRenderer(Map<Integer, ImageIcon> images) {
        super();
        this.images = images;
    }


    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        if (value instanceof Integer) {
            ImageIcon icon = images.get((Integer) value);
            if (icon != null) {
                Image image = icon.getImage();
                Image newimg = image.getScaledInstance(table.getColumnModel().getColumn(column).getWidth(), table.getRowHeight(), java.awt.Image.SCALE_SMOOTH);
                icon = new ImageIcon(newimg);
                label.setIcon(icon);
                label.setText("");
            } else {
                label.setIcon(null);
                label.setText(value.toString());
            }
        } else {
            label.setIcon(null);
            label.setText(value.toString());
        }
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);
        return label;
    }
}