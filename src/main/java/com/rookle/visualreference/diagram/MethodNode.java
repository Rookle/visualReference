package com.rookle.visualreference.diagram;

import com.intellij.diagram.DiagramNodeBase;
import com.intellij.openapi.util.Iconable;
import com.intellij.psi.*;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

public class MethodNode extends DiagramNodeBase<PsiElement> {
    private PsiMethod psiMethod;
    private String  methodQualifiedName;


    public MethodNode(PsiElement psiElement) {
        super(MethodCallDiagramProvider.getInstance());
        if (psiElement instanceof PsiMethod) {
            psiMethod = (PsiMethod) psiElement;
            methodQualifiedName = generatedMethodQualifiedName(psiMethod);
        }
    }


    /**
     * 获取标识元素
     *
     * @return PsiElement 返回psiMethod作为标识元素，不能为空
     */
    @Override
    public @NotNull PsiElement getIdentifyingElement() {
        return psiMethod;
    }

    /**
     * 获取工具提示文本
     *
     * @return String 返回空字符串作为工具提示，可能为空
     */
    @Override
    public @Nullable @Nls String getTooltip() {
        return "";
    }

    /**
     * 获取图标
     *
     * @return Icon 返回null表示不显示图标，可能为空
     */
    @Override
    public @Nullable Icon getIcon() {
        return getIdentifyingElement().getIcon(Iconable.ICON_FLAG_VISIBILITY);
    }

    public PsiMethod getPsiMethod() {
        return psiMethod;
    }

    public String getMethodQualifiedName() {
        return methodQualifiedName;
    }


    // 获取方法全限定名
    private String generatedMethodQualifiedName(PsiMethod method) {
        StringBuilder qualifiedName = new StringBuilder();

        PsiClass containingClass = method.getContainingClass();
        if (containingClass != null) {
            String classQualifiedName = containingClass.getQualifiedName();
            if (classQualifiedName != null && !classQualifiedName.isEmpty()) {
                qualifiedName.append(classQualifiedName);
            } else {
                qualifiedName.append(containingClass.getName());
            }
        } else {
            qualifiedName.append("Unknown");
        }

        qualifiedName.append("#").append(method.getName()).append("(");

        // 添加参数类型
        PsiParameter[] parameters = method.getParameterList().getParameters();
        for (int i = 0; i < parameters.length; i++) {
            if (i > 0) {
                qualifiedName.append(", ");
            }
            PsiType type = parameters[i].getType();
            qualifiedName.append(type.getCanonicalText());
        }

        qualifiedName.append(")");

        return qualifiedName.toString();
    }


}
