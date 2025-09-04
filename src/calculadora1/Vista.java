package calculadora1;

import javax.swing.JOptionPane;

public class Vista {

    public static void seleccion() {
        Metodoz calculadora = new Metodoz(0, 0, 0);
        int seleccion = JOptionPane.showOptionDialog(null, "Seleccione una opción", "Menú",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null,
                new Object[]{"Suma", "Resta", "Multiplicacion", "Division"}, "Salir");

        switch (seleccion) {
            case 0:
                calculadora.suma();
                seleccion();
                break;
            case 1:
                calculadora.resta();
                seleccion();

                break;
            case 2:

                int numero1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el primer número:"));
                int numero2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el segundo número:"));
                calculadora.multiplicacion(numero1, numero2);
                seleccion();

                break;
            case 3:
                calculadora.division();
                seleccion();

                break;
            default:
                System.exit(0);
        }
    }
}
