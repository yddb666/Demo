package com.demo.view;

import sun.text.resources.cldr.ti.FormatData_ti;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Vector;

/**
 * @author yindadaibiao
 * @date 2019-07-10
 */
public class TablePanel extends JPanel {

    public JTable table;

    public TablePanel() {
        setBounds(0, 50, 500, 500);
        table = new JTable();
        table.getTableHeader().setPreferredSize(new Dimension(0, 45));
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setResizingAllowed(false);
        table.setRowHeight(35);
        table.setShowGrid(true);
        table.setCellSelectionEnabled(true);
        ListSelectionModel selectionModel = table.getSelectionModel();
        selectionModel.setSelectionMode( ListSelectionModel.SINGLE_SELECTION );
        JScrollPane jsp = new JScrollPane(table);
        add(jsp);
    }
}
