
public class Football extends Game {
    
    @Override
    protected void initialize() {
        System.out.println(" Inițializare - Pregătim terenul și mingea");
    }
    
    @Override
    protected void startPlay() {
        System.out.println("  Start - Arbitrul fluieră începutul meciului!");
    }
    
    @Override
    protected void playGame() {
        System.out.println(" Joc - Jucătorii pasează mingea și încearcă să marcheze!");
        System.out.println("  GOL! Scor 1-0");
    }
    
    @Override
    protected void endPlay() {
        System.out.println("  Final - Meciul s-a terminat. Rezultat final 2-1");
       
    }
}
