package frontend;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class StatusCellRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable tabel, Object nilai, boolean dipilih,
            boolean fokus, int baris, int kolom) {
        Component sel = super.getTableCellRendererComponent(tabel, nilai, dipilih, fokus, baris, kolom);
        if (!dipilih) {
            String teks = String.valueOf(nilai);
            if (teks.equals("Menunggu Konfirmasi")) sel.setForeground(new Color(180, 110, 0));
            else if (teks.equals("Siap Ambil")) sel.setForeground(new Color(0, 130, 60));
            else sel.setForeground(Color.DARK_GRAY);
        }
        return sel;
    }
}