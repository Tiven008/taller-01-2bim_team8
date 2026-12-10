/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

/**
 *
 * @author tiven
 */
public class Problema01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String cadena;
        int suma1;
        int suma2;
        int suma3;
        int suma4;
        cadena = "";
        suma1 = 0;
        suma2 = 0;
        suma3 = 0;
        suma4= 0;        
             
        for(int i= 30; i >=10 ; i--){
            cadena = String.format("%s%d-%d-%d-%d\n",cadena,
                    i, i *2, i * 3, i * 4);
            suma1 = suma1 + i;
            suma2 = suma2 + i * 2;
            suma3 = suma3 + i * 3;
            suma4 = suma4 + i * 4;
        }
        
        cadena = String.format("%sTotales = %d-%d-%d-%d\n", cadena, suma1, suma2,
                suma3, suma4);
        System.out.printf("%s",cadena); 
    }
    
}
