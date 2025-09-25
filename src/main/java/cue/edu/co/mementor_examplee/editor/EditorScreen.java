package cue.edu.co.mementor_examplee.editor;

import javax.swing.*;
import java.awt.*;

/**
 * Clase que representa la ventana principal del editor de texto con patrón Memento.
 * Implementa la UI usando JFrame y Swing para interactuar con el usuario.
 */
public class EditorScreen extends JFrame {
    private final TextEditor editor = new TextEditor();  // Originator: objeto que guarda y restaura estado
    private final Caretaker caretaker = new Caretaker(); // Caretaker: administra historial de mementos
    private final JTextField textField = new JTextField(20); // Campo para escribir texto
    private final JLabel label = new JLabel("Texto actual:"); // Etiqueta que muestra el texto actual

    /**
     * Constructor que inicializa la pantalla, los componentes visuales y sus acciones.
     */
    public EditorScreen() {
        setTitle("Editor Memento Demo");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Colores pastel usados en la UI
        Color rosaPastel = new Color(255, 182, 193);
        Color rosaClaro = new Color(255, 255, 255);  // fondo blanco
        Color textoGris = new Color(80, 80, 80);

        // Panel principal con fondo blanco y organización vertical
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(rosaClaro);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Configuración del campo de texto (fuente, colores, borde redondeado)
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        textField.setBackground(Color.WHITE);
        textField.setForeground(textoGris);
        textField.setBorder(BorderFactory.createLineBorder(rosaPastel, 2, true));
        textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        // Creación de botones "Guardar" y "Deshacer"
        JButton saveBtn = new JButton("Guardar");
        JButton undoBtn = new JButton("Deshacer");

        // Aplicar estilo común a los botones
        JButton[] botones = {saveBtn, undoBtn};
        for (JButton btn : botones) {
            btn.setBackground(rosaPastel);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        }

        // Acción botón Guardar:
        // - Toma el texto actual del campo
        // - Lo guarda en el objeto editor (originador)
        // - Crea un memento y lo agrega al historial en caretaker (cuidador)
        // - Actualiza la etiqueta para mostrar el texto guardado
        saveBtn.addActionListener(e -> {
            editor.setText(textField.getText());
            caretaker.saveMemento(editor.save());
            label.setText("Texto actual: " + editor.getText());
        });

        // Acción botón Deshacer:
        // - Obtiene el estado previo guardado del historial (memento)
        // - Si existe, restaura el editor y actualiza la UI (campo y etiqueta)
        undoBtn.addActionListener(e -> {
            TextMemento memento = caretaker.getPrevious();
            if (memento != null) {
                editor.restore(memento);
                textField.setText(editor.getText());
                label.setText("Texto actual: " + editor.getText());
            }
        });

        // Configuración del label que muestra el texto actual
        label.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        label.setForeground(textoGris);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Agregar componentes al panel principal
        mainPanel.add(textField);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(saveBtn);
        mainPanel.add(Box.createVerticalStrut(8));
        mainPanel.add(undoBtn);
        mainPanel.add(Box.createVerticalStrut(12));
        mainPanel.add(label);

        // Agregar el panel principal al JFrame
        add(mainPanel, BorderLayout.CENTER);

        setSize(400, 250);
        setLocationRelativeTo(null); // Centrar ventana en pantalla
        setVisible(true);
    }
}