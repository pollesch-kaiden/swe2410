/*
 * Course: SWE2410
 * Spring 2025
 * Lab 2 - Checkers
 * Name: Kaiden Pollesch
 * Created: 1/22/2025
 */
package checkerslab2;

/**
 * Represents a piece's behavior on the board.
 */
public class BlackPieceBehavior extends SharedPieceActions {

    /**
     * Find the piece at the given square if it were to be captured by moving this piece.
     * @param square square to move to
     * @param piece piece to move
     * @return null if the move cannot be made.
     */
    @Override
    public Piece getCapturedPiece(Square square, Piece piece) {
        if (!((square.getY() == piece.getY() -2 && Math.abs(square.getX() - piece.getX()) == 2))) {
            return null;
        } else {
            return getMiddlePiece(square, piece);
        }
    }

    /**
     * To check if a move is made correctly
     * @param square square to move to
     * @param piece piece to move
     * @return true if this piece can move to that square
     */
    @Override
    public boolean isValidOrdinaryMove(Square square, Piece piece) {
        return square.getY() == piece.getY() - 1 && Math.abs(square.getX() - piece.getX()) == 1;
    }
}
