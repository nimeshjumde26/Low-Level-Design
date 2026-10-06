package com.Nimesh.lld.CreationalPatterns.PrototypeDesignPattern.solution;

public class WithPrototypePattern {
    public static void main(String a[]) {
        GameBoard gameBoard = new GameBoard();
        gameBoard.addPiece(new GamePiece("Red" ,1));
        gameBoard.addPiece(new GamePiece("Blue" , 5));
        gameBoard.showBoard();

        //Checkpoint in this state
        GameBoard copiedBoard = gameBoard.clone();

        System.out.println("Copied Board");
        copiedBoard.showBoard();
    }
}
