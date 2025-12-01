package com.example.Horrified;

import com.example.Horrified.controller.Sudoku;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedReader;
import java.io.FileReader;

@SpringBootApplication
public class HorrifiedApplication {

	public static void main(String[] args) {
        SpringApplication.run(HorrifiedApplication.class, args);

        Sudoku sudoku = new Sudoku("C:\\Users\\skmru\\Documents\\Sudoku\\sudoku1.txt");
        sudoku.leerArchivo();
        sudoku.imprimirSudoku();
        //sudoku.imprimirCasillasVacias();
        //sudoku.imprimirNumerosFaltantesFila();
        sudoku.rellenarDatos();
       //sudoku.imprimirPosicionesVaciasFilas();
        sudoku.imprimirSudoku();
        sudoku.intercambiarCasillasAleatorias();
        sudoku.imprimirSudoku();
	}

}
