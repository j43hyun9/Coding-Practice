import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.List;
import java.awt.Panel;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;

public class KeyEventHandler extends JFrame{

    Board board;
    private int currentKey = 0;
    private int LEFT = 37;
    private int RIGHT = 39;
    private int RSHIFT = 16;

    public KeyEventHandler(Board board){
        init();
        this.board = board;
    }
    // 16 R-Shift
    // 37 좌 우39  
    public void execute() {
        if(LEFT == currentKey) {
            board.moveLeft();
        } else if (RIGHT == currentKey) {
            board.moveRight();
        } else if (RSHIFT == currentKey) {
            board.moveRotate();
        } 
        currentKey = 0;
    }
    public void init() {
        setTitle("눌린 키 확인");
        setSize(200, 200);
        setVisible(true);
 
        Panel p = new Panel();
        List l = new List(5); // List에 focus를 주기위함.
        p.add(l);
        add(p);

        l.addKeyListener(new KeyListener() {
            {

            }
            @Override
            public void keyTyped(KeyEvent e) {
                // TODO Auto-generated method stub
                // throw new UnsupportedOperationException("Unimplemented method 'keyTyped'");
            }

            @Override
            public void keyPressed(KeyEvent e) {
                // TODO Auto-generated method stub
                // System.out.println("e.getKeyText : " + e.getKeyText(0));
                // System.out.println("e.getKeyCode : " + e.getKeyCode());
                currentKey = e.getKeyCode();
                
                // throw new UnsupportedOperationException("Unimplemented method 'keyPressed'");
            }

            @Override
            public void keyReleased(KeyEvent e) {
                // TODO Auto-generated method stub
                // throw new UnsupportedOperationException("Unimplemented method 'keyReleased'");
            }
            
        });
    }

}
