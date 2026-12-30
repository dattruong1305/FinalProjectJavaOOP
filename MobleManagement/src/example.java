public class example extends JFrame {
    public example() {
        setTitle("Example JFrame");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            example frame = new example();
            frame.setVisible(true);
        });
    }

}
