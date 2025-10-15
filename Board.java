package chess;

import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
public class Board {
	
	// The board class, which will be responsible for tracking the pieces, updating and resetting if requested
	private Map<String, Piece> boardLayout;
	
	public Board() {
		
		boardLayout = new HashMap<>();
		
	}
	
	public void setBeginningPositions() {
		
		boardLayout.clear();
		
		// Pawn setup		
		for (char i = 'a'; i <= 'h'; i++) {
			
			boardLayout.put(i + "2", new Pawn(i, 2, false));
			boardLayout.put(i + "7", new Pawn(i, 7, true));
		}
		
		// Rook setup
		boardLayout.put("a1", new Rook('a', 1, false));
		boardLayout.put("h1", new Rook('h', 1, false));
		boardLayout.put("a8", new Rook('a', 8, true));
		boardLayout.put("h8", new Rook('h', 8, true));
		
		// Knight setup
		boardLayout.put("b1", new Knight('b', 1, false));
		boardLayout.put("g1", new Knight('g', 1, false));
		boardLayout.put("b8", new Knight('b', 8, true));
		boardLayout.put("g8", new Knight('g', 8, true));
		
		// Bishop setup
		boardLayout.put("c1", new Bishop('c', 1, false));
		boardLayout.put("f1", new Bishop('f', 1, false));
		boardLayout.put("c8", new Bishop('c', 8, true));
		boardLayout.put("f8", new Bishop('f', 8, true));
		
		// Queen setup
		boardLayout.put("d1", new Queen('d', 1, false));
		boardLayout.put("d8", new Queen('d', 8, true));
		
		// King setup
		boardLayout.put("e1", new King('e', 1, false));
		boardLayout.put("e8", new King('e', 8, true));			
	}
	
	public boolean pathClear(char startFile, int startRank, char newFile, int newRank) {
		
		int fileDirection = Integer.compare(newFile, startFile);
	    int rankDirection = Integer.compare(newRank, startRank);
	    
	    char netFile = (char)(startFile + fileDirection);
	    int netRank = startRank + rankDirection;
	    while (!(netFile == newFile && netRank == newRank)) {
	    	
	    	if (!isEmpty(netFile, netRank)) return false;
	    	
	    	netFile += fileDirection;
	    	netRank += rankDirection;
	    }
	    
	    return true;
	}
	
	public Piece getPiece(char file, int rank) {
		
	    return boardLayout.get(file + String.valueOf(rank));
	}
	public ArrayList<Piece> getAllPieces() {
		
		return new ArrayList<>(boardLayout.values());
	}
	public boolean isEmpty(char file, int rank) {
		
	    return !boardLayout.containsKey(file + String.valueOf(rank));
	}
	public void setPiece(char file, int rank, Piece piece) {
		
		if (piece == null) {
	        boardLayout.remove(file + String.valueOf(rank)); // clear the square
	    } else {
	        boardLayout.put(file + String.valueOf(rank), piece);
	        piece.setNewPosition(file, rank);
	    }
	}
	
	public Piece locateKing(Chess.Player player) {
		
		for (Piece piece : boardLayout.values()) {
	        if (piece instanceof King &&
	            piece.isBlack == (player == Chess.Player.black)) {
	            return piece;
	        }
	    }
	    return null;
	}
	
	public Board copy() {
	    Board newBoard = new Board();
	    for (Map.Entry<String, Piece> entry : this.boardLayout.entrySet()) {
	        Piece piece = entry.getValue();
	        if (piece != null) {
	            Piece cloned = piece.clone();
	            newBoard.boardLayout.put(entry.getKey(), cloned);
	        }
	    }
	    return newBoard;
	}
	
	public ArrayList<ReturnPiece> returningPieces() {
		
		ArrayList<ReturnPiece> pieces = new ArrayList<>();
		for (Piece piece: boardLayout.values()) {
			
			ReturnPiece pieceToReturn = new ReturnPiece();
			pieceToReturn.pieceFile = ReturnPiece.PieceFile.valueOf(
		            String.valueOf(piece.getFile()).toLowerCase()
		        );
		    pieceToReturn.pieceRank = piece.getRank();
			
			String typeStr = (piece.isBlack ? "B" : "W") + piece.getSymbol();
	        pieceToReturn.pieceType = ReturnPiece.PieceType.valueOf(typeStr);
			
			pieces.add(pieceToReturn);
		}
		
		return pieces;
	}
	
}
