import javax.swing.JFrame;
import java.awt.Color;

public class RamkaWizytowka {
    public static void main(String[] args) {
        // Tworzenie ramki z imieniem i nazwiskiem w tytule
        JFrame frame = new JFrame("Jacek Uczeń");

        // Ustawienie rozmiaru okna na 600x150
        frame.setSize(600, 150);

        // Ustawienie akcji zamknięcia aplikacji po kliknięciu "X"
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Ustawienie koloru tła za pomocą konstruktora RGB (ciemnozielony)
        frame.getContentPane().setBackground(new Color(50, 100, 50));

        // Alternatywna opcja z Color.DARK_GRAY (zakomentowana):
        // frame.getContentPane().setBackground(Color.DARK_GRAY);

        // Wyśrodkowanie okna na ekranie
        frame.setLocationRelativeTo(null);

        // Włączenie widoczności ramki
        frame.setVisible(true);
    }
}
