//Jose Pinto 25063
public class Juego {
    private Tablero tablero;
    private Jugador[] jugadores; 
    private int turno;                 
    private boolean primeraHecha;      
    private int f1, c1, f2, c2;            
    private int paresPendientes;
    private boolean pendienteOcultar = false;
    public Juego(Tablero tablero, Jugador j1, Jugador j2) {
        this.tablero = tablero;
        this.jugadores = new Jugador[] { j1, j2 };
        this.turno = 0; // empieza jugador 0 por defecto
        this.primeraHecha = false;
        this.paresPendientes = (tablero.getTamano() * tablero.getTamano()) / 2;
    }
    //Realizar la primera eleccion del jugador
    public boolean seleccionarPrimera(int fila, int col, Controlador ctrl) {
        // puede lanzar IllegalArgumentException si está fuera de rango / revelada / emparejada
        ctrl.validarSeleccion(tablero, fila, col);
        Celda c = tablero.getCelda(fila, col);
        boolean cambio = c.revelar(); // deberia ser true si paso la validacion
        f1 = fila;
        c1 = col;
        primeraHecha = true;
        return cambio;
    }
    //Realizar la segunda eleccion del jugador
    public boolean seleccionarSegunda(int fila, int col, Controlador ctrl) {
        if (fila == f1 && col == c1) {
            throw new IllegalArgumentException("No puedes seleccionar la misma celda dos veces.");
        }
        ctrl.validarSeleccion(tablero, fila, col); // puede lanzar IllegalArgumentException
        Celda segunda = tablero.getCelda(fila, col);
        segunda.revelar();
        f2 = fila; c2 = col;
        Celda primera = tablero.getCelda(f1, c1);
        return primera.getSimbolo() == segunda.getSimbolo();
    }
    //Validar si el intento acerto o no
    public boolean resolverIntento() {
        Celda a = tablero.getCelda(f1, c1);
        Celda b = tablero.getCelda(f2, c2);
        boolean coincide = a.getSimbolo() == b.getSimbolo();
        if (coincide) {
            a.marcarEmparejada();
            b.marcarEmparejada();
            jugadores[turno].ganarPuntos();
            paresPendientes--; // queda un par menos
            primeraHecha = false; // listo para el proximo turno
            return true; // hubo pareja correcta
        } else {
            // dejamos ambas visibles para que Main las muestre
            pendienteOcultar = true; // se ocultaran despues de que el usuario vea el tablero
            return false; // no hubo pareja
        }
    }
    //Resolver el efecto de si acerto o no
    public void aplicarPostResolucion(Controlador ctrl) {
        if (pendienteOcultar) {
            tablero.getCelda(f1, c1).ocultar();
            tablero.getCelda(f2, c2).ocultar();
            turno = ctrl.alternarTurno(turno); // cambiar de jugador
            pendienteOcultar = false;
            primeraHecha = false; // listo para el proximo intento
        }
    }
    //Getters 
    public boolean haTerminado() { return paresPendientes == 0; }
    public Tablero getTablero() { return tablero; }
    public Jugador getJugadorActual() { return jugadores[turno]; }
    public int getTurno() { return turno; }
    public int getParesPendientes() { return paresPendientes; }
}