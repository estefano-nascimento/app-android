package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class DimensionDependency extends DependencyNode {
    public int WakelockPlusApiCompanioncodec2;

    public DimensionDependency(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof HorizontalWidgetRun) {
            this.ToggleMessage = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.ToggleMessage = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.DependencyNode
    public final void ColorUtils(int i) {
        if (this.Messages_gKt) {
            return;
        }
        this.Messages_gKt = true;
        this.ArtificialStackFrames = i;
        Iterator<Dependency> it = this.IsEnabledMessageCompanion.iterator();
        while (it.hasNext()) {
            it.next().ToggleMessage();
        }
    }
}
