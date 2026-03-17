package androidx.constraintlayout.solver.widgets.analyzer;

import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DependencyNode implements Dependency {
    public int ArtificialStackFrames;
    int IsEnabledMessage;
    WidgetRun ToggleMessageCompanion;
    public Dependency WakelockPlusApiCodec = null;
    public boolean ColorUtilsCompanion = false;
    public boolean WakelockPlusApiCompanion = false;
    Type ToggleMessage = Type.UNKNOWN;
    int ColorUtils = 1;
    DimensionDependency FlutterError = null;
    public boolean Messages_gKt = false;
    List<Dependency> IsEnabledMessageCompanion = new ArrayList();
    List<DependencyNode> WakelockPlusApi = new ArrayList();

    enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.ToggleMessageCompanion = widgetRun;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ToggleMessageCompanion.WakelockPlusApiCodec.ICustomTabsCallback_Parcel);
        sb.append(Global.COLON);
        sb.append(this.ToggleMessage);
        sb.append("(");
        sb.append(this.Messages_gKt ? Integer.valueOf(this.ArtificialStackFrames) : "unresolved");
        sb.append(") <t=");
        sb.append(this.WakelockPlusApi.size());
        sb.append(":d=");
        sb.append(this.IsEnabledMessageCompanion.size());
        sb.append(">");
        return sb.toString();
    }

    public void ColorUtils(int i) {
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

    @Override // androidx.constraintlayout.solver.widgets.analyzer.Dependency
    public final void ToggleMessage() {
        Iterator<DependencyNode> it = this.WakelockPlusApi.iterator();
        while (it.hasNext()) {
            if (!it.next().Messages_gKt) {
                return;
            }
        }
        this.WakelockPlusApiCompanion = true;
        Dependency dependency = this.WakelockPlusApiCodec;
        if (dependency != null) {
            dependency.ToggleMessage();
        }
        if (this.ColorUtilsCompanion) {
            this.ToggleMessageCompanion.ToggleMessage();
            return;
        }
        DependencyNode dependencyNode = null;
        int i = 0;
        for (DependencyNode dependencyNode2 : this.WakelockPlusApi) {
            if (!(dependencyNode2 instanceof DimensionDependency)) {
                i++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i == 1 && dependencyNode.Messages_gKt) {
            DimensionDependency dimensionDependency = this.FlutterError;
            if (dimensionDependency != null) {
                if (!dimensionDependency.Messages_gKt) {
                    return;
                } else {
                    this.IsEnabledMessage = this.ColorUtils * this.FlutterError.ArtificialStackFrames;
                }
            }
            ColorUtils(dependencyNode.ArtificialStackFrames + this.IsEnabledMessage);
        }
        Dependency dependency2 = this.WakelockPlusApiCodec;
        if (dependency2 != null) {
            dependency2.ToggleMessage();
        }
    }

    public final void IsEnabledMessage() {
        this.WakelockPlusApi.clear();
        this.IsEnabledMessageCompanion.clear();
        this.Messages_gKt = false;
        this.ArtificialStackFrames = 0;
        this.WakelockPlusApiCompanion = false;
        this.ColorUtilsCompanion = false;
    }
}
