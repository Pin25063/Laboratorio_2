//Jose Pinto 25063
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Controlador controlador = new Controlador();
        //Solicitud de nombre de jugadores
        System.out.println("== Juego de Memoria ==");
        System.out.print("Nombre del Jugador 1: ");
        String nombre1 = sc.nextLine().trim();
        System.out.print("Nombre del Jugador 2: ");
        String nombre2 = sc.nextLine().trim();
        //Creacion de jugadores 
        Jugador j1 = new Jugador(nombre1);
        Jugador j2 = new Jugador(nombre2);
        //Variable de control de juego
        boolean seguirSesion = true;
        while (seguirSesion) {
            int n = 0;
            //Variable de control para el tamano de el tablero
            boolean tamOk = false;
            while(!tamOk) {
                System.out.print("Ingrese N (tablero N x N, " + Controlador.TAM_MIN + "-" + Controlador.TAM_MAX + " y N par): ");
                n = sc.nextInt(); sc.nextLine(); 
                if (!controlador.validarTamano(n)) {
                    System.out.println("Tamano invalido. Intente de nuevo.");
                } else {
                    tamOk = true;
                    }
                }
            
            // Crear Tablero y Juego
            Tablero tablero = new Tablero(n);
            Juego juego = new Juego(tablero, j1, j2);
            System.out.println("\nTablero " + n + "x" + n + " creado. Pares: " + controlador.calcularPares(n));
            System.out.println("");imprimirTablero(tablero);
            // Bucle principal de la partida
            while (!juego.haTerminado()) {
                System.out.println("\nTurno de: " + juego.getJugadorActual().getNombre());
                // Primera seleccion
                boolean primeraOK = false;
                while(!primeraOK) {
                    // Fila 1
                    System.out.print("Fila (primera): ");
                    int f1 = sc.nextInt(); sc.nextLine();
                    // Columna 1
                    System.out.print("Columna (primera): ");
                    int c1 = sc.nextInt(); sc.nextLine();
                    try {
                        boolean cambio = juego.seleccionarPrimera(f1, c1, controlador); // puede lanzar IllegalArgumentException
                        if (cambio) {
                            primeraOK = true;
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Seleccion invalida: " + e.getMessage());
                    }
                }

                // Mostrar con primera revelada
                System.out.println(""); imprimirTablero(tablero);

                // Segunda seleccion
                boolean segundaOK = false;
                while(!segundaOK) {
                    // Fila 2
                    System.out.print("Fila (segunda): ");
                    int f2 = sc.nextInt(); sc.nextLine();
                    // Columna 2
                    System.out.print("Columna (segunda): ");
                    int c2 = sc.nextInt(); sc.nextLine();
                    try {
                        juego.seleccionarSegunda(f2, c2, controlador); // puede lanzar IllegalArgumentException
                        segundaOK = true;
                    } catch (IllegalArgumentException e) {
                        System.out.println("Seleccion invalida: " + e.getMessage() +"\n");
                    }
                }
                // Mostrar ambas reveladas
                System.out.println(" ");imprimirTablero(tablero);

                // Resolver intento
                boolean acierto = juego.resolverIntento();

                if (acierto) {
                    System.out.println("Par encontrado! Mantienes el turno, " + juego.getJugadorActual().getNombre() + ".\n");
                } else {
                    System.out.println("No coinciden. Presiona ENTER para continuar...");
                    sc.nextLine(); // pausa para que vean las dos cartas
                    juego.aplicarPostResolucion(controlador); // oculta y alterna turno
                }

                imprimirTablero(tablero);
                System.out.println("Puntos -> " + j1.getNombre() + ": " + j1.getPuntos() + " | " + j2.getNombre() + ": " + j2.getPuntos());
            }

            // Fin de partida
            if (juego.haTerminado()) {
                System.out.println("\nJuego terminado!");
                System.out.println("Puntos -> " + j1.getNombre() + ": " + j1.getPuntos() + " | " + j2.getNombre() + ": " + j2.getPuntos());
                if (j1.getPuntos() > j2.getPuntos()) {
                    System.out.println("Ganador: " + j1.getNombre());
                } else if (j2.getPuntos() > j1.getPuntos()) {
                    System.out.println("Ganador: " + j2.getNombre());
                } else {
                    System.out.println("Empate.");
                }
            }
            // Jugar otra vez?
            System.out.print("\nQuiere jugar otra vez? (1. Si/ 2. No): ");
            int o = sc.nextInt();
            if (o == 2) {
                seguirSesion = false;
                }
            }
            // Resultado final del juego total
            System.out.println("\nResultado final del juego:");
            System.out.println("Puntos -> " + j1.getNombre() + ": " + j1.getPuntos() + " | " + j2.getNombre() + ": " + j2.getPuntos());
        }
    private static void imprimirTablero(Tablero t) {
        int n = t.getTamano();
        // Encabezado de columnas
        System.out.print("   ");
        for (int c = 0; c < n; c++) {
            System.out.print(" " + c);
        }
        System.out.print("\n   ");
        for (int c = 0; c < n; c++){
            System.out.print("--");
        }
        System.out.println();
        // Filas
        for (int f = 0; f < n; f++) {
            System.out.print(" " + f+"|");
            for (int c = 0; c < n; c++) {
                Celda cel = t.getCelda(f, c);
                char ch = (cel.isRevelada() || cel.isEmparejada()) ? cel.getSimbolo() : '.'; // oculta
                System.out.print(" " + ch);
            }
            System.out.println();
        }
    }
}
