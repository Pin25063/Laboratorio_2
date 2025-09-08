//Jose Pinto 25063
public class Jugador {
    private String nombre;
    private int puntos;
    //Constructor de Jugador
    public Jugador(String nombre){
        this.nombre = nombre;
        this.puntos = 0;
    }
    //Getters y setters
    public void ganarPuntos(){ this.puntos++; }
    public String getNombre(){ return this.nombre; }
    public int getPuntos(){ return this.puntos; }
}
