package chess;

public interface Move {
	
	// The move interface will have the main say in whether the piece can move or not, passed to all piece classes!
	boolean canMove (char startFile, int startRank, char newFile, int newRank, Board board);
}

