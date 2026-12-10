/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;

import java.util.Scanner;
import java.util.Locale;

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
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        
        double fahrenheit = 20.00;
        double celcius ;
        String cadenaFinal = "";

        for (int i = 0 ; i <= 20; i++) {
            celcius = (5.0 / 9.0) * (fahrenheit - 32);
            cadenaFinal = String.format("%sOperacion(%s) Fahrenheit: %.2f==========>Celcius:%.2f\n"
                    , cadenaFinal, i,fahrenheit, celcius);
            fahrenheit += 4;
        }

        System.out.printf("%s", cadenaFinal);
    }

}

