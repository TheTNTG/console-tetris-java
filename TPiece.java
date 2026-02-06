package simple.tetris;
public class TPiece extends Pieces{
    //2x3
    private static final int[][] T_SHAPE = {{0, 1, 0},
                                            {1, 1, 1}};
    
    public TPiece(int x, int y){
            super(x,y,T_SHAPE);
    }
    @Override
    public int getClearBonus(int lines) {
        switch(lines){
            case 1 : 
                return lines;
            case 2 : 
                return lines+50;
            case 3 : 
                return lines+100;
            default: 
                return lines;
        }
    }
}
