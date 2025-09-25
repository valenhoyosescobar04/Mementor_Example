package cue.edu.co.mementor_examplee.editor;

/**
 * Clase Originator en el patrón Memento.
 *
 * Esta clase representa el editor de texto cuyo estado (texto) se puede guardar y restaurar.
 * Se encarga de crear los objetos Memento que contienen un snapshot del estado actual.
 */
public class TextEditor {
    private String text = "";

    /**
     * Cambia el texto actual del editor.
     *
     * @param text nuevo texto
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Obtiene el texto actual.
     *
     * @return texto actual
     */
    public String getText() {
        return text;
    }

    /**
     * Crea un memento que contiene el estado actual del texto.
     *
     * @return nuevo objeto TextMemento que almacena el estado
     */
    public TextMemento save() {
        System.out.println("Guardando estado: " + text);
        return new TextMemento(text);
    }

    /**
     * Restaura el texto desde un estado guardado en un memento.
     *
     * @param memento el memento desde donde restaurar el texto
     */
    public void restore(TextMemento memento) {
        this.text = memento.getState();
        System.out.println("Restaurando estado: " + text);
    }
}
