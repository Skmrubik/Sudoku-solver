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
        int iterLocales = 1000;
        int numeroReplicas = 12;
        SpringApplication.run(HorrifiedApplication.class, args);
        long inicio = System.currentTimeMillis();
        Sudoku sudoku = new Sudoku("C:\\Users\\skmru\\Documents\\Sudoku\\sudoku1.txt");
        Sudoku sudokuSol = new Sudoku("C:\\Users\\skmru\\Documents\\Sudoku\\sudoku1.txt");
        sudoku.leerArchivo();
        sudoku.imprimirSudoku();
        int vaciosSudokuInicial = sudoku.getNumVacios();
        for (int j=0; j<numeroReplicas; j++) {
            sudoku.setPosiblesValores();
            int minimoFallos = minimo;
            for (int i = 0; i < iteracionesBL; i++) {
                sudoku.rellenarSudoku();
                sudoku.busquedaLocal(iterLocales);
                if (minimoFallos > sudoku.fallosTotales()) {
                    minimoFallos = sudoku.fallosTotales();
                    sudokuSol.copiarSudoku(sudoku.getSudoku());
                }
            }
            if (!sudoku.isCargadoAuxiliar()){
                sudoku.cargarAuxiliar(sudokuSol);
                sudoku.setCargadoAuxiliar(true);
            } else {
                sudoku.cargarAuxiliar2(sudokuSol);
                sudoku.compararAuxiliares();
            }
        }
        boolean vacios40 = false;
        boolean vacios30 = false;
        boolean vacios20 = false;
        boolean vacios10 = false;
        long tiempoActual = System.currentTimeMillis()-inicio;
        double tiempoS = tiempoActual/ 1000.0;
        System.out.println("SUDOKU trás 1ª iteración (tiempo: "+tiempoS+"s)");
        int vacios = sudoku.imprimirAuxiliar();
        System.out.println("espacios rellenados: "+(vaciosSudokuInicial - vacios));
        if (vaciosSudokuInicial==vacios && numeroReplicas>2){
            numeroReplicas-=2;
            System.out.println("reducción del número de copias. Ahora arriesga más para evitar atranques");
        }
        boolean solucionEncontradaAntes = false;
        int iteracionesSinAvanzar=0;
        for(int k=0; k< 49; k++){
            long inicioIteración = System.currentTimeMillis();
            sudoku = new Sudoku(sudoku.getAuxiliar());
            int vaciosInicio = sudoku.getNumVacios();
            sudoku.setPosiblesValores();
            for (int j=0; j<numeroReplicas; j++) {

                int minimoFallos = minimo;
                for (int i = 0; i < iteracionesBL; i++) {
                    sudoku.rellenarSudoku();
                    sudoku.busquedaLocal(iterLocales);
                    if (minimoFallos > sudoku.fallosTotales()) {
                        minimoFallos = sudoku.fallosTotales();
                        sudokuSol.copiarSudoku(sudoku.getSudoku());
                    }
                }
                //System.out.println("Fallos " + minimoFallos);
                //sudokuSol.imprimirSudoku();
                if (sudokuSol.fallosTotales()==0 && sudokuSol.getNumVacios()==0){
                    System.out.println("durante la "+(k+2)+"ª iteracion");
                    sudokuSol.imprimirSudoku();
                    System.out.println("RESUELTO");
                    long fin = System.currentTimeMillis();
                    long tiempo = fin - inicio;
                    double segundos = tiempo / 1000.0;
                    System.out.println("Tiempo de ejecución: "+segundos+"s)");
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
            tiempoActual = System.currentTimeMillis()-inicioIteración;
            tiempoS = tiempoActual/ 1000.0;
            System.out.println("SUDOKU trás "+(k+2)+"ª iteración (tiempo: "+tiempoS+"s)");
            int vaciosFinal = sudoku.imprimirAuxiliar();
            System.out.println("espacios rellenados: "+(vaciosInicio - vaciosFinal));

            if (vaciosInicio==vaciosFinal && numeroReplicas>3){
                numeroReplicas-=1;
                System.out.println("reducción del número de copias. Ahora arriesga más para evitar atranques");
            }
            if (vaciosInicio==vaciosFinal && numeroReplicas==3){
                iteracionesSinAvanzar++;
            }

            if (vaciosFinal<40 && !vacios40){
                iterLocales=900;
                vacios40=true;
            }
            if (vaciosFinal<30 && !vacios30){
                iterLocales=700;
                vacios30=true;
            }
            if (vaciosFinal<20 && !vacios20){
                iterLocales=500;
                vacios20=true;
            }
            if (vaciosFinal<10 && !vacios10){
                iterLocales=400;
                vacios10=true;
            }
            if (vaciosFinal == 0 && sudoku.fallosTotales()==0){
                System.out.println("RESUELTO");
                long fin = System.currentTimeMillis();
                long tiempo = fin - inicio;
                double segundos = tiempo / 1000.0;
                System.out.println("Tiempo de ejecución: "+segundos+"s");
                break;
            } else if (vaciosFinal == 0 && sudoku.fallosTotales()!=0){
                System.out.println("NO RESUELTO");
                long fin = System.currentTimeMillis();
                long tiempo = fin - inicio;
                double segundos = tiempo / 1000.0;
                System.out.println("Tiempo de ejecución: "+segundos+"s");
                break;
            } else if(iteracionesSinAvanzar==3){
                System.out.println("NO RESUELTO por no saber continuar");
                long fin = System.currentTimeMillis();
                long tiempo = fin - inicio;
                double segundos = tiempo / 1000.0;
                System.out.println("Tiempo de ejecución: "+segundos+"s");
                break;
            }
        }
	}
}
