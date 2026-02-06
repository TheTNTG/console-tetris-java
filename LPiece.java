package simple.tetris;
public class LPiece extends Pieces{
    
    private static final int[][] L_SHAPE = {{1, 0},
                                            {1, 0}, 
                                            {1, 1}};
    
    public LPiece(int x, int y){
            super(x,y,L_SHAPE);
    }
    
    @Override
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

