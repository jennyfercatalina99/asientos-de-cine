/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package debersem12asientos;

/**
 *
 * @author MyDELL
 */
import java.util.Scanner;
public class DeberSem12asientos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
     //crear la matriz asientos
     int asientos[][]={
         {0,1,1,0},
         {0,0,1,0},
         {1,1,0,1}
     };
     System.out.println("Ingrese fila (0 a 2):");   
     Scanner sc = new Scanner(System.in);
      int fila = sc.nextInt();
     System.out.println("Ingrese columna (0 a 3):");   
     Scanner sc1 = new Scanner(System.in);
      int columna = sc1.nextInt();
        //
      if(asientos[fila][columna]==0){
      System.out.print("asiento disponible "+asientos[fila][columna]);
      
      asientos[fila][columna]=1;
                  System.out.println();
      }else{
        System.out.print("asiento no disponible "+asientos[fila][columna]);
                  System.out.println();
      }
      ///
    System.out.println("estado actual de la sala de cine:");
          for (int i=0;i<3;i++){
            for (int j=0;j<4;j++){
            System.out.print(asientos[i][j]+" ");
            }
            System.out.println();
          }
    }
    
}
