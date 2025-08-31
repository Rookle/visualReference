package com.rookle.visualreference.diagram;

import com.intellij.diagram.AbstractDiagramElementManager;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.actionSystem.DataContext;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiMethod;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MethodCallDiagramElementManager extends AbstractDiagramElementManager<PsiElement> {


    @Override
    public @Nullable PsiElement findInDataContext(@NotNull DataContext dataContext) {
        if (CommonDataKeys.PSI_ELEMENT.getData(dataContext) instanceof PsiMethod) {
            return CommonDataKeys.PSI_ELEMENT.getData(dataContext);
        }
        return null;
    }

    @Override
    public boolean isAcceptableAsNode(@Nullable Object o) {
        return o instanceof PsiElement;
    }

    @Override
    public @Nullable @Nls String getElementTitle(PsiElement psiElement) {
        return new MethodNode(psiElement).getMethodQualifiedName();
    }

    @Override
    public @Nullable @Nls String getNodeTooltip(PsiElement psiElement) {
        return "";
    }


}
