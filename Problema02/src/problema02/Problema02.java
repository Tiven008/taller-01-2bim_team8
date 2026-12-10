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
        double celcius ;
        String cadenaFinal = "";

        for (int a = 0, i = 20; i <= 100; a++, i += 4) {
            celcius = (5.0 / 9.0) * (i - 32);
            cadenaFinal = String.format("%sOperacion(%s) Fahrenheit: %.2f==========>Celcius:%.2f\n", cadenaFinal, a, i, celcius);
        }

        System.out.printf("%s", cadenaFinal);
    }

}

