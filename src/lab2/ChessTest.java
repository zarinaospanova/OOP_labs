package lab2;

public class ChessTest {
    public static void main(String[] args) {
        Piece rook = new Rook(new Position(1, 1));
        Piece bishop = new Bishop(new Position(4, 4));
        Piece queen = new Queen(new Position(3, 3));
        Piece king = new King(new Position(5, 5));
        Piece knight = new Knight(new Position(4, 4));
        Piece pawn = new Pawn(new Position(2, 2));

        System.out.println("Rook to (1,8): " + rook.isLegalMove(new Position(1, 8)));
        System.out.println("Bishop to (6,6): " + bishop.isLegalMove(new Position(6, 6)));
        System.out.println("Queen to (3,7): " + queen.isLegalMove(new Position(3, 7)));
        System.out.println("King to (6,6): " + king.isLegalMove(new Position(6, 6)));
        System.out.println("Knight to (6,5): " + knight.isLegalMove(new Position(6, 5)));
        System.out.println("Pawn to (4,2): " + pawn.isLegalMove(new Position(4, 2)));
    }
}