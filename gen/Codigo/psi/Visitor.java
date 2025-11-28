// This is a generated file. Not intended for manual editing.
package Codigo.psi;

import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.PsiElement;

public class Visitor extends PsiElementVisitor {

  public void visitAssignment(@NotNull Assignment o) {
    visitPsiElement(o);
  }

  public void visitBlock(@NotNull Block o) {
    visitPsiElement(o);
  }

  public void visitExpression(@NotNull Expression o) {
    visitPsiElement(o);
  }

  public void visitFactor(@NotNull Factor o) {
    visitPsiElement(o);
  }

  public void visitIfStatement(@NotNull IfStatement o) {
    visitPsiElement(o);
  }

  public void visitStatement(@NotNull Statement o) {
    visitPsiElement(o);
  }

  public void visitTerm(@NotNull Term o) {
    visitPsiElement(o);
  }

  public void visitWhileStatement(@NotNull WhileStatement o) {
    visitPsiElement(o);
  }

  public void visitPsiElement(@NotNull PsiElement o) {
    visitElement(o);
  }

}
