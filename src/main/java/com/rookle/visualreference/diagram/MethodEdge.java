package com.rookle.visualreference.diagram;

import com.intellij.diagram.DiagramEdgeBase;
import com.intellij.diagram.DiagramNode;
import com.intellij.diagram.DiagramRelationshipInfo;
import com.intellij.psi.PsiElement;
import org.jetbrains.annotations.NotNull;

public class MethodEdge extends DiagramEdgeBase<PsiElement> {
    public MethodEdge(@NotNull DiagramNode<PsiElement> source, @NotNull DiagramNode<PsiElement> target, @NotNull DiagramRelationshipInfo relationship) {
        super(source, target, relationship);
    }
}
