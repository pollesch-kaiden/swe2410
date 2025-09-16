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
public abstract class SharedPieceActions implements PieceBehaviorStrategy {

    /**
     * method to check if the move is valid
     * @param square square
     * @param piece piece
     * @return true if the move is valid
     */
    public Piece getMiddlePiece(Square square, Piece piece) {
        int middleX = (square.getX() + piece.getX()) / 2;
        int middleY = (square.getY() + piece.getY()) / 2;
        return BoardController.getSquare(middleX, middleY).getPiece();
    }

    /**
     * method to get the captured piece
     * @param square square
     * @param piece piece
     * @return captured piece
     */
    public abstract Piece getCapturedPiece(Square square, Piece piece);
}
