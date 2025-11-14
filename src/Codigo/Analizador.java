package Codigo;

import java.io.Reader;
import java.io.StringReader;

public class Analizador {

    public static String analizarTexto(String texto) {
        StringBuilder salida = new StringBuilder();

        try {
            Reader reader = new StringReader(texto);
            Lexer lexer = new Lexer(reader);

            Tokens token;
            while ((token = lexer.yylex()) != null) {
                switch (token) {
                    case Identificador, Numero, Reservadas, OperadorLog:
                        salida.append("Token: ").append(token).append(" = ").append(lexer.lexeme).append("\n");
                        break;

                    case Suma, Resta, Multiplicacion, Division, Igual, Mayor, Menor, Diferente, Cadena, MenorIgual, IgualIgual, MayorIgual, Caracter:
                        salida.append("Token: ").append(token).append("\n");
                        break;

                    case ERROR:
                        salida.append("Token: ERROR\n");
                        break;
//------------------------------------------------------------------------------------------
//----------------- Casos regex ------------------------------------------------------------
//------------------------------------------------------------------------------------------
                    case NumeroControl:
                        String nc = lexer.lexeme;
                        if (nc.matches("([0-9]{2})([0-9]{2})([0-9])([0-9]{3})")) {
                            String anio = nc.substring(0, 2);
                            String mes = nc.substring(2, 4);
                            String plantel = nc.substring(4, 5);
                            String aleatorio = nc.substring(5, 8);

                            salida.append("Numero de Control = ").append(nc).append("\n")
                                    .append("Año: ").append(anio).append("\n")
                                    .append("Mes: ").append(mes).append("\n")
                                    .append("Plantel: ").append(plantel).append("\n")
                                    .append("Aleatorio: ").append(aleatorio).append("\n");
                        }
                        break;

                    case NumeroTelefono:
                        String nt = lexer.lexeme;
                        if (nt.matches("(833|841|481)[0-9]{7}")) {
                            String lada = nt.substring(0, 3);
                            String aleatorio = nt.substring(3, 6);
                            String aleatorio2 = nt.substring(6, 10);

                            salida.append("Numero de Telefono = ").append(nt).append("\n")
                                    .append("Lada: ").append(lada).append("\n")
                                    .append("Aleatorio: ").append(aleatorio).append("\n")
                                    .append("Aleatorio2: ").append(aleatorio2).append("\n");
                        }
                        break;

//------------------------------------------------------------------------------------------
//------------------------------------------------------------------------------------------
//------------------------------------------------------------------------------------------

                    default:
                        salida.append("Token: ").append(token).append(" = ").append(lexer.lexeme).append("\n");
                }
            }
        } catch (Exception ex) {
            salida.append("Error: ").append(ex.getMessage());
        }

        return salida.toString();
    }
}
