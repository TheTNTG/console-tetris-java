package simple.tetris;
public class ZPiece extends Pieces {
    private static final int[][] Z_SHAPE = {{1, 1, 0},
                                            {0, 1, 1}};
    public ZPiece(int x, int y) {
        super(x, y, Z_SHAPE);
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
