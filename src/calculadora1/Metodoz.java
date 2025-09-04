
package calculadora1;

import javax.swing.JOptionPane;


public class Metodoz {
    
 public void multiplicacion(int numero1, int numero2) {
    int resultado = numero1 * numero2;
    JOptionPane.showMessageDialog(null, "La multiplicación es: " + resultado);
}


    int numero1;
     int numero2;
     int resultado;

    public Metodoz(int numero1, int numero2, int resultado) {
        this.numero1 = numero1;
        this.numero2 = numero2;
        this.resultado = resultado;
    }
    
    
    public void suma() {
        numero1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el primer número:"));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el segundo número:"));
        resultado = numero1 + numero2;
        JOptionPane.showMessageDialog(null, "La suma es: " + resultado);
    }

    public void resta() {
        numero1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el primer número:"));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el segundo número:"));
        resultado = numero1 - numero2;
        JOptionPane.showMessageDialog(null, "La resta es: " + resultado);
    }

 

    public void division() {
        numero1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el primer número:"));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el segundo número:"));
        if (numero2 != 0) {
            resultado = numero1 / numero2;
            JOptionPane.showMessageDialog(null, "La división es: " + resultado);
        } else {
            JOptionPane.showMessageDialog(null, "el numero ingresado no se puede dividir por cero");
        }
    }
}

   
    

