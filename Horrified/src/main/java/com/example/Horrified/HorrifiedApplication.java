package com.example.Horrified;

import com.example.Horrified.controller.Sudoku;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedReader;
import java.io.FileReader;

@SpringBootApplication
public class HorrifiedApplication {

	public static void main(String[] args) {
        int iteracionesBL = 2000;
        int minimo = 1000;
        int numeroReplicas = 13; //nivel medio 7 (30+- numeros iniciales), nivel dificil: 13
        SpringApplication.run(HorrifiedApplication.class, args);
        long inicio = System.currentTimeMillis();
        Sudoku sudoku = new Sudoku("C:\\Users\\skmru\\Documents\\Sudoku\\sudoku1.txt");
        Sudoku sudokuSol = new Sudoku("C:\\Users\\skmru\\Documents\\Sudoku\\sudoku1.txt");
        sudoku.leerArchivo();
        sudoku.imprimirSudoku();
        for (int j=0; j<numeroReplicas; j++) {
            sudoku.setPosiblesValores();
            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
                sudoku.rellenarSudoku();
                sudoku.busquedaLocal();
                if (minimoFallos > sudoku.fallosTotales()) {
                    minimoFallos = sudoku.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku.getSudoku());
                }
            }
            System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (sudokuSol.fallosTotales()==0){
                sudokuSol.imprimirSudoku();
                System.out.println("RESUELTO");
                long fin = System.currentTimeMillis();
                long tiempo = fin - inicio;
                double segundos = tiempo / 1000.0;
                System.out.println("Tiempo de ejecución: "+segundos+"s");
                break;
            }
            if (!sudoku.isCargadoAuxiliar()){
                sudoku.cargarAuxiliar(sudokuSol);
                sudoku.setCargadoAuxiliar(true);
            } else {
                sudoku.cargarAuxiliar2(sudokuSol);
                sudoku.compararAuxiliares();
            }
        }

        System.out.println("resultado 1ª iteracion");
        sudoku.imprimirAuxiliar();
        boolean solucionEncontradaAntes = false;
        for(int k=0; k< 50; k++){
            sudoku = new Sudoku(sudoku.getAuxiliar());
            sudoku.setPosiblesValores();
            for (int j=0; j<numeroReplicas; j++) {

                int minimoFallos = minimo;
                for (int i = 0; i < iteracionesBL; i++) {
                    sudoku.rellenarSudoku();
                    sudoku.busquedaLocal();
                    if (minimoFallos > sudoku.fallosTotales()) {
                        minimoFallos = sudoku.fallosTotales();
                        sudokuSol.copiarSudoku(sudoku.getSudoku());
                    }
                }
                //System.out.println("Fallos " + minimoFallos);
                //sudokuSol.imprimirSudoku();
                if (sudokuSol.fallosTotales()==0){
                    System.out.println("durante la "+(k+2)+"ª iteracion");
                    sudokuSol.imprimirSudoku();
                    System.out.println("RESUELTO");
                    long fin = System.currentTimeMillis();
                    long tiempo = fin - inicio;
                    double segundos = tiempo / 1000.0;
                    System.out.println("Tiempo de ejecución: "+segundos+"s");
                    solucionEncontradaAntes=true;
                    break;
                }
                if (!sudoku.isCargadoAuxiliar()){
                    sudoku.cargarAuxiliar(sudokuSol);
                    sudoku.setCargadoAuxiliar(true);
                } else {
                    sudoku.cargarAuxiliar2(sudokuSol);
                    sudoku.compararAuxiliares();
                }
            }
            if (solucionEncontradaAntes){
                break;
            }
            System.out.println("resultado "+(k+2)+"ª iteracion");
            int vacios = sudoku.imprimirAuxiliar();
            if (vacios == 0 && sudoku.fallosTotales()==0){
                System.out.println("RESUELTO");
                long fin = System.currentTimeMillis();
                long tiempo = fin - inicio;
                double segundos = tiempo / 1000.0;
                System.out.println("Tiempo de ejecución: "+segundos+"s");
                break;
            } else if (vacios == 0 && sudoku.fallosTotales()!=0){
                System.out.println("NO RESUELTO");
                long fin = System.currentTimeMillis();
                long tiempo = fin - inicio;
                double segundos = tiempo / 1000.0;
                System.out.println("Tiempo de ejecución: "+segundos+"s");
                break;
            }
        }
	}
}
