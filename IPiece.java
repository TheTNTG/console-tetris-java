package simple.tetris;
public class IPiece extends Pieces {
    private static final int[][] I_SHAPE = {{1},{1},{1},{1}};  
    
    public IPiece(int x, int y) {
        super(x, y, I_SHAPE);
    }
    
    @Override
    public int getClearBonus(int lines) {

        switch(lines){
            case 1 : 
                return lines;
            case 2 : 
                return lines+50;
            case 3 : 
                return lines+75;
            case 4 : 
                return lines+100;
            default: 
                return lines;
        }
    }
    
    
}
