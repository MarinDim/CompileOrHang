public class HangmanController{
    private HangmanModel model;
    private HangmanStart startScreen;
    private HangmanPlay playScreen;
    private HangmanEnd endScreen;

    public HangmanController(model, startScreen, playScreen, endScreen){
        this.model = model;
        this.startScreen = startScreen;
        this.playScreen = playScreen;
        this.endScreen = endScreen;
    }
}