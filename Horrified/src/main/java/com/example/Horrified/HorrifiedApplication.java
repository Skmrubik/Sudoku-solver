package com.example.Horrified;

import com.example.Horrified.controller.Sudoku;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedReader;
import java.io.FileReader;

@SpringBootApplication
public class HorrifiedApplication {

	public static void main(String[] args) {
        int iteracionesBL = 700;
        SpringApplication.run(HorrifiedApplication.class, args);
        Sudoku sudoku = new Sudoku("C:\\Users\\skmru\\Documents\\Sudoku\\sudoku1.txt");
        Sudoku sudokuSol = new Sudoku("C:\\Users\\skmru\\Documents\\Sudoku\\sudoku1.txt");
        for (int j=0; j<5; j++) {
            sudoku.leerArchivo();
            sudoku.setPosiblesValores();
            int minimoFallos = 200;
            for (int i = 0; i < iteracionesBL; i++) {
                if ((i % 100) == 0) {
                    System.out.println(i);
                }
                sudoku.rellenarSudoku();
                sudoku.busquedaLocal();
                if (minimoFallos > sudoku.fallosTotales()) {
                    minimoFallos = sudoku.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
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
        Sudoku sudoku2v = new Sudoku(sudoku.getAuxiliar());
        for (int j=0; j<5; j++) {
            sudoku2v.setPosiblesValores();
            int minimoFallos = iteracionesBL;
            for (int i = 0; i < 700; i++) {
                if ((i % 100) == 0) {
                    //System.out.println(i);
                }
                sudoku2v.rellenarSudoku();
                sudoku2v.busquedaLocal();
                if (minimoFallos > sudoku2v.fallosTotales()) {
                    minimoFallos = sudoku2v.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku2v.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (!sudoku2v.isCargadoAuxiliar()){
                sudoku2v.cargarAuxiliar(sudokuSol);
                sudoku2v.setCargadoAuxiliar(true);
            } else {
                sudoku2v.cargarAuxiliar2(sudokuSol);
                sudoku2v.compararAuxiliares();
            }
        }
        System.out.println("resultado 2ª iteracion");
        sudoku2v.imprimirAuxiliar();

        Sudoku sudoku3v = new Sudoku(sudoku2v.getAuxiliar());
        for (int j=0; j<5; j++) {
            sudoku3v.setPosiblesValores();
            int minimoFallos = 200;
            for (int i = 0; i < iteracionesBL; i++) {
                if ((i % 100) == 0) {
                    //System.out.println(i);
                }
                sudoku3v.rellenarSudoku();
                sudoku3v.busquedaLocal();
                if (minimoFallos > sudoku3v.fallosTotales()) {
                    minimoFallos = sudoku3v.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku3v.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (!sudoku3v.isCargadoAuxiliar()){
                sudoku3v.cargarAuxiliar(sudokuSol);
                sudoku3v.setCargadoAuxiliar(true);
            } else {
                sudoku3v.cargarAuxiliar2(sudokuSol);
                sudoku3v.compararAuxiliares();
            }
        }
        System.out.println("resultado 3ª iteracion");
        sudoku3v.imprimirAuxiliar();

        Sudoku sudoku4v = new Sudoku(sudoku3v.getAuxiliar());
        for (int j=0; j<5; j++) {
            sudoku4v.setPosiblesValores();
            int minimoFallos = 200;
            for (int i = 0; i < iteracionesBL; i++) {
                if ((i % 100) == 0) {
                    //System.out.println(i);
                }
                sudoku4v.rellenarSudoku();
                sudoku4v.busquedaLocal();
                if (minimoFallos > sudoku4v.fallosTotales()) {
                    minimoFallos = sudoku4v.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku4v.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (!sudoku4v.isCargadoAuxiliar()){
                sudoku4v.cargarAuxiliar(sudokuSol);
                sudoku4v.setCargadoAuxiliar(true);
            } else {
                sudoku4v.cargarAuxiliar2(sudokuSol);
                sudoku4v.compararAuxiliares();
            }
        }
        System.out.println("resultado 4ª iteracion");
        sudoku4v.imprimirAuxiliar();

        Sudoku sudoku5v = new Sudoku(sudoku4v.getAuxiliar());
        for (int j=0; j<5; j++) {
            sudoku5v.setPosiblesValores();
            int minimoFallos = 200;
            for (int i = 0; i < iteracionesBL; i++) {
                if ((i % 100) == 0) {
                    //System.out.println(i);
                }
                sudoku5v.rellenarSudoku();
                sudoku5v.busquedaLocal();
                if (minimoFallos > sudoku5v.fallosTotales()) {
                    minimoFallos = sudoku5v.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku5v.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (!sudoku5v.isCargadoAuxiliar()){
                sudoku5v.cargarAuxiliar(sudokuSol);
                sudoku5v.setCargadoAuxiliar(true);
            } else {
                sudoku5v.cargarAuxiliar2(sudokuSol);
                sudoku5v.compararAuxiliares();
            }
        }
        System.out.println("resultado 5ª iteracion");
        sudoku5v.imprimirAuxiliar();

        Sudoku sudoku6v = new Sudoku(sudoku5v.getAuxiliar());
        for (int j=0; j<5; j++) {
            sudoku6v.setPosiblesValores();
            int minimoFallos = 200;
            for (int i = 0; i < iteracionesBL; i++) {
                if ((i % 100) == 0) {
                    //System.out.println(i);
                }
                sudoku6v.rellenarSudoku();
                sudoku6v.busquedaLocal();
                if (minimoFallos > sudoku6v.fallosTotales()) {
                    minimoFallos = sudoku6v.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku6v.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (!sudoku6v.isCargadoAuxiliar()){
                sudoku6v.cargarAuxiliar(sudokuSol);
                sudoku6v.setCargadoAuxiliar(true);
            } else {
                sudoku6v.cargarAuxiliar2(sudokuSol);
                sudoku6v.compararAuxiliares();
            }
        }
        System.out.println("resultado 6ª iteracion");
        sudoku6v.imprimirAuxiliar();

        Sudoku sudoku7v = new Sudoku(sudoku6v.getAuxiliar());
        for (int j=0; j<5; j++) {
            sudoku7v.setPosiblesValores();
            int minimoFallos = 200;
            for (int i = 0; i < iteracionesBL; i++) {
                if ((i % 100) == 0) {
                    //System.out.println(i);
                }
                sudoku7v.rellenarSudoku();
                sudoku7v.busquedaLocal();
                if (minimoFallos > sudoku7v.fallosTotales()) {
                    minimoFallos = sudoku7v.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku7v.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (!sudoku7v.isCargadoAuxiliar()){
                sudoku7v.cargarAuxiliar(sudokuSol);
                sudoku7v.setCargadoAuxiliar(true);
            } else {
                sudoku7v.cargarAuxiliar2(sudokuSol);
                sudoku7v.compararAuxiliares();
            }
        }
        System.out.println("resultado 7ª iteracion");
        sudoku7v.imprimirAuxiliar();

        Sudoku sudoku8v = new Sudoku(sudoku7v.getAuxiliar());
        for (int j=0; j<5; j++) {
            sudoku8v.setPosiblesValores();
            int minimoFallos = 200;
            for (int i = 0; i < iteracionesBL; i++) {
                if ((i % 100) == 0) {
                    //System.out.println(i);
                }
                sudoku8v.rellenarSudoku();
                sudoku8v.busquedaLocal();
                if (minimoFallos > sudoku8v.fallosTotales()) {
                    minimoFallos = sudoku8v.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku8v.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (!sudoku8v.isCargadoAuxiliar()){
                sudoku8v.cargarAuxiliar(sudokuSol);
                sudoku8v.setCargadoAuxiliar(true);
            } else {
                sudoku8v.cargarAuxiliar2(sudokuSol);
                sudoku8v.compararAuxiliares();
            }
        }
        System.out.println("resultado 8ª iteracion");
        sudoku8v.imprimirAuxiliar();

        Sudoku sudoku9v = new Sudoku(sudoku8v.getAuxiliar());
        for (int j=0; j<5; j++) {
            sudoku9v.setPosiblesValores();
            int minimoFallos = 200;
            for (int i = 0; i < iteracionesBL; i++) {
                if ((i % 100) == 0) {
                    //System.out.println(i);
                }
                sudoku9v.rellenarSudoku();
                sudoku9v.busquedaLocal();
                if (minimoFallos > sudoku9v.fallosTotales()) {
                    minimoFallos = sudoku9v.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku8v.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (!sudoku9v.isCargadoAuxiliar()){
                sudoku9v.cargarAuxiliar(sudokuSol);
                sudoku9v.setCargadoAuxiliar(true);
            } else {
                sudoku9v.cargarAuxiliar2(sudokuSol);
                sudoku9v.compararAuxiliares();
            }
        }
        System.out.println("resultado 9ª iteracion");
        sudoku9v.imprimirAuxiliar();
	}


}
