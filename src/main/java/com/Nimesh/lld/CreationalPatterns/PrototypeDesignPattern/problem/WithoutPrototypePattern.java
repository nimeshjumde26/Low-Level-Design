package com.Nimesh.lld.CreationalPatterns.PrototypeDesignPattern.problem;

public class WithoutPrototypePattern {
    public static void main(String a[]){
        GameBoard gameBoard = new GameBoard();

        gameBoard.addPiece(new GamePiece("Red" ,1));
        gameBoard.addPiece(new GamePiece("Blue",5));
        gameBoard.showBoard();

        //Checkpoint in this state
        GameBoard copiedBoard = new GameBoard();
        for(GamePiece piece : gameBoard.getPieces()){
            copiedBoard.addPiece(new GamePiece(piece.getColor(), piece.getPosition()));
        }
        System.out.println("Copied Board");
        copiedBoard.showBoard();
    }
}
