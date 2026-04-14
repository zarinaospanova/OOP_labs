package lab2;

public class Rook extends Piece {
    public Rook(Position a) {
        super(a);
    }

    @Override
    public boolean isLegalMove(Position b) {
        if (b == null || !b.isValid() || !a.isValid()) return false;
        return a.getRow() == b.getRow() || a.getCol() == b.getCol();
    }
}