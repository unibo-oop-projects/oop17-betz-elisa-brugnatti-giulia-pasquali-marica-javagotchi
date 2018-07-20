package javagotchi.view.menu;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import javagotchi.controller.Controller;


public class InfoTableModel extends AbstractTableModel {

    private static final long serialVersionUID = 434851830275214191L;
    private static final int COLUMNS_NUM = 4;
    private List<InfoTableLine> values = new ArrayList<>();
    private Controller controller;

    public InfoTableModel(final List<InfoTableLine> list, Controller controller) {
        this.controller = controller;
        this.values = list;
    }

    @Override
    public int getRowCount() {
        return controller.getInfoManager().getListJavagotchi().size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNS_NUM;
    }

    @Override
    public Object getValueAt(final int rowIndex, final int columnIndex) {

        InfoTableLine s = this.values.get(rowIndex);
        switch (columnIndex) {
        case 0:
            return s.getName().toUpperCase();
        case 1:
            return s.getAvatar();
        case 2:
            return s.getGender();
        case 3: 
            return s.getAge();
        //default:
        }
       return 0;
    }


    @Override
    public String getColumnName(final int column) {

        switch (column) {
            case 0: return "Name";
            case 1: return "Avatar";
            case 2: return "Gender";
            case 3: return "Age";
            default:
        }
        return "";
    }

    @Override
    public Class<?> getColumnClass(final int column) {

        switch (column) {
            case 0: return String.class;
            case 1: return String.class;
            case 2: return String.class;
            case 3: return Integer.class;
            default:
        }
        return Object.class;
    }
}
