package cue.edu.co.mementor_examplee.editor;

/**
 * Clase Memento que almacena el estado interno del Originator.
 * Es un objeto inmutable que guarda el texto en un momento dado.
 */
public class TextMemento {

    private final String state;

    /**
     * Constructor que recibe el estado a almacenar.
     *
     * @param state estado del texto a guardar
     */
    public TextMemento(String state) {
        this.state = state;
    }

    /**
     * Obtiene el estado guardado.
     *
     * @return el texto guardado en este memento
     */
    public String getState() {
        return state;
    }
}
