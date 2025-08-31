package com.rookle.visualreference.diagram;

import com.intellij.diagram.*;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.util.NlsContexts;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;



public class MethodCallDiagramProvider extends BaseDiagramProvider<PsiElement> {
    public static final String ID = "MethodCallDiagram";
    private DiagramElementManager<PsiElement> myElementManager = new MethodCallDiagramElementManager();
    private DiagramVfsResolver<PsiElement> myVfsResolver = new MethodCallDiagramVfsResolver();
 //   private DiagramExtras<PsiMethod> myExtras = new MethodCallDiagramExtras();
 //   private DiagramColorManager myColorManager = new MethodCallDiagramColorManager();


    @Override
    public @NotNull String getID() {
        return ID;
    }

    @Override
    public @NotNull @NlsContexts.Label String getPresentableName() {
        return "Method Call Diagram";
    }

    @Override
    public @NotNull DiagramDataModel<PsiElement> createDataModel(@NotNull Project project, @Nullable PsiElement psiElement, @Nullable VirtualFile virtualFile, @NotNull DiagramPresentationModel diagramPresentationModel) {
        return new MethodCallDiagramDataModel(project, psiElement);
    }

    @Override
    public @NotNull DiagramElementManager<PsiElement> getElementManager() {
        return myElementManager;
    }

    @Override
    public @NotNull DiagramVfsResolver<PsiElement> getVfsResolver() {
        return myVfsResolver;
    }


    public static MethodCallDiagramProvider getInstance() {
        final DiagramProvider<PsiElement> provider = DiagramProvider.findByID(ID);
        return (MethodCallDiagramProvider)provider;
    }
}