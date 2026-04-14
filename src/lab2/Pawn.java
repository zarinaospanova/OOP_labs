package lab2;

public class Pawn extends Piece {
    public Pawn(Position a) {
        super(a);
    }

    @Override
    public boolean isLegalMove(Position b) {
        if (b == null || !b.isValid() || !a.isValid()) return false;

        int rowDiff = b.getRow() - a.getRow();
        int colDiff = Math.abs(b.getCol() - a.getCol());

        // simple pawn logic: forward by 1, or forward by 2 from starting row 2
        if (colDiff == 0 && rowDiff == 1) {
            return true;
        }
        return colDiff == 0 && a.getRow() == 2 && rowDiff == 2;
    }
}