package com.example.Horrified;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedReader;
import java.io.FileReader;

@SpringBootApplication
public class HorrifiedApplication {

	public static void main(String[] args) {
        SpringApplication.run(HorrifiedApplication.class, args);
        BufferedReader archivo;
        char sudoku[][] = new char[9][9];
        try{
            archivo = new BufferedReader(new FileReader("C:\\Users\\skmru\\Documents\\Sudoku\\sudoku1.txt"));
            String linea;
            int fila = 0;
            while ((linea = archivo.readLine()) != null){
                System.out.println(linea);
                for (int i=0; i<9; i++){
                    char casilla = linea.charAt(i);
                    sudoku[fila][i]= casilla;
                    //System.out.print(casilla);

                }
                fila++;
            }
        } catch (Exception e){
            System.out.println(e);
        }
        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                System.out.print(sudoku[i][j]+" ");
            }
            System.out.println("");
        }
	}

}
