//Jose Pinto 25063
import java.util.ArrayList;
import java.util.Collections; //libreria util para modificar listas
import java.util.List;
import java.util.Random;
public class Tablero {
    private final int n;
    private Celda[][] fichas;
    private final Random rnd = new Random();

    public Tablero(int n){
        this.n = n;
        this.fichas = new Celda[n][n];
        llenarTableroAleartoriamente(); //Asigna los caracteres aleartorios a las celdas
    }
    //Asignar caracteres aleartoriamente en el tablero
    public void llenarTableroAleartoriamente(){
        List<Character> lista = generarSimbolos();
        Collections.shuffle(lista, rnd); //Reparte los caracteres en la lista aleartoriamente
        int idx = 0; //Variable de aumento para ir asignando caracteres de la lista a las celdas
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                char simbolo = lista.get(idx++);
                fichas[i][j] = new Celda(simbolo);
            }
        }
    }
    //Genera simbolos dependiendo de el tamaño del tablero
    public List<Character> generarSimbolos(){
        int pares = (n * n)/2;
        List<Character> lista = new ArrayList<>();
        char letra = 'A';
        for (int i = 0; i < pares; i++){
            lista.add(letra); //Agrega la letra a la lista 
            lista.add(letra); //Agrega dos veces la misma letra para formar el par
            letra++;
        }
        return lista;
    }
    //Getters de atributos
    public Celda getCelda(int fila, int col){ return this.fichas[fila][col]; }
    public int getTamano(){ return this.n; }
}