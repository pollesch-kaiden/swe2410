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
public interface PieceBehaviorStrategy {

    /**
     * Find the piece at the given square if it were to be captured by moving this piece.
     * This is not actually capturing the piece, just identifying it.
     *
     * @param square The square to which this piece will move
     * @return null if the move cannot be made.
     *         Otherwise, return the piece that would be removed by moving to that square.
     * @throws IllegalStateException IllegalStateException.
     */
    Piece getCapturedPiece(Square square, Piece piece);

    /**
     * To check if a move is made correctly
     * @param square The square to which this piece will move
     * @return true  if this piece can move to that square
     * @throws IllegalStateException IllegalStateException.
     */
    boolean isValidOrdinaryMove(Square square, Piece piece);
}

