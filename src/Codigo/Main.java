package Codigo;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Main extends JFrame {
    private JTextArea entrada;
    private JTextArea salida;
    private JButton analizarBtn;

    public Main() {
        setTitle("Analizador Lexico");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

//entrada
        entrada = new JTextArea();
        entrada.setFont(new Font("Consolas", Font.PLAIN, 14));
        JScrollPane scrollEntrada = new JScrollPane(entrada);
        scrollEntrada.setBorder(BorderFactory.createTitledBorder("Código fuente"));

//salida
        salida = new JTextArea();
        salida.setEditable(false);
        salida.setFont(new Font("Consolas", Font.PLAIN, 14));
        JScrollPane scrollSalida = new JScrollPane(salida);
        scrollSalida.setBorder(BorderFactory.createTitledBorder("Tokens encontrados"));

// Botón analizar
        analizarBtn = new JButton("Analizar");
        analizarBtn.addActionListener(e -> {
            String texto = entrada.getText();
            salida.setText(Analizador.analizarTexto(texto));
        });

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollEntrada, scrollSalida);
        splitPane.setDividerLocation(400);
        splitPane.setResizeWeight(0.5);

        add(analizarBtn, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main ventana = new Main();
            ventana.setVisible(true);
        });
    }
}

