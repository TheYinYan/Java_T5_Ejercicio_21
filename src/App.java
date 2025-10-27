public class App {
    public static void main(String[] args) throws Exception {

        int num = 0;
        int numPosi = 0;

        int max = 0;

        int mediaImpar = 0;
        int numImpar = 0;

        boolean correcto = false;
        do {
            try {
                num = Integer.parseInt(System.console().readLine("Introduzca un numero entero: "));
                if (num < 0) {
                    correcto = true;
                } else if (num > 0) {
                    numPosi++;
                    if (num % 2 == 0 && num > max) {
                        max =num;      
                    } else {
                        mediaImpar += num;
                        numImpar++;
                    }
                }

            } catch (NumberFormatException e) {
                System.out.println("Debes introducir un numero entero");
                correcto = false;
            } catch (Exception e) {
                System.out.println("Se a prodicido un Error Inesperado, Intentelo de nuevo");
                correcto = false;
            }
        } while (!correcto);

        int impar = mediaImpar / numImpar;

        System.out.printf("""
                Ha intorducido %d numeros positivos
                La media de los impares es %d
                El maximo de los pares es %d  """, numPosi, impar, max);
    }
}
