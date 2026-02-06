package simple.tetris;
public class SPiece extends Pieces {
    private static final int[][] S_SHAPE = {{0, 1, 1}, 
                                            {1, 1, 0}};
    public SPiece(int x, int y) {
        super(x, y, S_SHAPE);
    }
    @Override
    public int getClearBonus(int lines) {
        // The I-piece is the only one that can clear 4 lines (a Tetris)
        // Let's give it a massive multiplier if it clears 4 lines.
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
