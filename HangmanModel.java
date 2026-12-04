/**
 * Eine Klasse für den Model unseres Projekts, verwaltet die Daten und die Logik
 * @author Marin Dimoski
 * @version 04-12-2026
 */
public class HangmanModel{
    private String[] begriffe;
    private String aktuellerBegriff;
    private static final int ERLAUBTE_FALSCHE=6; //Der Hangman darf maximal 6 Körperteile gezeichnet werden
    private int falscheEingaben;
    private int richtigeEingaben;
    private int gesamtEingaben;
    private int score;
    private int runden;
    private char[] gerateneBuchstaben;

    public HangmanModel(){
    }

    public boolean eingabeUeberpruefen(char eingabe){

    }

    public static void begriffHinzufuegen(){
        try (PrintWriter out = new PrintWriter("HangmanBegriffe.txt", StandardCharsets.UTF_8)) {
            for(String zeile:zeilen){
                out.println(zeile);
            }
        }
    }

    public static void main(String []args){
        begriffHinzufuegen();
    }

    public void begriffEntfernen(int index){
        
    }
}