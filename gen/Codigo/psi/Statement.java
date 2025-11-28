// This is a generated file. Not intended for manual editing.
package Codigo.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface Statement extends PsiElement {

  @Nullable
  Assignment getAssignment();

  @Nullable
  Block getBlock();

  @Nullable
  IfStatement getIfStatement();

  @Nullable
  WhileStatement getWhileStatement();

}
