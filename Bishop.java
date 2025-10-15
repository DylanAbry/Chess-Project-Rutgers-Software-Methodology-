package chess;

public class Bishop extends Piece{
	
	// Bishop class
	
	public Bishop (char file, int rank, boolean isBlack) {
		super (file, rank, isBlack);		
	}
	
	@Override
	public boolean canMove (char startFile, int startRank, char newFile, 
			int newRank, Board board) {
		
		if (!isDiffSquare(startFile, startRank, newFile, newRank)) return false;
		
		if (!diagonalMove(startFile, startRank, newFile, newRank)) return false;
		
		if (!pathClear(startFile, startRank, newFile, newRank, board)) return false;
		
		Piece newLoc = board.getPiece(newFile, newRank);
		
		if (newLoc == null) {
			
			return true;
		}
		
		if (newLoc.isBlack != this.isBlack) return true;
		
		else return false;
		
	}
	
	@Override
	public Piece clone() {
	    return new Bishop(this.getFile(), this.getRank(), this.isBlack);
	}
	
	@Override
	public String getSymbol() {
		
		return ("B");
	}

}
