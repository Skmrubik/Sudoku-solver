package com.example.Horrified.controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Sudoku {

    public Casilla sudoku[][] = new Casilla[9][9];
    public String archivo;
    //public boolean casillasVacias[][] = new boolean[9][9];
    List<Short> casillasVacias = new ArrayList<>();
    public char auxiliar[][] = new char[9][9];
    public char auxiliar2[][] = new char[9][9];
    public boolean cargadoAuxiliar;

    public Sudoku(String archivo){
        this.archivo = archivo;
        this.cargadoAuxiliar= false;
    }

    public char[][] getAuxiliar() {
        return auxiliar;
    }

    public Sudoku(char auxiliarSudoku[][]){
        short contador = 0;
        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                char valor = auxiliarSudoku[i][j];
                if(valor == ' '){
                    Casilla casilla = new Casilla();
                    sudoku[i][j] = casilla;
                    casillasVacias.add(contador);
                } else {
                    Casilla casilla = new Casilla();
                    casilla.setFijo(true);
                    casilla.setValor(valor);
                    sudoku[i][j] = casilla;
                }
                contador++;
            }
        }
    }
    public void cargarAuxiliar(Sudoku sudoku){
        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                auxiliar[i][j]=sudoku.getSudoku()[i][j].getValor();
            }
        }
    }
    public void cargarAuxiliar2(Sudoku sudoku){
        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                auxiliar2[i][j]=sudoku.getSudoku()[i][j].getValor();
            }
        }
    }

    public void compararAuxiliares(){
        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                if(auxiliar[i][j]!=auxiliar2[i][j]){
                    auxiliar[i][j]=' ';
                }
            }
        }
    }
    public void imprimirSudoku(){
        System.out.println("+---------+---------+---------+");
        for (int i=0; i<9; i++){
            System.out.print("|");
            for (int j=0; j<9; j++){
                System.out.print(" "+sudoku[i][j].getValor()+" ");
                if((j+1)%3==0) {
                    System.out.print("|");
                }
            }
            if((i+1)%3==0){
                System.out.println("");
                System.out.print("+---------+---------+---------+");
            }
            System.out.println("");
        }
    }
    public int imprimirAuxiliar(){
        System.out.println("+---------+---------+---------+");
        int vacios = 0;
        for (int i=0; i<9; i++){
            System.out.print("|");
            for (int j=0; j<9; j++){
                System.out.print(" "+auxiliar[i][j]+" ");
                if((j+1)%3==0) {
                    System.out.print("|");
                }
                if (auxiliar[i][j]==' '){
                    vacios++;
                }
            }
            if((i+1)%3==0){
                System.out.println("");
                System.out.print("+---------+---------+---------+");
            }
            System.out.println("");
        }
        return vacios;
    }

    public int getVaciosAuxiliar(){
        int vacios = 0;
        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                if (auxiliar[i][j]==' '){
                    vacios++;
                }
            }
        }
        return vacios;
    }
    public int getNumVacios(){
        int vacios = 0;
        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                if (sudoku[i][j].getValor()==' '){
                    vacios++;
                }
            }
        }
        return vacios;
    }

    public void copiarSudoku(Casilla sudokuCopia[][]){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                sudoku[i][j]= sudokuCopia[i][j];
            }
        }
    }

    public Casilla[][] getSudoku() {
        return sudoku;
    }

    public void leerArchivo(){
        try{
            BufferedReader bReader = new BufferedReader(new FileReader(archivo));
            String linea;
            int fila = 0;
            short contador = 0;
            while ((linea = bReader.readLine()) != null){
                for (int i=0; i<9; i++){
                    char valor = linea.charAt(i);
                    if(valor == ' '){
                        Casilla casilla = new Casilla();
                        sudoku[fila][i] = casilla;
                        casillasVacias.add(contador);
                    } else {
                        Casilla casilla = new Casilla();
                        casilla.setFijo(true);
                        casilla.setValor(valor);
                        sudoku[fila][i] = casilla;
                    }
                    contador++;
                }
                fila++;
            }
        } catch (Exception e){
            System.out.println(e);
        }
    }



    public List<Short> getCasillasVacias() {
        return casillasVacias;
    }

    public void setPosiblesValores(){
        for (int i=0; i<9; i++){
            for (int j=0; j<9; j++){
                if (!sudoku[i][j].isFijo()){
                    //Cuadrante
                    List<Integer> inicioCoordenadas = localizarCuadrante(i,j);
                    int x = inicioCoordenadas.get(0);
                    int y = inicioCoordenadas.get(1);
                    for (int k=x; k<x+3; k++){
                        for (int l=y; l<y+3; l++){
                            if (sudoku[k][l].isFijo()){
                                int valor = sudoku[k][l].getValor() - '0';
                                sudoku[i][j].posibleAFalse(valor);
                            }
                        }
                    }
                    //Fila
                    for (int k=0; k<9; k++){
                        if (sudoku[i][k].isFijo()){
                            int valor = sudoku[i][k].getValor() - '0';
                            sudoku[i][j].posibleAFalse(valor);
                        }
                    }
                    //Columna
                    for (int k=0; k<9; k++){
                        if (sudoku[k][j].isFijo()){
                            int valor = sudoku[k][j].getValor() - '0';
                            sudoku[i][j].posibleAFalse(valor);
                        }
                    }
                }
            }
        }
    }

    public void imprimirPosiblesValores(int fila){
        for(int i=0; i<9; i++){
            if (!sudoku[fila][i].isFijo()){
                System.out.print(i+" -> ");
                for (int j=0; j<sudoku[fila][i].getPosiblesValores().size(); j++){
                    System.out.print(sudoku[fila][i].getPosiblesValores().get(j)+" ");
                }
                System.out.println("");
            }
        }
    }

    public List<Integer> localizarCuadrante(int i, int j){
        List<Integer> inicioCoordenadas = new ArrayList<>();
        if (i<3) inicioCoordenadas.add(0);
        else if (i<6) inicioCoordenadas.add(3);
        else inicioCoordenadas.add(6);
        if (j<3) inicioCoordenadas.add(0);
        else if (j<6) inicioCoordenadas.add(3);
        else inicioCoordenadas.add(6);
        return inicioCoordenadas;
    }

    public void rellenarSudoku(){
        for (int i=0; i<9;i++){
            for(int j=0; j<9; j++){
                if (!sudoku[i][j].isFijo()){
                   List<Character> posibles = sudoku[i][j].getPosiblesValores();
                   Random r = new Random();
                   if (posibles.size()>1){
                       int posicionPosible = r.nextInt(posibles.size());
                       sudoku[i][j].setValor(posibles.get(posicionPosible));
                   }
                   else if (posibles.size()==1) {
                       sudoku[i][j].setValor(posibles.get(0));
                   } else {
                       int valor = r.nextInt(9);
                       int valorSudoku = valor+1;
                       char valorChar = (char) ('0'+valorSudoku);
                       sudoku[i][j].setValor(valorChar);
                   }
                }
            }
        }
    }

    public void cambiarValorCasilla(){
        int fallosAnterior = fallosTotales();
        Random r = new Random();
        int posicion = r.nextInt(casillasVacias.size());
        int casillaVacia = casillasVacias.get(posicion);
        int x = casillaVacia/9;
        int y = casillaVacia%9;
        char valor = sudoku[x][y].getValor();
        char nuevoValor = valor;
        if (sudoku[x][y].getPosiblesValores().size()>1){
            while(nuevoValor == valor){
                Casilla cas = sudoku[x][y];
                List<Character> posibles = cas.getPosiblesValores();
                int pos = r.nextInt(posibles.size());
                nuevoValor = posibles.get(pos);
            }
            sudoku[x][y].setValor(nuevoValor);
            if (fallosTotales()>=fallosAnterior){
                sudoku[x][y].setValor(valor);
            }
        }
    }

    public int primerCuadrante() {
        return fallosArrayProcesado(0,0);
    }

    public int segundoCuadrante() {
        return fallosArrayProcesado(0,3);
    }

    public int tercerCuadrante() {
        return fallosArrayProcesado(0,6);
    }

    public int cuartoCuadrante() {
        return fallosArrayProcesado(3,0);
    }

    public int quintoCuadrante() {
        return fallosArrayProcesado(3,3);
    }

    public int sextoCuadrante() {
        return fallosArrayProcesado(3,6);
    }

    public int septimoCuadrante() {
        return fallosArrayProcesado(6,0);
    }

    public int octavoCuadrante() {
        return fallosArrayProcesado(6,3);
    }

    public int novenoCuadrante() {
        return fallosArrayProcesado(6,6);
    }

    public int fallosArrayProcesado(int x, int y){
        int[] numerosCuadrante = new int[] {0,0,0,0,0,0,0,0,0};
        for (int i=x; i<x+3; i++){
            for (int j=y; j<y+3; j++){
                int numero = sudoku[i][j].getValor() - '0';
                if (numero>0 && numero<10) {
                    numerosCuadrante[numero - 1]++;
                }
            }
        }
        int fallos = 0;
        for (int i=0; i<9; i++){
            if (numerosCuadrante[i]==2){
                fallos+=5;
            } else if (numerosCuadrante[i]==3){
                fallos+=10;
            } else if (numerosCuadrante[i]==4){
                fallos+=20;
            } else if (numerosCuadrante[i]==5){
                fallos+=40;
            } else if (numerosCuadrante[i]==6){
                fallos+=80;
            } else if (numerosCuadrante[i]==7){
                fallos+=160;
            } else if (numerosCuadrante[i]==8){
                fallos+=320;
            }
        }
        return fallos;
    }

    public int fallosArrayProcesadoColumnas(int col){
        int[] numerosColumna = new int[] {0,0,0,0,0,0,0,0,0};
        for (int j=0; j<9; j++){
            int numero = sudoku[j][col].getValor() - '0';
            if (numero>0 && numero<10){
                numerosColumna[numero-1]++;
            }
        }
        int fallos = 0;
        for (int i=0; i<9; i++){
            if (numerosColumna[i]==2){
                fallos+=3;
            } else if (numerosColumna[i]==3){
                fallos+=6;
            } else if (numerosColumna[i]==4){
                fallos+=12;
            } else if (numerosColumna[i]==5){
                fallos+=24;
            } else if (numerosColumna[i]==6){
                fallos+=48;
            } else if (numerosColumna[i]==7){
                fallos+=96;
            } else if (numerosColumna[i]==8){
                fallos+=188;
            }
        }
        return fallos;
    }

    public int fallosArrayProcesadoFilas(int fil){
        int[] numerosFila = new int[] {0,0,0,0,0,0,0,0,0};
        for (int j=0; j<9; j++){
            int numero = sudoku[fil][j].getValor() - '0';
            if (numero>0 && numero<10) {
                numerosFila[numero - 1]++;
            }
        }
        int fallos = 0;
        for (int i=0; i<9; i++){
            if (numerosFila[i]==2){
                fallos+=3;
            } else if (numerosFila[i]==3){
                fallos+=6;
            } else if (numerosFila[i]==4){
                fallos+=12;
            } else if (numerosFila[i]==5){
                fallos+=24;
            } else if (numerosFila[i]==6){
                fallos+=48;
            } else if (numerosFila[i]==7){
                fallos+=96;
            } else if (numerosFila[i]==8){
                fallos+=188;
            }
        }
        return fallos;
    }
    public int fallosColumnas(){
        int fallos = 0;
        for(int i=0; i<9; i++){
            fallos+=fallosArrayProcesadoColumnas(i);
        }
        return fallos;
    }

    public int fallosFilas(){
        int fallos = 0;
        for(int i=0; i<9; i++){
            fallos+=fallosArrayProcesadoFilas(i);
        }
        return fallos;
    }

    public boolean isCargadoAuxiliar() {
        return cargadoAuxiliar;
    }

    public void setCargadoAuxiliar(boolean cargadoAuxiliar) {
        this.cargadoAuxiliar = cargadoAuxiliar;
    }

    public int fallosCuadrantes(){
        int fallos = 0;
        fallos+=primerCuadrante();
        fallos+=segundoCuadrante();
        fallos+=tercerCuadrante();
        fallos+=cuartoCuadrante();
        fallos+=quintoCuadrante();
        fallos+=sextoCuadrante();
        fallos+=septimoCuadrante();
        fallos+=octavoCuadrante();
        fallos+=novenoCuadrante();
        return fallos;
    }

    public int fallosTotales(){
        return fallosColumnas() + fallosFilas() + fallosCuadrantes();
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public void busquedaLocal(int iter) {
        for (int i=0; i<iter; i++){
            cambiarValorCasilla();
        }
    }

}
