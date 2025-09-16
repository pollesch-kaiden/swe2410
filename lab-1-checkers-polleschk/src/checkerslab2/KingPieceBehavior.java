/*
 * Course: SWE2410
 * Spring 2025
 * Lab 2 - Checkers
 * Name: Kaiden Pollesch
 * Created: 1/22/2025
 */
package checkerslab2;

/**
 * This class represents the behavior of a king piece in the game of checkers.
 */
public class KingPieceBehavior extends SharedPieceActions {

    /**
     * This method returns the piece that is captured by the king piece.
     * @param square square to move to
     * @param piece piece to move
     * @return the piece that is captured by the king piece
     */
    @Override
    public Piece getCapturedPiece(Square square, Piece piece) {
        if (square.getY() == piece.getY() - 2 && Math.abs(square.getX() - piece.getX()) == 2 ||
                square.getY() == piece.getY() + 2 && Math.abs(square.getX() - piece.getX()) == 2) {
            return getMiddlePiece(square, piece);
        }
        return null;
    }

    /**
     * This method checks if the move is valid for the king piece.
     * @param square square to move to
     * @param piece piece to move
     * @return true if the move is valid for the king piece
     */
    @Override
    public boolean isValidOrdinaryMove(Square square, Piece piece) {
        return Math.abs(square.getY() - piece.getY()) == 1 &&
                Math.abs(square.getX() - piece.getX()) == 1;
    }
}
