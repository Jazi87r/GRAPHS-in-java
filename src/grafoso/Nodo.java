
package grafoso;


public class Nodo {
    private char Dato;
    private Nodo Liga;

    public Nodo(char Dato, Nodo Liga) {
        this.Dato = Dato;
        this.Liga = null;
    }

    public char getDato() {
        return Dato;
    }

    public void setDato(char Dato) {
        this.Dato = Dato;
    }

    public Nodo getLiga() {
        return Liga;
    }

    public void setLiga(Nodo Liga) {
        this.Liga = Liga;
    }
    
    
    
}
