import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class HangmanController implements ActionListener {
    private HangmanModel model;
    private HangmanStart startScreen;
    private HangmanPlay playScreen;
    private HangmanEnd endScreen;

    public HangmanController(HangmanModel model, HangmanStart startScreen, Hangmanplay playScreen, Hangmanend endScreen){
        this.model = model;
        this.startScreen = startScreen;
        this.playScreen = playScreen;
        this.endScreen = endScreen;
    }
    public void startZeigen(){
        startScreen.anzeigen();
        endScreen.hide();
        playScreen.hide();
    }
    public void playZeigen(){
        startScreen.hide();
        endScreen.hide();
        playScreen.anzeigen();
    }
    public void endZeigen(){
        startScreen.hide();
        endScreen.anzeigen();
        playScreen.hide();
    }
    public void neustarten(){
       playScreen.starten();
       playzeigen();
    }
    public void buchstabeUebergeben(char buchstabe){
        model.eingabeUeberpruefen(buchstabe);
        playScreen.aktualisieren();
        spielstandPruefen();
    }
    public void spielstandPruefen(){
        if(falscheEingaben >= erlaubteFalsche){
            ergebnisBerechnen();
            endZeigen();
        }else if(richtigeEingaben == aktuellerBegriff.length()){
            ergebnisBerechnen();
            endZeigen();
        }
    }
    public void ergebnisBerechnen(){
        int score = model.getScore();
        boolean erg = model.getFalscheEingaben() < model.getErlaubteFalsche();
        endScreen.ergebnisAnzeigen(score, erg);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() instanceof ){

        }
    }
}