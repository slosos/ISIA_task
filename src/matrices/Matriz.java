/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package matrices;

import java.awt.Dimension;
import java.util.Random;

/**
 *
 * @author galvez
 */
public class Matriz {
    private int[][]datos;
    private Random rnd = new Random();
    
    public Matriz(int filas, int columnas, boolean inicializarAleatorio){
        datos = new int[columnas][];
        for(int i=0; i<columnas; i++){
            datos[i] = new int[filas];
            if (inicializarAleatorio)
                for(int j=0; j<filas; j++)
                    datos[i][j] = rnd.nextInt(100);
        }
    }
    public Matriz(Dimension d, boolean inicializarAleatorio){
        this(d.height, d.width, inicializarAleatorio);
    }
    
    public Dimension getDimension(){
        return new Dimension(datos.length, datos[0].length);
    }
    
    public static Matriz sumarDosMatrices(Matriz a, Matriz b) throws DimensionesIncompatibles { 
        if(! a.getDimension().equals(b.getDimension())) throw new DimensionesIncompatibles("La suma de matrices requiere matrices de las mismas dimensiones");        
        int i, j, filasA, columnasA; 
        filasA = a.getDimension().height; 
        columnasA = a.getDimension().width; 
        Matriz matrizResultante = new Matriz(filasA, columnasA, false);
        for (j = 0; j < filasA; j++) { 
            for (i = 0; i < columnasA; i++) { 
                matrizResultante.datos[i][j] += a.datos[i][j] + b.datos[i][j]; 
            } 
        } 
        return matrizResultante; 
    } 

    @Override
    public String toString(){
        String ret = "";
        ret += "[\n";
        for (int i = 0; i < getDimension().width; i++) {
            ret += "(";
            for (int j = 0; j < getDimension().height; j++) {  
                ret += String.format("%3d", datos[i][j]); 
                if (j != getDimension().height - 1) ret += ", ";
            } 
            ret += ")";
            if (i != getDimension().width - 1) ret += ",";
            ret += "\n";
        } 
        ret += "]\n";
        return ret;
    }
    // Method to multiply this matrix by another matrix 'b'
    public Matriz multiplicar(Matriz b) throws DimensionesIncompatibles {
        // Check if dimensions are compatible: Cols of A must equal Rows of B
        // Note: datos.length is columns, datos[0].length is rows
        if (this.datos.length != b.datos[0].length) {
            throw new DimensionesIncompatibles("Columnas de A deben coincidir con Filas de B para multiplicar");
        }
        
        int filasA = this.datos[0].length;
        int columnasA = this.datos.length;
        int columnasB = b.datos.length;
        
        // Create result matrix: Rows of A x Cols of B
        Matriz resultado = new Matriz(filasA, columnasB, false);
        
        for (int i = 0; i < filasA; i++) {           // Rows of A
            for (int j = 0; j < columnasB; j++) {    // Cols of B
                for (int k = 0; k < columnasA; k++) { // Common dimension
                    // Access is datos[col][row]
                    resultado.datos[j][i] += this.datos[k][i] * b.datos[j][k];
                }
            }
        }
        return resultado;
    }
}
