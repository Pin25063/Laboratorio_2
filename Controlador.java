//Jose Pinto 25063
public class Controlador {
    public static final int TAM_MIN = 2;
    public static final int TAM_MAX = 6;
    //Validar si el tamano es valido para la tabla 
    public boolean validarTamano(int n) {
        if (n < TAM_MIN || n > TAM_MAX) return false;
        return n % 2 == 0;
    }
    //Validar si la eleccion es valida en el tablero
    public void validarEnRango(Tablero t, int fila, int col) {
        int n = t.getTamano();
        if (fila < 0 || fila >= n || col < 0 || col >= n) {
            throw new IllegalArgumentException("La posicion ("+fila+","+col+") esta fuera de rango.");
        }
    }
    // Calculo de pares totales en el 
    public int calcularPares(int n) {
        return (n * n) / 2;
    }
    //Validar si la eleccion del jugador es valida
    public void validarSeleccion(Tablero t, int fila, int col) {
        validarEnRango(t, fila, col);
        Celda c = t.getCelda(fila, col);
        if (c.isEmparejada()) {
            throw new IllegalArgumentException("Esa celda ya esta emparejada.");
        }
        if (c.isRevelada()) {
            throw new IllegalArgumentException("Esa celda ya esta revelada");
        }
    }
    //Cambiar el turno usando el indice del array de jugadores
    public int alternarTurno(int turnoActual) {
        return 1 - turnoActual; 
    }
}