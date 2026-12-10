/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;

/**
 *
 * @author SALASC
 */
public class Problema02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double celcius = 0;
        String cadenaFinal = "";
        int a;
        
        cadenaFinal = String.format ("%sOperacion\n"
        ,cadenaFinal);            
      
        for (int i = 20; i < 101; i += 4) {
            celcius = 5/9*(i - 32);
            cadenaFinal = String.format("%s(%d)\n", cadenaFinal,i);
        }
        cadenaFinal = String.format ("%s\nLa suma es:%.2f",cadenaFinal,celcius);
        
        cadenaFinal = String.format ("%s\nCiclo con incremente de contador de 3 en 3\n"
        ,cadenaFinal);            
        
        for (int i = 0; i < 10; i += 3) {
            celcius = celcius + i ;
            cadenaFinal = String.format("%s%d\n",cadenaFinal,i);
        }
        cadenaFinal = String.format ("%s\nLa suma es:%d",cadenaFinal,celcius);
        
        System.out.printf("%s", cadenaFinal);
    }
    
    }