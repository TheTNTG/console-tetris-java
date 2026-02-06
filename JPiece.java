package simple.tetris;
public class JPiece extends Pieces{
    //3x3
    private static final int[][] J_SHAPE = {
                                            {0, 0, 1},
                                            {0, 0, 1}, 
                                            {0, 1, 1}
                                            };
    
    public JPiece(int x, int y){
            super(x,y,J_SHAPE);
    }
    public int getClearBonus(int lines) {
        switch(lines){
            case 1 : 
                return lines;
            case 2 : 
                return lines+100;
            default: 
                return lines;
        }
    }
}

