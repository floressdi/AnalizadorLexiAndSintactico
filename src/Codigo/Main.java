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

//analizar
        analizarBtn = new JButton("Analizar");
        analizarBtn.addActionListener(e -> analizarTexto());

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollEntrada, scrollSalida);
        splitPane.setDividerLocation(400);
        splitPane.setResizeWeight(0.5);

        add(analizarBtn, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
    }

    private void analizarTexto() {
        salida.setText("");
        try {
            String texto = entrada.getText();
            Reader reader = new StringReader(texto);
            Lexer lexer = new Lexer(reader);

            Tokens token;
            while ((token = lexer.yylex()) != null) {
                switch (token) {
                    case Identificador, Numero, Reservadas, OperadorLog:
                        salida.append("Token: " + token + " = " + lexer.lexeme + "\n");
                        break;

                    case Suma, Resta, Multiplicacion, Division, Igual:
                        salida.append("Token: " + token + "\n");
                        break;

                    case ERROR:
                        salida.append("Token: ERROR" + "\n");
                        break;

                    case NumeroControl:
                        String nc = lexer.lexeme;
                        //regex
                        if (nc.matches("([0-9]{2})([0-9]{2})([0-9])([0-9]{3})")) {
                            String anio = nc.substring(0, 2);
                            String mes = nc.substring(2, 4);
                            String plantel = nc.substring(4, 5);
                            String aleatorio = nc.substring(5, 8);

                            salida.append("Numero de Control = " + nc + "\n");
                            salida.append("Año: " + anio + "\n");
                            salida.append("Mes: " + mes + "\n");
                            salida.append("Plantel: " + plantel + "\n");
                            salida.append("Aleatorio: " + aleatorio + "\n");
                        }
                        break;

                    case NumeroTelefono:
                        String nt = lexer.lexeme;
                        //regeex 2
                        if (nt.matches("(833|841|481)[0-9]{7}")) {
                            String lada = nt.substring(0, 3);
                            String aleatorio = nt.substring(3, 6);
                            String aleatorio2 = nt.substring(6, 10);

                            salida.append("Numero de Telefono = " + nt + "\n");
                            salida.append("Lada: " + lada + "\n");
                            salida.append("Aleatorio: " + aleatorio + "\n");
                            salida.append("Aleatorio2: " + aleatorio2 + "\n");
                        }
                        break;

                    default:
                        salida.append("Token: " + token + " = " + lexer.lexeme + "\n");
                }
            }
        } catch (Exception ex) {
            salida.setText("Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main ventana = new Main();
            ventana.setVisible(true);
        });
    }
}

