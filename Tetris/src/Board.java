import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Board {

    // □ ■
    String [][] board;
    Poly poly;

    Map<String[][], int[][][]> polyList = new HashMap();
    // poly - locationX, locationY

    public Board(Poly poly) {
        String [][] newBoard = new String[22][12];
        for(int j=0; j<22; j++) {
            for(int i=0; i<12; i++) {
                newBoard[j][i] = "□";
            }
        }
        this.poly = poly;
        this.board = newBoard;
    }

    public void show() {
        // System.out.println("call show");
        poly.show(board);
        for(int j=0; j<22; j++) {
            for(int i=0; i<12; i++) {
                System.out.print(board[j][i]);
            }
            
        

            System.out.println(" ---> "+ (j+1));
        }
    }

    public void register(String [][] poly, int [][] locationX, int [][] locationY) {
        
        int [][][] locations = {locationX, locationY};
        this.polyList.put(poly, locations);
    }

    public void clear() {
        for(int j=0; j<22; j++) {
            for(int i=0; i<12; i++) {
                board[j][i] = "□";
           }
        }

        for(Map.Entry<String[][], int[][][]> entry:polyList.entrySet()) {
            String [][] key = entry.getKey();
            int [][][] value = entry.getValue();
            int [][] locationX= value[0];
            int [][] locationY = value[1];
            int voidCnt = 0;
            for(int i=0; i<4; i++) {
                for(int j=0; j<4; j++) {
                    // System.out.print(key[i][j]);
                    if(key[i][j].equals("■")) {
                            if(locationY[i][j] < 0) { continue; }
                        try {
                            
                            board[locationY[i][j]][locationX[i][j]] = "■";
                        } catch(Exception e) {
                            // System.out.println("{");
                            // System.out.println("ypos : " + locationY[i][j]);
                            // System.out.println("xpos : " + locationX[i][j]);
                            // System.out.println("}");
                            e.printStackTrace();
                        }
                    } else {
                        voidCnt++;
                    }
                }
                // System.out.println();
            }

            if(voidCnt == 16) {
                System.out.println("빈 poly 삭제");
                voidCnt = 0;
                polyList.remove(key);
            }
        }
    }

    public void lineCheck() {
        int check = 0;
        ArrayList<Integer> targetLine = new ArrayList<>();

        
        for(int j=0; j<22; j++) {
            for(int i=0; i<12; i++) {
                if(board[21-j][i].equals("■")) {
                    check++;
                } else if(board[21-j][i].equals("□")) {
                    check = 0;
                    break;
                }

            }
            if(check == 12) {
                check = 0;
                // System.out.println("targetLine add! -> " + (21-j));
                targetLine.add(21-j);
            }
        }
        for(int i=0; i<targetLine.size(); i++) {
            // System.out.println("line Delete");
            int target_height = targetLine.removeFirst();
            for(Map.Entry<String[][], int[][][]> entry:polyList.entrySet()) {
                String [][] key = entry.getKey();
                int [][][] value = entry.getValue();
                int [][] locationX= value[0];
                int [][] locationY = value[1];
                int voidCnt = 0;
                // System.out.println("targetLine Size " + targetLine.size());
                
                
                for(int k=0; k<3; k++) {
                    for(int m=0; m<3; m++) {
                        if(key[k][m].equals("■")) {
                            if(locationY[k][m] == target_height) {
                                key[k][m] = "□";
                            } else {
                                continue;
                            }
                        }
                    }
                } 
             }
            for(Map.Entry<String[][], int[][][]> entry:polyList.entrySet()) {
                String [][] key = entry.getKey();
                int [][][] value = entry.getValue();
                int [][] locationX= value[0];
                int [][] locationY = value[1];
                int voidCnt = 0;
                // System.out.println("targetLine update ");
                // ■ ■ ■       ■ ■ ■      
                // ■ ■ ■ - - > ■ ■ ■
                // ■ ■ ■       ■ ■ ■
                // ■ ■ ■       □ □ □ 
                for(int k=0; k<4; k++) {
                    for(int m=0; m<4; m++) {
                        if(key[k][m].equals("■")) {
                            for(int n=target_height; n > 0; n--) {
                                if(locationY[k][m] == (n-1)) {
                                    locationY[k][m]--;
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                } 
             }
        }
            }
        
    

    public void gravity() {
        if(poly.isGround(21) || poly.hasCrash(board)) {
            // System.out.println("isGround : " + poly.isGround(21));
            // System.out.println("hasCrash : " + poly.hasCrash(board));
            poly.registerPoly(this);
            poly.generatePoly();
            return;
        }
        poly.down();
    }

    public void moveLeft(){
        if(poly.isSideLeft(0)) {
            return;
        } else if(poly.hasLeftCrash(this)) {
            return;
        }
        poly.left();
        
    }
    public void moveRight(){
        if(poly.isSideRight(11)) {
            return;
        } else if(poly.hasRightCrash(this)) {
            return;
        }
        poly.right();
    }
    public void moveRotate(){
        // System.out.println("call rotate");
        poly.rotate();
    }

    public boolean existsPoly(int xpos, int ypos) {
        // System.out.println("xpos : " + xpos);
        // System.out.println("ypos : " + ypos);
        if(xpos < 0 || xpos > 11) {
            return false;
        } else if (ypos < 0 || ypos > 21){
            return false;
        }
        else if(board[ypos][xpos] == "■") {
            return true;
        } else {
            return false;
        }
        
    }
}
