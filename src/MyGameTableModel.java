import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableModel;


public class MyGameTableModel extends AbstractTableModel {
    private int[][] data;
    public MyGameTableModel(int rows,int columns) {
        this.data = new int[rows][columns];
    }
    @Override
    public int getRowCount() {
       return data.length;
    }
    @Override
    public int getColumnCount() {
        return data[0].length;
    }
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return data[rowIndex][columnIndex];
    }
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        data[rowIndex][columnIndex] = (int) aValue;
        fireTableCellUpdated(rowIndex, columnIndex);
    }
    @Override
    public void fireTableCellUpdated(int row, int column) {
        super.fireTableCellUpdated(row, column);
    }
}
