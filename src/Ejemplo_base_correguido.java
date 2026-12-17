import java.util.Random;
import java.util.Scanner;

public class Ejemplo_base_correguido {
    static int filasmax = 10;
    static int colmax = 10;
    static int vidas = 5;
    static int contenemigos = 0;
    static int contllaves = 0;

    static char fin = 'F';
    static char jugador = 'J';
    static char muro = '#';
    static char llave = 'L';
    static char pocion = 'P';
    static char Portal1 = 'O';
    static char libre = '*';
    static char enemigo = 'E';

    // CAMBIO: permite controlar si los portales, de un solo uso, siguen activos.
    static boolean portalesActivos = true;

    public static void main(String[] args) {
        char[][] matriz = new char[filasmax][colmax];

        // Rellena todas las casillas con el símbolo de espacio libre.
        for (int i = 0; i < filasmax; i++) {
            for (int j = 0; j < colmax; j++) {
                matriz[i][j] = libre;
            }
        }

        // Coloca el final en la última casilla.
        matriz[filasmax - 1][colmax - 1] = fin;

        Random alea = new Random();
        int filaAl = -1;
        int colAl = -1;
        int filOficial = -1;
        int colOficial = -1;

        // Coloca al jugador en una casilla libre y guarda sus coordenadas.
        do {
            filaAl = alea.nextInt(filasmax);
            colAl = alea.nextInt(colmax);
        } while (matriz[filaAl][colAl] != libre);

        matriz[filaAl][colAl] = jugador;
        filOficial = filaAl;
        colOficial = colAl;

        // Coloca los muros en casillas libres.
        for (int i = 0; i < 10; i++) {
            do {
                filaAl = alea.nextInt(filasmax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = muro;
        }

        // Coloca los enemigos en casillas libres.
        for (int i = 0; i < 15; i++) {
            do {
                filaAl = alea.nextInt(filasmax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = enemigo;
        }

        // Coloca las pociones.
        for (int i = 0; i < 5; i++) {
            do {
                filaAl = alea.nextInt(filasmax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = pocion;
        }

        // Coloca las tres llaves.
        for (int i = 0; i < 3; i++) {
            do {
                filaAl = alea.nextInt(filasmax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = llave;
        }

        // Guarda las coordenadas de los dos portales.
        int filapor1 = -1;
        int colppor1 = -1;
        int filapor2 = -1;
        int colppor2 = -1;

        for (int i = 0; i < 2; i++) {
            do {
                filaAl = alea.nextInt(filasmax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);

            matriz[filaAl][colAl] = Portal1;

            if (i == 0) {
                filapor1 = filaAl;
                colppor1 = colAl;
            } else {
                filapor2 = filaAl;
                colppor2 = colAl;
            }
        }

        // Muestra el tablero inicial.
        for (int i = 0; i < filasmax; i++) {
            for (int j = 0; j < colmax; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        Scanner lector = new Scanner(System.in);
        boolean victoria = false; // CAMBIO: guarda si el jugador ha llegado al final.

        do {
            System.out.println("Escribe el movimiento (W/A/S/D): ");
            char mov = Character.toUpperCase(lector.next().charAt(0));
            // CAMBIO: convierte la tecla a mayúscula para aceptar también w, a, s y d.

            int filAnterior = filOficial;
            int colAnterior = colOficial;

            // Calcula la nueva posición según la tecla.
            if (mov == 'W') {
                filOficial--;
            } else if (mov == 'A') {
                colOficial--;
            } else if (mov == 'S') {
                filOficial++;
            } else if (mov == 'D') {
                colOficial++;
            } else {
                System.out.println("Movimiento no válido.");
                continue; // CAMBIO: no procesa una tecla que no sea WASD.
            }

            // Comprueba que el movimiento no salga de los límites.
            if (filOficial < 0 || filOficial >= filasmax
                    || colOficial < 0 || colOficial >= colmax) {
                System.out.println("Fuera de los límites del tablero.");
                filOficial = filAnterior;
                colOficial = colAnterior;
            } else if (matriz[filOficial][colOficial] == libre) {
                // CAMBIO: se usa fila y columna; antes ponías [filOficial][filOficial].
                matriz[filOficial][colOficial] = jugador;
                matriz[filAnterior][colAnterior] = libre;

            } else if (matriz[filOficial][colOficial] == muro) {
                System.out.println("Te has topado con un muro.");
                filOficial = filAnterior;
                colOficial = colAnterior;

            } else if (matriz[filOficial][colOficial] == enemigo) {
                contenemigos++;
                vidas--;

                System.out.println("Te has topado con un enemigo.");
                System.out.println("Enemigos encontrados: " + contenemigos);
                System.out.println("Ahora tienes " + vidas + " vidas.");

                // CAMBIO: se actualiza la casilla de destino con fila y columna.
                matriz[filOficial][colOficial] = jugador;
                matriz[filAnterior][colAnterior] = libre;

                if (vidas <= 0) {
                    System.out.println("Fin del juego: has perdido todas tus vidas.");
                    break; // CAMBIO: termina la partida sin cerrar todo el programa.
                }

            } else if (matriz[filOficial][colOficial] == pocion) {
                vidas += 2;
                System.out.println("Has encontrado una poción. Ahora tienes "
                        + vidas + " vidas.");

                // CAMBIO: se corrige también el índice de la casilla del jugador.
                matriz[filOficial][colOficial] = jugador;
                matriz[filAnterior][colAnterior] = libre;

            } else if (matriz[filOficial][colOficial] == llave) {
                contllaves++;
                System.out.println("Has encontrado una llave.");
                System.out.println("Ahora tienes " + contllaves + " llaves.");

                int llavesRestantes = 3 - contllaves;
                if (llavesRestantes == 0) {
                    System.out.println("Ya tienes todas las llaves. Puedes ir al final.");
                } else {
                    System.out.println("Te quedan " + llavesRestantes
                            + " llaves por encontrar.");
                }

                // CAMBIO: se corrige el índice de la casilla del jugador.
                matriz[filOficial][colOficial] = jugador;
                matriz[filAnterior][colAnterior] = libre;

            } else if (matriz[filOficial][colOficial] == fin) {
                // CAMBIO: ahora el final comprueba que hayas recogido las tres llaves.
                if (contllaves == 3) {
                    matriz[filOficial][colOficial] = jugador;
                    matriz[filAnterior][colAnterior] = libre;
                    victoria = true;
                    System.out.println("¡Enhorabuena! Has terminado el juego.");
                } else {
                    System.out.println("Aún necesitas encontrar las tres llaves.");
                    filOficial = filAnterior;
                    colOficial = colAnterior;
                }

            } else if (portalesActivos
                    && matriz[filOficial][colOficial] == Portal1) {
                // CAMBIO: comprueba el símbolo del portal en vez de comparar solo coordenadas.
                System.out.println("Has encontrado un portal. ¡Te teletransportas!");

                matriz[filAnterior][colAnterior] = libre;

                if (filOficial == filapor1 && colOficial == colppor1) {
                    filOficial = filapor2;
                    colOficial = colppor2;
                } else {
                    filOficial = filapor1;
                    colOficial = colppor1;
                }

                // CAMBIO: ambos portales desaparecen y el jugador aparece en la salida.
                matriz[filapor1][colppor1] = libre;
                matriz[filapor2][colppor2] = libre;
                matriz[filOficial][colOficial] = jugador;
                portalesActivos = false;
            }

            // Muestra el tablero después del movimiento.
            for (int i = 0; i < filasmax; i++) {
                for (int j = 0; j < colmax; j++) {
                    System.out.print(matriz[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println("Vidas: " + vidas + " | Llaves: " + contllaves);

        } while (vidas > 0 && !victoria); // CAMBIO: se para al ganar o quedarse sin vidas.

        lector.close(); // Cierra Scanner al terminar.
    }
}