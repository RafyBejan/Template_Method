
public abstract class Game {

    public final void play() {
        initialize();
        startPlay();
        playGame();
        endPlay();
    }
    
    protected abstract void initialize();
    protected abstract void startPlay();
    protected abstract void playGame();
    protected abstract void endPlay();
}
