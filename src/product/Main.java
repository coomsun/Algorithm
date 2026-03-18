package product;

public class Main {
    public static void main(String[] args) {
        DatabaseManager.createTables();

        java.awt.EventQueue.invokeLater(() -> {
            try {
                javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new GameFrame().setVisible(true);
        });
    }
}

