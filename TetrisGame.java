package simple.tetris;

import java.util.Random;



public class TetrisGame implements java.io.Serializable{
    private Grid<Character> board;
    private Pieces currentPiece;
    private int score;
    private boolean isGameOver;

    public Pieces spawnPiece() {
        Random rand = new Random();
        int pick = rand.nextInt(7); // Generates a number from 0 to 6

        // Starting coordinates: x=4 (middle), y=0 (top)
        switch(pick) {
            case 0: currentPiece = new IPiece(4, 0); break;
            case 1: currentPiece = new JPiece(4, 0); break;
            case 2: currentPiece = new LPiece(4, 0); break;
            case 3: currentPiece = new OPiece(4, 0); break; // Square
            case 4: currentPiece = new SPiece(4, 0); break;
            case 5: currentPiece = new TPiece(4, 0); break;
            case 6: currentPiece = new ZPiece(4, 0); break;
            default: currentPiece = new TPiece(4, 0); // Fallback
        }

        // Immediate collision check: If the piece spawns on top of 
        // existing blocks, the game is over.
        if (chkCollision(0, 0)) {
            isGameOver = true;
        }

        return currentPiece;
    }
    
    TetrisGame(){

         board = new Grid<Character>(10, 20);

         score = 0;

         spawnPiece();

    }
    
    private boolean chkCollision(int dx, int dy) {
    for (int row = 0; row < currentPiece.getShape().length; row++) {
            for (int col = 0; col < currentPiece.getShape()[row].length; col++) {

                // ONLY check collision if there is an actual block in the 3x3 grid
                if (currentPiece.getShape()[row][col] == 1) {
                    int targetX = currentPiece.getX() + col + dx;
                    int targetY = currentPiece.getY() + row + dy;

                    // 1. Check Wall/Floor Bounds
                    if (targetX < 0 || targetX >= 10 || targetY >= 20) {
                        return true;
                    }

                    // 2. Check for negative Y (don't check board if piece is above the ceiling)
                    if (targetY < 0) {
                        continue; 
                    }

                    // 3. Check for existing blocks on the board
                    if (board.getT(targetX, targetY) != null) {
                        return true; 
                    }
                }
            }
        }
        return false; // Everything is clear
    }

    
    public void attemptMove(int dx, int dy) {
        if (chkCollision(dx, dy) == false) {
            currentPiece.movePiece(dx, dy);
        }
    }    
    
    public void update() {
        if (chkCollision(0, 1)) {
            lockPiece();
            clearLines(); // <--- CALL IT HERE
            spawnPiece();

            // Check if the new piece immediately collides (Game Over check)
            if (chkCollision(0, 0)) {
                isGameOver = true;
            }
        } 
        else {
            currentPiece.movePiece(0, 1);
        }
    }
    
    
    public void lockPiece(){
       for(int row = 0; row < currentPiece.getShape().length ; row++){
                for(int col = 0; col < currentPiece.getShape()[row].length; col++){
                    if (currentPiece.getShape()[row][col] == 1) {
                        int realX = currentPiece.getX() + col;
                        int realY = currentPiece.getY() + row;
                        if (realX >= 0 && realX < 10 && realY >= 0 && realY < 20) {
                            board.setT(realX, realY, '#'); // We use '#' to represent a locked block
                        }
                }

            }

        }
    }
    
    
    public void printBoard() {
        // Top Border
        System.out.println("============"); 

        for (int y = 0; y < 20; y++) {
            System.out.print("|"); // Left wall

            for (int x = 0; x < 10; x++) {
                // 1. Check if the falling piece is at this exact (x, y)
                boolean isPiece = false;
                int relX = x - currentPiece.getX();
                int relY = y - currentPiece.getY();

                // Safe check: Is (x,y) inside the current piece's shape array?
                if (relY >= 0 && relY < currentPiece.getShape().length) {
                    if (relX >= 0 && relX < currentPiece.getShape()[relY].length) {
                        if (currentPiece.getShape()[relY][relX] == 1) {
                            isPiece = true;
                        }
                    }
                }

                // 2. Priority Drawing: Piece > Board > Empty
                if (isPiece) {
                    System.out.print("[]"); // Falling piece
                } else if (board.getT(x, y) != null) {
                    System.out.print("##"); // Locked blocks
                } else {
                    System.out.print(". "); // Empty background (dot + space)
                }
            }
            System.out.println("|"); // Right wall
        }
        System.out.println("============");
        System.out.println("Score: " + score);
    }

    public void clearLines() {
        int linesThisTurn = 0;
        // We check each Y (row) from right (19) to left (0)
        for (int y = 19; y >= 0; y--) {
            boolean isFull = true;
            // Scan across all X (columns) for this specific Y
            for (int x = 0; x < 10; x++) {
                if (board.getT(x, y) == null) {
                    isFull = false; // Found a hole! Row isn't full.
                    break;
                }
            }

            if (isFull) {
                
                linesThisTurn++;

                // Shift everything above this row down
                for (int shiftY = y; shiftY > 0; shiftY--) {
                    for (int x = 0; x < 10; x++) {
                        // Pull the value from the row above [x][shiftY-1]
                        board.setT(x, shiftY, board.getT(x, shiftY - 1));
                    }
                }

                // Clear the very top row since everything moved down
                for (int x = 0; x < 10; x++) {
                    board.setT(x, 0, null);
                }

                // Since we shifted rows down, we need to check this SAME Y index again
                y++; 
            }
            
            if(linesThisTurn > 0){
                score += currentPiece.getClearBonus(linesThisTurn);
            }
        }
    }

    public void attemptRotate() {
        // 1. Save old shape in case we hit a wall
        int[][] oldShape = currentPiece.getShape();

        currentPiece.rotate();

        // 2. If rotating causes a collision, undo it!
        if (chkCollision(0, 0)) {
            // You'll need a way to set the shape back, 
            // or just pass oldShape to a setter.
            currentPiece.setShape(oldShape); 
            
        }
    }
    
    public void hardDrop() {
        // We continue moving down until we hit a collision
        while (!chkCollision(0, 1)) {
            // We delegate the movement to the Piece object (Encapsulation)
            currentPiece.movePiece(0, 1);
            score += 2; // Reward the player with a small bonus for hard dropping!
        }

        // Once it hits the bottom, we trigger the standard landing logic
        lockPiece();
        clearLines();
        spawnPiece();

        if (chkCollision(0, 0)) {
            isGameOver = true;
        }
    }

    
    
    
    public int getScore(){ return score; }

    public boolean getGameState(){ return isGameOver; }
    
    public Pieces getCurrentPiece(){
        return currentPiece;
    }
    public Grid getBoard(){
        return board;
    }

}