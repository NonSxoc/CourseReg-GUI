package com.example.reg.ui.tm;
import com.example.reg.model.Course;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class MyCoursesTableModel extends AbstractTableModel {
    private final String[] columns = {"Code", "Title", "Days", "Time", "Credits"};
    private List<Course> data = new ArrayList<>();

    public void setData(List<Course> courses) {
        this.data = new ArrayList<>(courses);
        fireTableDataChanged();
    }

    public Course getAt(int row) { return data.get(row); }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return columns.length; }
    @Override public String getColumnName(int col) { return columns[col]; }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Course c = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> c.getCode();
            case 1 -> c.getTitle();
            case 2 -> c.getDays();
            case 3 -> c.getTime();
            case 4 -> c.getCredits();
            default -> null;
        };
    }
}
