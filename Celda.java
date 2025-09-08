//Jose Pinto 25063
//Implementacion de clase celda para poder mostrar los caracteres el tablero
public class Celda {
    private final char simbolo;
    private boolean revelada;
    private boolean emparejada;

    public Celda(char simbolo) {
        this.simbolo = simbolo;
        this.revelada = false;
        this.emparejada = false;
    }
    //getters de atributos
    public char getSimbolo() { return this.simbolo; }
    public boolean isRevelada() { return this.revelada;}
    public boolean isEmparejada() { return this.emparejada; }
    //Cambiar estado de impresion
    public boolean revelar() { 
        if (emparejada) return false; // no cambia nada si ya está emparejada
        if (!revelada) {
            revelada = true;
            return true; // hubo cambio de estado
        }
        return false; // ya estaba revelada
    }
    //Cambiar estado de impresion
    public boolean ocultar() {
        if (emparejada) return false; // una celda emparejada queda siempre visible
        if (revelada) {
            revelada = false;
            return true; // hubo cambio de estado
        }
        return false; // ya estaba oculta
    }
    //Cambiar estado de emparejado
    public boolean marcarEmparejada() {
        if (!emparejada) {
            emparejada = true;
            revelada = true; // al emparejar se queda visible
            return true;
        }
        return false; // ya estaba emparejada
    }
}
