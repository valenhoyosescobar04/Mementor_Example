package cue.edu.co.mementor_examplee.editor;

/**
 * Clase principal que inicia la aplicación.
 *
 * El método main arranca la interfaz gráfica en el hilo de despacho de eventos (EDT) de Swing,
 * que es el hilo seguro para ejecutar código que interactúa con la UI.
 */
public class Main {

    public static void main(String[] args) {
        // Ejecuta la creación de la ventana EditorScreen en el hilo de eventos de Swing
        javax.swing.SwingUtilities.invokeLater(EditorScreen::new);
    }
}
