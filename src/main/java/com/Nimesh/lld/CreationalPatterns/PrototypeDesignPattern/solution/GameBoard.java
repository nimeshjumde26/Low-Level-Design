package com.Nimesh.lld.CreationalPatterns.PrototypeDesignPattern.solution;

import java.util.ArrayList;
import java.util.List;

public class GameBoard implements Prototype<GameBoard>{

    private List<GamePiece> pieces = new ArrayList<>();

    public void addPiece(GamePiece gamePiece){
        pieces.add(gamePiece);
    }

    public List<GamePiece> getPieces(){
        return pieces;
    }

    public void showBoard(){
        System.out.println("Current Board state : ");
        for(GamePiece gamePiece : pieces){
            System.out.println(gamePiece);
        }
    }

    @Override
    public GameBoard clone() {
        GameBoard newBoard = new GameBoard();
        for(GamePiece gamePiece : pieces){
            newBoard.addPiece(gamePiece.clone());
        }
        return newBoard;
    }
}
