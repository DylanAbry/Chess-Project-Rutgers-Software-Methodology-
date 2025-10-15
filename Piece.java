package chess;

public abstract class Piece extends MoveAbstractClass{
	
	// What features does EVERY piece share??
	protected char file;
	protected int rank;
	protected boolean isBlack;
	
	public Piece (char pieceFile, int pieceRank, boolean isBlack) {
		
		this.file = pieceFile;
		this.rank = pieceRank;
		this.isBlack = isBlack;
	}
	
	public char getFile() {
		
		return file;
	}
	
	public int getRank() {
		
		return rank;
	}
	
	public boolean getIsBlack() {
		
		return isBlack;
	}
	
	public void setNewPosition(char file, int rank) {
		
		this.file = file;
		this.rank = rank;
	}
	
	@Override
    public abstract boolean canMove(char startFile, int startRank, char newFile, int newRank, Board board);
	
	public abstract Piece clone();
	
	public abstract String getSymbol();
}
