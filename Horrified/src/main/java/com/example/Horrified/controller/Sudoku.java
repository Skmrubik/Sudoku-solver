package com.example.Horrified.controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Sudoku {

    public char sudoku[][] = new char[9][9];
    public String archivo;
    public boolean casillasVacias[][] = new boolean[9][9];
    List<List<Integer>> numerosFaltantesFilas;

    public Sudoku(String archivo){
        this.archivo = archivo;
        numerosFaltantesFilas = new ArrayList<>();
    }

    public void leerArchivo(){
        try{
            BufferedReader bReader = new BufferedReader(new FileReader(archivo));
            String linea;
            int fila = 0;
            while ((linea = bReader.readLine()) != null){
                boolean[] numerosFaltantesFila = new boolean[] {false,true,true,true,true,true,true,true,true,true};
                for (int i=0; i<9; i++){
                    char casilla = linea.charAt(i);
                    sudoku[fila][i]= casilla;
                    if(casilla == ' '){
                        casillasVacias[fila][i]=true;
                    } else {
                        casillasVacias[fila][i]=false;
                        int numero = Character.getNumericValue(casilla);
                        numerosFaltantesFila[numero]= false;
                    }
                }
                List<Integer> numerosFila = new ArrayList<>();
                for (int i=0; i<10; i++){
                    if (numerosFaltantesFila[i]){
                        numerosFila.add(i);
                    }
                }
                numerosFaltantesFilas.add(numerosFila);
                fila++;
            }
        } catch (Exception e){
            System.out.println(e);
        }
    }

    public void imprimirSudoku(){
        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                System.out.print(sudoku[i][j]+" ");
            }
            System.out.println("");
        }
    }

    public void imprimirCasillasVacias(){
        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                if (casillasVacias[i][j]){
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println("");
        }
    }

    public void imprimirNumerosFaltantesFila(){
        int numFila = 1;
        for(List<Integer> fila: numerosFaltantesFilas){
            System.out.print(numFila+": {");
            for(Integer character: fila){
                System.out.print(character.toString()+" ");
            }
            System.out.println("}");
            numFila++;
        }
    }

    public void rellenarDatos(){
        for(int i=0; i<9; i++){
            List<Integer> filaAux = new ArrayList<>(numerosFaltantesFilas.get(i));
            for(int j=0; j<9;j++){
                if (casillasVacias[i][j]){
                    Random rand = new Random();
                    int tam = filaAux.size();
                    int num = rand.nextInt(tam);
                    int valorAPoner = filaAux.get(num);
                    sudoku[i][j]= (char) (valorAPoner+'0');
                    filaAux.remove(num);
                }
            }
        }
    }
}
