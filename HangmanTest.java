import java.io.IOException;
import javax.swing.JOptionPane;
public class HangmanTest {
    public static void main(String []args) throws IOException {
        HangmanModel model = new HangmanModel();

        model.zufallsBegriff();
        System.out.println("Zufallsbegriff: " + model.getAktuellerBegriff());

        String eingabe=JOptionPane.showInputDialog("Bitte eine Buchstabe eingeben: ");
        char c=eingabe.charAt(0);

        boolean ergebnis=model.eingabeUeberpruefen(c);
        System.out.println("Buchstabe im Wort vorhanden: " + ergebnis);
    }
}
