import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;
import java.util.List;

/**
 * Eine Klasse für den Model unseres Projekts, verwaltet die Daten und die Logik
 * @author Marin Dimoski
 * @version 04-12-2026
 */
public class HangmanModel {
    private String[] begriffe;
    private String aktuellerBegriff;
    private static final int ERLAUBTE_FALSCHE = 6; //Der Hangman darf maximal 6 Körperteile gezeichnet werden
    private int falscheEingaben;
    private int richtigeEingaben;
    private int gesamtEingaben;
    private int score;
    private int runden;
    private char[] gerateneBuchstaben;

    public HangmanModel() {
        this.gerateneBuchstaben=new char[0];
        aktuellerBegriff="";
    }

    public boolean eingabeUeberpruefen(char eingabe) {
        if (aktuellerBegriff == null || aktuellerBegriff.isEmpty()) {
            return false;
        }

        char buchstabe = Character.toLowerCase(eingabe);

        gesamtEingaben++; //Anzahl der gesamten Eingaben wird um 1 erhöht

        for (char c : gerateneBuchstaben) {
            if (c == buchstabe) {
                return false;
            }
        }

        char[] neu = new char[gerateneBuchstaben.length + 1];

        //Überprüfen, ob die eingegebene Buchstabe schon eingegeben wurde
        for (int i = 0; i < gerateneBuchstaben.length; i++) {
            neu[i] = gerateneBuchstaben[i];
        }

        neu[gerateneBuchstaben.length] = buchstabe;
        gerateneBuchstaben = neu;

        //Überprüfen, ob die Buchstabe im Wort vorhanden ist
        boolean richtig=false;
        for (int i = 0; i < aktuellerBegriff.length(); i++) {
            if (aktuellerBegriff.charAt(i) == buchstabe) {
                richtigeEingaben++;
                richtig= true;
                break;
            } else {
                falscheEingaben++;
                richtig= false;
            }
        }
        return richtig;
    }


    public void zufallsBegriff()throws IOException{
        Random zufall=new Random();
        int index=zufall.nextInt(10);

        BufferedReader reader=new BufferedReader(new FileReader("HangmanBegriffe.txt"));

        for(int i=0;i<=index;i++){
            aktuellerBegriff=reader.readLine();
        }
        reader.close();
    }

    public static void begriffHinzufuegen(String[] zeilen) throws IOException {
        try (PrintWriter out = new PrintWriter("HangmanBegriffe.txt", StandardCharsets.UTF_8)) {
            for(String zeile:zeilen){
                out.println(zeile);
            }
        }
    }

    public String getAktuellerBegriff() {
        return aktuellerBegriff;
    }

    public void begriffEntfernen(int index){
        
    }

}