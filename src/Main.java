/*
   The Template Method pattern establishes a fixed algorithm structure within an abstract class.
   Subclasses are allowed to implement specific steps of the algorithm,
   but they cannot modify the sequence or flow of execution predetermined by the parent class.
 */
public class Main {
    public static void main(String[] args) {
      
        System.out.println("  TEMPLATE METHOD PATTERN ");
    
        System.out.println("--- Joc 1: FOTBAL ---");
        Game football = new Football();
        football.play();  
        
        System.out.println("--- Joc 2: ȘAH ---");
        Game chess = new Chess();
        chess.play(); 
        
        
    }
}
