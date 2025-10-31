import java.util.Scanner;

public class unravel {
    static void main() {

        Scanner src = new Scanner (System.in);

        int numero = (int)(Math.random() * 9000) + 1000;
        String numeroString = String.valueOf(numero);

        System.out.println("=================================");
        System.out.println("            UNRAVEL              ");
        System.out.println("=================================");
        System.out.println("Adivina el número de 4 dígitos");
        System.out.println("Correctos = dígito y posición correcta");
        System.out.println("Incorrectos = dígito correcto pero posición incorrecta");
        System.out.println();

        int intentos = 0;

        while(true) {
            intentos++;
            int correctos = 0;
            int incorrectos = 0;
            String copiaSecreta = numeroString;

            System.out.print("Intento #" + intentos + ": ");

            int numeroJugador = src.nextInt();
            String numeroJugadorString = String.valueOf(numeroJugador);

            // Validación
            if (numeroJugadorString.length() != 4) {
                System.out.println("Debes ingresar un número de 4 dígitos");
                intentos--;
                continue;
            }

            // Contar correctos
            for (int i = 0; i < 4; i++) {
                if (numeroString.charAt(i) == numeroJugadorString.charAt(i)) {
                    correctos++;
                }
            }

            // Marcar los correctos en la copia
            for (int i = 0; i < 4; i++) {
                if (numeroString.charAt(i) == numeroJugadorString.charAt(i)) {
                    copiaSecreta = copiaSecreta.substring(0, i) + "*" + copiaSecreta.substring(i + 1);
                }
            }

            // Contar incorrectos
            for (int i = 0; i < 4; i++) {
                char c = numeroJugadorString.charAt(i);
                if (numeroString.charAt(i) != c) {
                    int posicion = copiaSecreta.indexOf(c);
                    if (posicion != -1) {
                        incorrectos++;
                        copiaSecreta = copiaSecreta.substring(0, posicion) + "*" + copiaSecreta.substring(posicion + 1);
                    }
                }
            }

            // Mostrar resultados
            System.out.println("-----------------------------------");
            System.out.println("Correctos   : " + correctos);
            System.out.println("Incorrectos : " + incorrectos);
            System.out.println("-----------------------------------");

            if (numeroJugadorString.equals(numeroString)) {
                System.out.println();
                System.out.println("Has adivinado el número: " + numero);
                System.out.println("Lo lograste en " + intentos + " intentos");
                break;
            }

        }

        src.close();
    }
}