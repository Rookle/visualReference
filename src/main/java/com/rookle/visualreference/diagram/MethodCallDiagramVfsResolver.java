package com.rookle.visualreference.diagram;

import com.intellij.diagram.DiagramVfsResolver;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.LocalFileSystem;
import com.intellij.psi.JavaPsiFacade;
import com.intellij.psi.PsiClass;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiMethod;
import com.intellij.psi.search.GlobalSearchScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 方法调用图的VFS解析器实现
 * 用于将方法节点与文件系统中的元素进行映射
 */
public class MethodCallDiagramVfsResolver implements DiagramVfsResolver<PsiElement> {


    @Override
    public @Nullable String getQualifiedName(@Nullable PsiElement psiElement) {
        if (psiElement instanceof PsiMethod) {
            PsiMethod method = (PsiMethod) psiElement;
            PsiClass containingClass = method.getContainingClass();
            if (containingClass != null) {
                return containingClass.getQualifiedName() + "#" + method.getName();
            }
        }
        return null;
    }

    @Override
    public @Nullable PsiElement resolveElementByFQN(@NotNull String fqn, @NotNull Project project) {
        if (fqn.contains("#")) {
            // 处理方法的FQN，格式为: com.example.ClassName#methodName
            String[] parts = fqn.split("#", 2);
            String className = parts[0];
            String methodName = parts[1];

            // 使用JavaPsiFacade查找类
            JavaPsiFacade psiFacade = JavaPsiFacade.getInstance(project);
            PsiClass psiClass = psiFacade.findClass(className, GlobalSearchScope.projectScope(project));

            if (psiClass != null) {
                // 在类中查找方法
                for (PsiMethod method : psiClass.getMethods()) {
                    if (methodName.equals(method.getName())) {
                        return method;
                    }
                }
            }
        } else {
            // 处理类的FQN
            JavaPsiFacade psiFacade = JavaPsiFacade.getInstance(project);
            return psiFacade.findClass(fqn, GlobalSearchScope.projectScope(project));
        }

        return null;
    }
}
