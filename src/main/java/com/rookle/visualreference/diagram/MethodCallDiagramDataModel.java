package com.rookle.visualreference.diagram;

import com.intellij.diagram.DiagramDataModel;
import com.intellij.diagram.DiagramNode;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.util.ModificationTracker;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiManager;
import com.intellij.psi.PsiMethod;
import com.intellij.psi.PsiReference;
import com.intellij.psi.search.GlobalSearchScope;
import com.intellij.psi.search.searches.ReferencesSearch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class MethodCallDiagramDataModel extends DiagramDataModel<PsiElement> {
    MethodNode methodNode;
    Project project;
    private List<MethodNode> myNodes = new ArrayList<>();
    private List<MethodEdge> myEdges = new ArrayList<>();


    public MethodCallDiagramDataModel(Project project, PsiElement psiMethod) {
        super(project, MethodCallDiagramProvider.getInstance());
        this.project = project;
        this.methodNode = new MethodNode(psiMethod);
        Set<PsiMethod> processedMethods = new HashSet<>();
        buildReferenceTree(project, methodNode,processedMethods);
    }


    @Override
    public @NotNull ModificationTracker getModificationTracker() {
        return PsiManager.getInstance(project).getModificationTracker();
    }

    @Override
    public @NotNull Collection<MethodNode> getNodes() {
        return myNodes;
    }

    @Override
    public @NotNull String getNodeName(@NotNull DiagramNode<PsiElement> diagramNode) {
        return methodNode.getMethodQualifiedName();
    }

    @Override
    public @Nullable DiagramNode<PsiElement> addElement(@Nullable PsiElement psiElement) {
        return null;
    }

    @Override
    public @NotNull Collection<MethodEdge> getEdges() {
        return myEdges;
    }

    @Override
    public void refreshDataModel() {
        super.refreshDataModel();
    }


    @Override
    public void dispose() {

    }


    private void buildReferenceTree(Project project, MethodNode methodNode, Set<PsiMethod> processedMethods) {
        myNodes.add(methodNode);
        PsiMethod targetMethod = methodNode.getPsiMethod();
        // 避免循环引用和重复处理
        if (processedMethods.contains(targetMethod)) {
            return;
        }

        processedMethods.add(targetMethod);


        ApplicationManager.getApplication().runReadAction(() -> {
            try {
                // 查找所有引用目标方法的地方
                Collection<PsiReference> references = ReferencesSearch.search(
                        targetMethod,
                        GlobalSearchScope.projectScope(project)
                ).findAll();

                Set<PsiMethod> callerMethods = new HashSet<>();

                // 确定每个引用是否是方法调用
                for (PsiReference reference : references) {
                    PsiElement element = reference.getElement();
                    PsiMethod callerMethod = getContainingMethod(element);
                    if (callerMethod != null && !callerMethod.equals(targetMethod)) {
                        callerMethods.add(callerMethod);
                    }
                }

                // 为每个调用者创建节点
                for (PsiMethod callerMethod : callerMethods) {
                    MethodNode callerNode = new MethodNode(callerMethod);
                    MethodEdge methodEdge = new MethodEdge(methodNode, callerNode, MethodCallDiagramRelationships.STRONG);
                    myEdges.add(methodEdge);
                    // 递归查找上层调用者
                    buildReferenceTree(project, callerNode, processedMethods);
                }

            } catch (Exception ex) {
                System.err.println("Error finding callers for method: " + targetMethod.getName());
                ex.printStackTrace();
            }
        });
    }

    private static PsiMethod getContainingMethod(PsiElement element) {
        while (element != null) {
            if (element instanceof PsiMethod) {
                return (PsiMethod) element;
            }
            element = element.getParent();
        }
        return null;
    }
}
