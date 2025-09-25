package cue.edu.co.mementor_examplee.editor;

import java.util.Stack;

/**
 * Clase Caretaker que almacena y gestiona el historial de estados (Mementos).
 * Es responsable de guardar y proveer los estados previos para la función "deshacer".
 */
public class Caretaker {

    private final Stack<TextMemento> history = new Stack<>();

    /**
     * Guarda un nuevo Memento en el historial.
     *
     * @param memento estado a guardar
     */
    public void saveMemento(TextMemento memento) {
        history.push(memento);
        System.out.println("Historial actualizado: " + history.size());
    }

    /**
     * Retorna el estado anterior y elimina el estado actual del historial.
     * Si no hay estados previos devuelve null.
     *
     * @return Memento anterior o null si no hay historial
     */
    public TextMemento getPrevious() {
        if (history.size() > 1) {
            history.pop(); // Quita el estado actual
            return history.peek(); // Devuelve el anterior
        }
        System.out.println("No hay estados previos");
        return null;
    }
}
