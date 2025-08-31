package com.rookle.visualreference.diagram;

import com.intellij.diagram.DiagramRelationshipInfo;
import com.intellij.diagram.DiagramRelationshipInfoAdapter;

import java.awt.*;

public interface MethodCallDiagramRelationships {
    DiagramRelationshipInfo STRONG = new DiagramRelationshipInfoAdapter("STRONG") {
        @Override
        public Shape getStartArrow() {
            return STANDARD;
        }
    };
}
