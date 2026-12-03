package frontend;

public class TestBackend {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            javax.swing.JFrame frameTest = new javax.swing.JFrame("Preview Dashboard Analitik");
            frameTest.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
            frameTest.setSize(1050, 700);
            frameTest.setLocationRelativeTo(null);
            frameTest.add(new PanelDashboardAnalitik());
            frameTest.setVisible(true);
        });
    }
}
