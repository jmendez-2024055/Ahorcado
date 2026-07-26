package org.gerardomendez.juegos;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ahorcado {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));//Lee la entrada del usuario
        String opcion;

        //do while para repetir el menu hasta que se elija salir
        do {
            mostrarMenu();
            opcion = reader.readLine();

            switch (opcion) {
                case "1":
                    jugarAhorcado(reader);
                    break;
                case "2":
                    System.out.println("Has salido del juego. Vuelve pronto!");
                    break;
                default:
                    System.out.println("Opcion no valida. Intenta otra opcion.");
            }
        } while (!opcion.equals("2"));
    }

    public static void mostrarMenu() {  //Menu del juego
        System.out.println("=== Menu Juego ===");
        System.out.println("1. Jugar Ahorcado");
        System.out.println("2. Salir");
        System.out.print("Selecciona la opcion que quieras: ");
    }

    public static void jugarAhorcado(BufferedReader reader) throws IOException {
        String palabraSecreta = "profedennys"; //Define la palabra que se tiene que adivinar
        String letrasAdivinadas = "";//Guarda las letras que se han adivinado
        int intentosFallidos = 0;
        int maxIntentos = 6;//son los maximos intentos que tiene el jugador

       //Do while para que se continue jugando hasta que se adivine la palabra o se acaben los intentos      
	  while (true) {
            mostrarJuego(palabraSecreta, letrasAdivinadas, intentosFallidos, maxIntentos); 

            if (calcularLetrasRestantes(palabraSecreta, letrasAdivinadas) == 0) {// if muestra el mensaje que aparece si ganas
                System.out.println("Felicidades! Lograste adivinar!");
                break;
            }

            System.out.print("Piensa en una letra y ponla: ");//Mensaje que aparece para poner las letras
            String letra = reader.readLine();

            if (letrasAdivinadas.contains(letra)) {
                System.out.println("Ya has adivinado esa letra. Vamos por mas!.");//mensaje que aparece para cuando se repita la letra y ya se haya adivinado
                continue;//se utiliza para saltar directamente a la siguiente iteracion del bucle while, donde se puede ingresar otra letra
            }

            letrasAdivinadas += letra;//Permite ingresar las letras

            if (!palabraSecreta.contains(letra)) {//Verifica si la letra esta en la palabrasecreta y actualiza intentos fallidos si no esta
                intentosFallidos++;
            }

            if (intentosFallidos >= maxIntentos) {// Si se completan todos los fallos muestra la palabra y termina el juego
                mostrarJuego(palabraSecreta, letrasAdivinadas, intentosFallidos, maxIntentos);
                System.out.println("Has perdido! La palabra era: " + palabraSecreta);
                break;
            }
        }
    }

   //Dibuja el ahorcado    
   public static void mostrarJuego(String palabraSecreta, String letrasAdivinadas, int intentosFallidos, int maxIntentos) {
        System.out.println("Ahorcado:");
        mostrarAhorcado(intentosFallidos);
        System.out.println("Intentos restantes: " + (maxIntentos - intentosFallidos));
        //Muestra los espacios y letras adivinadas de la palabra
        for (int i = 0; i < palabraSecreta.length(); i++) {
            char letra = palabraSecreta.charAt(i);//Permite utilizar cada letra de la palabra secreta en el juego para que el jugador vea que letras ha adivinado y cuales le faltan
            if (letrasAdivinadas.indexOf(letra) >= 0) {// Determina si una letra esta en la palabra secreta que estan intentando adivinar 
                System.out.print(letra + " ");
            } else {
                System.out.print("_ ");
            }
        }
		//Informa sobre las letras adivinadas 
        System.out.println();
        System.out.println("Letras adivinadas: " + letrasAdivinadas);
    }
    //Imprime el dibujo segun los intentos fallidos
    public static void mostrarAhorcado(int intentosFallidos) {
        switch (intentosFallidos) {
            case 0:
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("      |");
                System.out.println("      |");
                System.out.println("      |");
                System.out.println("      |");
                System.out.println("=======");
                break;
            case 1:
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("  O   |");
                System.out.println("      |");
                System.out.println("      |");
                System.out.println("      |");
                System.out.println("=======");
                break;
            case 2:
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("  O   |");
                System.out.println("  |   |");
                System.out.println("      |");
                System.out.println("      |");
                System.out.println("=======");
                break;
            case 3:
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("  O   |");
                System.out.println(" /|   |");
                System.out.println("      |");
                System.out.println("      |");
                System.out.println("=======");
                break;
            case 4:
                System.out.println("  +----+");
                System.out.println("  |    |");
                System.out.println("  O    |");
                System.out.println(" /|\\  |");
                System.out.println("       |");
                System.out.println("       |");
                System.out.println("========");
                break;
            case 5:
                System.out.println("  +----+");
                System.out.println("  |    |");
                System.out.println("  O    |");
                System.out.println(" /|\\  |");
                System.out.println(" /     |");
                System.out.println("       |");
                System.out.println("========");
                break;
            case 6:
                System.out.println("  +----+");
                System.out.println("  |    |");
                System.out.println("  O    |");
                System.out.println(" /|\\  |");
                System.out.println(" / \\  |");
                System.out.println("       |");
                System.out.println("========");
                break;
        }
    }
    //Calcula cuantas letras de la palabra secreta aun no se han adivinado y se devuelve el numero
    public static int calcularLetrasRestantes(String palabraSecreta, String letrasAdivinadas) {
        int letrasRestantes = 0;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (letrasAdivinadas.indexOf(palabraSecreta.charAt(i)) < 0) {//Permite contar cuantas letras de la palabra secreta aun faltan de adivinar y determine que letras han sido  adivinadas.
                letrasRestantes++;
            }
        }
        return letrasRestantes;//Se utiliza para salir del metodo cuando se adivine la palabra o cuando pierda todos los intentos.
    }
}
