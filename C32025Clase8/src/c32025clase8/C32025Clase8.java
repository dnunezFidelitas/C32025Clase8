/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package c32025clase8;

import javax.swing.JOptionPane;

/**
 *
 * @author viti
 */
public class C32025Clase8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int edades[]=new int[3];
        edades[1]=22;
        edades[0]=20;
        //edades[4]=23;//esto es error
        
        System.out.println("0=" + edades[0]);
        System.out.println("1=" + edades[1]);
        System.out.println("2=" + edades[2]);
        //System.out.println("2=" + edades[3]); //esto es error
        
        System.out.println("Tamaño=" + edades.length);
        
        String nombres [] =new String[3];
        
        System.out.println("0=" + nombres[0]);
        System.out.println("1=" + nombres[1]);
        System.out.println("2=" + nombres[2]);
        
        for (int i = 0; i < nombres.length; i++) {
            nombres[i]="";
        }
        
        System.out.println("0=" + nombres[0]);
        System.out.println("1=" + nombres[1]);
        System.out.println("2=" + nombres[2]);
        
        //llenaVentor();
        /*
        int notas[] = new int [2];
        llenaVectorGenericoInt(notas);
        imprimeVectorGenericoInt(notas);
        */
        
        
        creaMatrix();
        
        
        
    }
    
    public static void llenaVentor(){
        int edad[]= new int[5];
        for (int i = 0; i < edad.length; i++) {
            edad[i]=Integer.parseInt(JOptionPane.showInputDialog("Digite la edad + " +(i+1)));
        }
    }
    
    public static void llenaVectorGenericoInt(int[] vector ){
        for (int i = 0; i < vector.length; i++) {
            vector[i]=Integer.parseInt(JOptionPane.showInputDialog("Digite el valor del vector + " +(i+1)));
        }
    }
    
    public static void imprimeVectorGenericoInt(int[] vector ){
        for (int i = 0; i < vector.length; i++) {
            JOptionPane.showMessageDialog(null, vector[i]);
        }
    }
     
    
    public static void creaMatrix(){
        int fila=2;
        int columna=3;
        String matrix [][] = new String [fila][columna];
        
        llenarMatrix(matrix, fila, columna);
        imprimeMatrix(matrix, fila, columna);
    }
    
    public static void llenarMatrix(String[][] matrix, int fila, int col){
        for (int i = 0; i < fila; i++) {
            for (int j = 0; j < col; j++) {
                matrix[i][j]=JOptionPane.showInputDialog("Digite la posición fila: "+i +" columna: "+ j);
            }
        }
    
    }
    
    
     public static void imprimeMatrix(String[][] matrix, int fila, int col){
        String resultado = "";
         
        for (int i = 0; i < fila; i++) {
            for (int j = 0; j < col; j++) {
                resultado+= matrix[i][j]+ "-"; 
            }
            resultado+="\n";
        }
        JOptionPane.showMessageDialog(null, resultado);
    }
    
     
     
    
}
