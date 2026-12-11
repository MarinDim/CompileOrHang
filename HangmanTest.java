import java.io.IOException;

public class HangmanTest {
    public static void main(String []args) throws IOException {
        HangmanModel model = new HangmanModel();

        model.zufallsBegriff();
        System.out.println("Zufallsbegriff: " + model.getAktuellerBegriff());
    }
}
