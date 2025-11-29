public class Poly {
    private final static int MAX_WIDTH = 4;
    private final static int MAX_HEIGHT = 4;

    private String [][] currentPoly;
    private int locationY [][];
    private int locationX [][];
    
    public void show(String [][] board) {
        // System.out.println("show");
        for(int i=0; i< MAX_HEIGHT; i++) {
            for(int j=0; j< MAX_HEIGHT; j++) {
                // System.out.print(currentPoly[i][j]);
                if(currentPoly[i][j].equals("■")){
                    if(locationY[i][j] < 0) {
                        continue;
                    }
                    // System.out.print(locationY[i][j] + "/" + locationX[i][j]);
                    
                    board[locationY[i][j]][locationX[i][j]] = currentPoly[i][j];
                    
                } 
            }
            // System.out.println();
        }
    }

    public void down() {

        for(int i=0; i< MAX_HEIGHT; i++) {
            for(int j=0; j< MAX_HEIGHT; j++) {
                
                locationY[i][j]++;
                
            }
        }
    }

    public void left() {
        for(int i=0; i< MAX_HEIGHT; i++) {
            for(int j=0; j< MAX_HEIGHT; j++) {
                
                locationX[i][j]--;
                
            }
        }
    }

    public void right() {
        for(int i=0; i< MAX_HEIGHT; i++) {
            for(int j=0; j< MAX_HEIGHT; j++) {
                
                locationX[i][j]++;
                 
            }
        }
    }


    // □ ■ ■
    // □ ■ ■
    // □ □ □ 
    public boolean hasLeftCrash(Board board) {
         for(int y=0; y< MAX_HEIGHT; y++){
            for(int x=0; x< MAX_HEIGHT; x++) {
                if(currentPoly[y][x].equals("■")){
                    if(board.existsPoly(locationX[y][x]-1, locationY[y][x])) { return true; }

                        break;
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public boolean hasRightCrash(Board board) {
        for(int y=0; y< MAX_HEIGHT; y++){
            for(int x=0; x< MAX_HEIGHT; x++) {
                if(currentPoly[y][x].equals("■")){
                    if(board.existsPoly(locationX[y][x]+1, locationY[y][x])) { return true; }

                        break;
                } else {
                    continue;
                }
            }
        }
        return false;
    }
    public boolean isSideLeft(int leftIndex) {

        for(int i=0; i< MAX_HEIGHT; i++) {
            for(int j=0; j< MAX_HEIGHT; j++) {
                if(currentPoly[i][j].equals("■")){
                        if(locationX[i][j] == leftIndex) return true;
                } 
            }
        }
        return false;
    }
    public boolean isSideRight(int rightIndex) {

        for(int i=0; i< MAX_HEIGHT; i++) {
            for(int j=0; j< MAX_HEIGHT; j++) {
                if(currentPoly[i][j].equals("■")){
                        if(locationX[i][j] == rightIndex) return true;
                } 
            }
        }
        return false;
    }

    public boolean isGround(int groundIndex) {
        for(int i=0; i< MAX_HEIGHT; i++) {
            for(int j=0; j< MAX_HEIGHT; j++) {
                if(currentPoly[i][j].equals("■")){
                        if(locationY[i][j] == groundIndex) return true;
                } 
            }
        }
        return false;
    }
    public Poly() {
        generatePoly();
        
    }

    public void registerPoly(Board board) {
        board.register(currentPoly, locationX, locationY);
    }
    
    public void generatePoly() {
        int randnum = (int)((Math.random()*6) + 1); // 랜덤 poly 선택
        
        switch(randnum) {
            case 1:
                String [][] newPoly1 = {
                    {"□", "□", "□", "□"}, //012
                    {"□", "□", "□", "□"},
                    {"■", "■", "■", "■"},
                    {"□", "□", "□", "□"}
                    // □ □ □ □
                    // □ □ □ □
                    // ■ ■ ■ ■ 
                    // □ □ □ □
                };
                currentPoly = newPoly1;
                break;
            case 2:
                String [][] newPoly2 = {
                    {"□", "□", "□", "□"}, //012
                    {"□", "□", "□", "■"},
                    {"□", "■", "■", "■"},
                    {"□", "□", "□", "□"}
                };
                currentPoly = newPoly2;
                break;
            case 3:
                String [][] newPoly3 = {
                    {"□", "□", "□", "□"}, //012
                    {"■", "□", "□", "□"},
                    {"■", "■", "■", "□"},
                    {"□", "□", "□", "□"}
                };
                // □ □ □ □   □ □ □ □
                // ■ □ □ □   □ □ □ ■
                // ■ ■ ■ □   □ ■ ■ ■
                // □ □ □ □   □ □ □ □ 
                currentPoly = newPoly3;
                break;
            case 4:
                String [][] newPoly4 = {
                    {"□", "□", "□", "□"}, //012
                    {"□", "□", "■", "■"},
                    {"□", "■", "■", "□"},
                    {"□", "□", "□", "□"}
                };
                currentPoly = newPoly4;
                break;
            case 5:
                String [][] newPoly5 = {
                    {"□", "□", "□", "□"}, //012
                    {"■", "■", "□", "□"},
                    {"□", "■", "■", "□"},
                    {"□", "□", "□", "□"}
                };
                // □ □ □ □   □ □ □ □
                // □ □ ■ ■   ■ ■ □ □
                // □ ■ ■ □   □ ■ ■ □  
                // □ □ □ □   □ □ □ □
                currentPoly = newPoly5;
                break;
            case 6:
                String [][] newPoly6 = {
                    {"□", "□", "□", "□"}, //012
                    {"□", "■", "■", "□"},
                    {"□", "■", "■", "□"},
                    {"□", "□", "□", "□"}
                };
                // □ □ □ □
                // □ ■ ■ □
                // □ ■ ■ □ 
                // □ □ □ □
                currentPoly = newPoly6;
                break;
            case 7:
                String [][] newPoly7 = {
                    {"□", "□", "□", "□"}, //012
                    {"□", "■", "□", "□"},
                    {"■", "■", "■", "□"},
                    {"□", "□", "□", "□"}
                };
                // □ □ □ □
                // □ ■ □ □
                // ■ ■ ■ □ 
                // □ □ □ □
                currentPoly = newPoly7;
                break;
        }

        // currentPoly = new String[][]{
        //             {"□", "□", "□"}, //012
        //             {"■", "■", "■"},
        //             {"□", "■", "□"}
        //         };
        
        randnum = (int)((Math.random()*6) + 1); // 랜덤 X 좌표 선택

        if(randnum <= 5) {
            locationX = new int [][] {
                {randnum, randnum+1, randnum+2, randnum+3},
                {randnum, randnum+1, randnum+2, randnum+3},
                {randnum, randnum+1, randnum+2, randnum+3},
                {randnum, randnum+1, randnum+2, randnum+3}
            };    
        } else {
            locationX = new int [][] {
                {randnum, randnum-1, randnum-2, randnum-3},
                {randnum, randnum-1, randnum-2, randnum-3},
                {randnum, randnum-1, randnum-2, randnum-3},
                {randnum, randnum-1, randnum-2, randnum-3}
            };    
        }
        
        locationY = new int[][]{
            {-4, -4, -4, -4},
            {-3, -3, -3, -3},
            {-2, -2, -2, -2},
            {-1, -1, -1, -1}
        };
    }

    public boolean hasCrash(String [][] board) {
        int x = 0;
        int y = MAX_HEIGHT-1;
        
        while(x <  MAX_HEIGHT) {
            // System.out.println("---- test1 ----");
            while(y >= 0) {
                // System.out.println("---- test2 ----");
                // System.out.println("y : " + y);
                if(currentPoly[y][x].equals("■")) {
                    if(locationY[y][x] < 0) {
                        return false;
                    }
                    if((locationY[y][x]+1) > 21) {
                        return true;
                    }
                    if(board[locationY[y][x]+1][locationX[y][x]].equals("■")) {
                        // System.out.println("y pos : " + (locationY[y][x]+1));
                        // System.out.println("x pos : " + locationX[y][x]);
                        // System.out.println("Crash!");
                        return true;
                    } else {
                        break;
                    }
                } else if(currentPoly[y][x].equals("□")) {
                    y--;
                }
            }
            y = MAX_HEIGHT-1;
            x++;
        }

        return false;
    }
    public void rotate() {
        
        String temp1 = currentPoly[0][0];
        String temp2 = currentPoly[0][1];
        String temp3 = currentPoly[1][0];
        String temp4 = currentPoly[1][1];

        // System.out.println("before currentPoly");
        // for(int i=0; i< MAX_HEIGHT; i++) {
        //     for(int j=0; j< MAX_HEIGHT; j++) {
        //         System.out.print(currentPoly[i][j]);
        //     }
        //     System.out.println();
        // }
        //  0 1 2 3
        //0 □ ■ □ □
        //1 □ ■ ■ □
        //2 □ ■ □ □ 
        //3 □ □ □ □

        currentPoly[0][0] = currentPoly[3][0];
        currentPoly[0][1] = currentPoly[2][0];
        currentPoly[1][0] = currentPoly[3][1];
        currentPoly[1][1] = currentPoly[2][1];

        currentPoly[2][0] = currentPoly[3][2];
        currentPoly[2][1] = currentPoly[2][2];
        currentPoly[3][0] = currentPoly[3][3];
        currentPoly[3][1] = currentPoly[2][3];

        currentPoly[2][2] = currentPoly[1][2];
        currentPoly[2][3] = currentPoly[0][2];
        currentPoly[3][2] = currentPoly[1][3];
        currentPoly[3][3] = currentPoly[0][3];

        currentPoly[0][2] = temp3;
        currentPoly[0][3] = temp1;
        currentPoly[1][2] = temp4;
        currentPoly[1][3] = temp2;
        // System.out.println("after currentPoly");
        // for(int i=0; i< MAX_HEIGHT; i++) {
        //     for(int j=0; j< MAX_HEIGHT; j++) {
        //         System.out.print(currentPoly[i][j]);
        //     }
        //     System.out.println();
        // }


        // System.out.println("before currentLocationX");
        // for(int i=0; i< MAX_HEIGHT; i++) {
        //     for(int j=0; j< MAX_HEIGHT; j++) {
        //         System.out.print(locationX[i][j] + ",");
        //     }
        //     System.out.println();
        // }
        // locationX[0][2] = locationX[0][0];
        // locationX[0][1] = locationX[1][0];
        // locationX[0][0] = locationX[2][0];
        // locationX[1][0] = locationX[2][1];
        // locationX[2][0] = locationX[2][2];
        // locationX[2][1] = locationX[1][2];
        // locationX[2][2] = tmpX2;
        // locationX[1][2] = tmpX1;
        // System.out.println("after currentLocationX");
        // for(int i=0; i< MAX_HEIGHT; i++) {
        //     for(int j=0; j< MAX_HEIGHT; j++) {
        //         System.out.print(locationX[i][j] + ",");
                
        //     }
        //     System.out.println();
        // }


        // System.out.println("before currentLocationY");
        // for(int i=0; i< MAX_HEIGHT; i++) {
        //     for(int j=0; j< MAX_HEIGHT; j++) {
        //         System.out.print(locationY[i][j] + ",");
        //     }
        //     System.out.println();
        // }
        // locationY[0][2] = locationY[0][0];
        // locationY[0][1] = locationY[1][0];
        // locationY[0][0] = locationY[2][0];
        // locationY[1][0] = locationY[2][1];
        // locationY[2][0] = locationY[2][2];
        // locationY[2][1] = locationY[1][2];
        // locationY[2][2] = tmpY2;
        // locationY[1][2] = tmpY1;
        // System.out.println("after currentLocationY");
        // for(int i=0; i< MAX_HEIGHT; i++) {
        //     for(int j=0; j< MAX_HEIGHT; j++) {
        //         System.out.print(locationY[i][j] + ",");
                
        //     }
        //     System.out.println();
        // }
    }
}

