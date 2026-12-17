import java.util.Random;
import java.util.Scanner;

public class Ejemplo_base{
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

    static void main(String[] args) {
        char[][] matriz = new char [filasmax][colmax];
        for (int i = 0; i < filasmax; i++) {
            for (int j = 0; j < colmax; j++) {
                matriz[i][j] = libre;
            }
        }
        matriz[filasmax - 1][colmax - 1] = fin;

        Random alea = new Random();
        int filaAl = -1;
        int colAl = -1;
        int filOficial = -1;
        int colOficial = -1;

        // Posición del jugador
        for (int i = 0; i < 1; i++) {
            do {
                filaAl = alea.nextInt(filasmax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = jugador;
            filOficial = filaAl;
            colOficial = colAl;
        }

        // Posición de los muros
        for (int i = 0; i < 10; i++) {
            do {
                filaAl = alea.nextInt(filasmax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = muro;
        }

        // Posición de los enemigos
        for (int i = 0; i < 15; i++) {
            do {
                filaAl = alea.nextInt(filasmax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = enemigo;
        }

        // Posición de las pociones
        for (int i = 0; i < 5; i++) {
            do {
                filaAl = alea.nextInt(filasmax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = pocion;
        }

        // Posición de los LLaves
        for (int i = 0; i < 3; i++) {
            do {
                filaAl = alea.nextInt(filasmax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = llave;
        }

        // Posición de los portales y las oficializo para un futuro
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
            if (i == 0){
                filapor1 = filaAl;
                colppor1 = colAl;
            } else {
                filapor2 = filaAl;
                colppor2 = colAl;
            }
        }

        // Imprimir el tablero
        for (int i = 0; i < filasmax; i++) {
            for (int j = 0; j < colmax; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        // Movimiento
        Scanner lector = new Scanner(System.in);

        do {
            System.out.println("Escribe el movimiento");
            char mov = lector.next().charAt(0);
            int filAnterior = filOficial;
            int colAnterior = colOficial;
            if (mov == 'W'){
                filOficial--;
            } else if (mov == 'A') {
                colOficial--;
            } else if (mov == 'S') {
                filOficial++;
            } else if (mov == 'D') {
                colOficial++;
            }

            if (filOficial < 0 || filOficial >= filasmax || colOficial < 0 || colOficial >= colmax){
                System.out.println("Fuera de los limites del tablero");
                filOficial = filAnterior;
                colOficial = colAnterior;
            } else {
                if (matriz[filOficial][colOficial] == libre){
                    matriz[filOficial][filOficial] = jugador;
                    matriz[filAnterior][colAnterior] = libre;
                } else if (matriz[filOficial][colOficial] == muro) {
                    System.out.println("Te has topado con un muro");
                    filOficial = filAnterior;
                    colOficial = colAnterior;
                } else if (matriz[filOficial][colOficial] == enemigo) {
                    contenemigos++;
                    System.out.println("Te has topado con un enemigo ");
                    System.out.println("Te has toado con un total de " + contenemigos + " enemigos");
                    System.out.println("Se te va a restar 1 vida");
                    vidas--;
                    matriz[filOficial][filOficial] = jugador;
                    matriz[filAnterior][colAnterior] = libre;
                    System.out.println("Ahora tienes " + vidas + " vidas");
                    if (vidas == 0){
                        System.out.println("Fin del juego has perdido todas las vidas que tenias");
                        System.exit(0);
                    }
                } else if (matriz[filOficial][colOficial] == pocion) {
                    vidas = vidas + 2;
                    System.out.println("Has encontrado una poción ahora tienes " + vidas + " vidas");
                    matriz[filOficial][filOficial] = jugador;
                    matriz[filAnterior][colAnterior] = libre;
                } else if (matriz[filOficial][colOficial] == llave) {
                    System.out.println("Te has topado con una llave");
                    contllaves++;
                    System.out.println("Ahora tienes " + contllaves + " llaves");
                    int llavesrestantes = 3 - contllaves;
                    if (llavesrestantes == 0){
                        System.out.println("Ya tienes todas las llaves necesarias puedes ir al final");
                    } else {
                        System.out.println("Te quedan " + llavesrestantes + " llaves por encontrar");
                    }
                    matriz[filOficial][filOficial] = jugador;
                    matriz[filAnterior][colAnterior] = libre;
                } else if (filOficial == filapor1 && colOficial == colppor1) {
                    System.out.println("Has encontrado un portat vas a ser teletransportado al otro lado");
                    matriz[filAnterior][colAnterior] = libre;
                    filOficial = filapor2;
                    colOficial = colppor2;
                    matriz[filapor1][colppor1] = libre;
                    matriz[filapor2][colppor2] = jugador;
                } else if (filOficial == filapor2 && colOficial == colppor2) {
                    System.out.println("Has encontrado un portat vas a ser teletransportado al otro lado");
                    matriz[filAnterior][colAnterior] = libre;
                    filOficial = filapor1;
                    colOficial = colppor1;
                    matriz[filapor2][colppor2] = libre;
                    matriz[filapor1][colppor1] = jugador;
                }
                // Imprimir el tablero
                for (int i = 0; i < filasmax; i++) {
                    for (int j = 0; j < colmax; j++) {
                        System.out.print(matriz[i][j] + " ");
                    }
                    System.out.println();
                }
            }
        } while (vidas > 0);



    }
}