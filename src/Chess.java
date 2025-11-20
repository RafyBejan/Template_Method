
public class Chess extends Game {
    
    @Override
    protected void initialize() {
        System.out.println("Inițializare - Așezăm piesele pe tablă");
    }
    
    @Override
    protected void startPlay() {
        System.out.println("  Start - Jocul începe. Albul mută primul!");
    }
    
    @Override
    protected void playGame() {
        System.out.println("  Joc - Jucătorii fac mutări strategice");
        System.out.println("  Mutare spectaculoasă cu Calul!");
    
    }
    
    @Override
    protected void endPlay() {
        System.out.println("  Final - Jocul s-a terminat. Albul a câștigat!");
    }   
}
