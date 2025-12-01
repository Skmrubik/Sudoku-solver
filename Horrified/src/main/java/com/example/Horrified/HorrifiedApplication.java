package com.example.Horrified;

import com.example.Horrified.controller.Sudoku;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedReader;
import java.io.FileReader;

@SpringBootApplication
public class HorrifiedApplication {

	public static void main(String[] args) {
        int iteracionesBL = 1000;
        int minimo = 1000;
        int numeroReplicas = 5;
        SpringApplication.run(HorrifiedApplication.class, args);
        Sudoku sudoku = new Sudoku("C:\\Users\\skmru\\Documents\\Sudoku\\sudoku1.txt");
        Sudoku sudokuSol = new Sudoku("C:\\Users\\skmru\\Documents\\Sudoku\\sudoku1.txt");
        sudoku.leerArchivo();
        sudoku.imprimirSudoku();
        for (int j=0; j<numeroReplicas; j++) {

            sudoku.setPosiblesValores();
            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
               /*if ((i % 100) == 0) {
                    System.out.println(i);
                }*/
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
        sudoku2v.setPosiblesValores();
        for (int j=0; j<numeroReplicas; j++) {

            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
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
        sudoku3v.setPosiblesValores();
        for (int j=0; j<numeroReplicas; j++) {

            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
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
        sudoku4v.setPosiblesValores();
        for (int j=0; j<numeroReplicas; j++) {

            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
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
        sudoku5v.setPosiblesValores();
        for (int j=0; j<numeroReplicas; j++) {

            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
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
        sudoku6v.setPosiblesValores();
        for (int j=0; j<numeroReplicas; j++) {

            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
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
        sudoku7v.setPosiblesValores();
        for (int j=0; j<numeroReplicas; j++) {

            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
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
        sudoku8v.setPosiblesValores();
        for (int j=0; j<numeroReplicas; j++) {

            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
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
        sudoku9v.setPosiblesValores();
        for (int j=0; j<numeroReplicas; j++) {

            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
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

        Sudoku sudoku10v = new Sudoku(sudoku9v.getAuxiliar());
        sudoku10v.setPosiblesValores();
        for (int j=0; j<numeroReplicas; j++) {

            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
                sudoku10v.rellenarSudoku();
                sudoku10v.busquedaLocal();
                if (minimoFallos > sudoku10v.fallosTotales()) {
                    minimoFallos = sudoku10v.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku8v.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (!sudoku10v.isCargadoAuxiliar()){
                sudoku10v.cargarAuxiliar(sudokuSol);
                sudoku10v.setCargadoAuxiliar(true);
            } else {
                sudoku10v.cargarAuxiliar2(sudokuSol);
                sudoku10v.compararAuxiliares();
            }
        }
        System.out.println("resultado 10ª iteracion");
        sudoku10v.imprimirAuxiliar();

        Sudoku sudoku11v = new Sudoku(sudoku10v.getAuxiliar());
        sudoku11v.setPosiblesValores();
        for (int j=0; j<numeroReplicas; j++) {

            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
                sudoku11v.rellenarSudoku();
                sudoku11v.busquedaLocal();
                if (minimoFallos > sudoku11v.fallosTotales()) {
                    minimoFallos = sudoku11v.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku8v.getSudoku());
                }
            }
            //System.out.println("Fallos " + minimoFallos);
            //sudokuSol.imprimirSudoku();
            if (!sudoku11v.isCargadoAuxiliar()){
                sudoku11v.cargarAuxiliar(sudokuSol);
                sudoku11v.setCargadoAuxiliar(true);
            } else {
                sudoku11v.cargarAuxiliar2(sudokuSol);
                sudoku11v.compararAuxiliares();
            }
        }
        System.out.println("resultado 11ª iteracion");
        sudoku11v.imprimirAuxiliar();
	}


}
