import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Tetris {
    public static void main(String [] args) {
        Poly poly = new Poly();
        Board board = new Board(poly);
        KeyEventHandler keyhandler = new KeyEventHandler(board);
        while(true) {
            keyhandler.execute();
            // System.out.print("\033[H\033[2J");
            // System.out.flush();
            clearScreen();
            board.show();
            // System.out.println("call gravity");
            board.gravity();
            // System.out.println("ret gravity");

            board.lineCheck();
            // System.out.println("call clear");
            board.clear();
            
            // System.out.println("ret clear");
            try  {
            Thread.sleep(100);
            } catch(InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void clearScreen() {
        try {
            String os = System.getProperty("os.name");
            
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
