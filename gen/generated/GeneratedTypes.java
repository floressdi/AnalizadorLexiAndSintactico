// This is a generated file. Not intended for manual editing.
package generated;

import com.intellij.psi.tree.IElementType;
import com.intellij.psi.PsiElement;
import com.intellij.lang.ASTNode;
import generated.psi.impl.*;

public interface GeneratedTypes {

  IElementType ASSIGNMENT = new IElementType("ASSIGNMENT", null);
  IElementType BLOCK = new IElementType("BLOCK", null);
  IElementType EXPRESSION = new IElementType("EXPRESSION", null);
  IElementType FACTOR = new IElementType("FACTOR", null);
  IElementType IF_STATEMENT = new IElementType("IF_STATEMENT", null);
  IElementType STATEMENT = new IElementType("STATEMENT", null);
  IElementType TERM = new IElementType("TERM", null);
  IElementType WHILE_STATEMENT = new IElementType("WHILE_STATEMENT", null);

  IElementType CADENA = new IElementType("Cadena", null);
  IElementType CARACTER = new IElementType("Caracter", null);
  IElementType DIVISION = new IElementType("Division", null);
  IElementType IDENTIFICADOR = new IElementType("Identificador", null);
  IElementType IGUAL = new IElementType("Igual", null);
  IElementType MULTIPLICACION = new IElementType("Multiplicacion", null);
  IElementType NUMERO = new IElementType("Numero", null);
  IElementType RESERVADAS = new IElementType("Reservadas", null);
  IElementType RESTA = new IElementType("Resta", null);
  IElementType SUMA = new IElementType("Suma", null);

  class Factory {
    public static PsiElement createElement(ASTNode node) {
      IElementType type = node.getElementType();
      if (type == ASSIGNMENT) {
        return new AssignmentImpl(node);
      }
      else if (type == BLOCK) {
        return new BlockImpl(node);
      }
      else if (type == EXPRESSION) {
        return new ExpressionImpl(node);
      }
      else if (type == FACTOR) {
        return new FactorImpl(node);
      }
      else if (type == IF_STATEMENT) {
        return new IfStatementImpl(node);
      }
      else if (type == STATEMENT) {
        return new StatementImpl(node);
      }
      else if (type == TERM) {
        return new TermImpl(node);
      }
      else if (type == WHILE_STATEMENT) {
        return new WhileStatementImpl(node);
      }
      throw new AssertionError("Unknown element type: " + type);
    }
  }
}
