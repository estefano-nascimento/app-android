package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class RunGroup {
    public static int ColorUtilsCompanion;
    WidgetRun ColorUtils;
    int FlutterError;
    int IsEnabledMessageCompanion;
    WidgetRun WakelockPlusApiCompanion;
    public int WakelockPlusApi = 0;
    public boolean IsEnabledMessage = false;
    ArrayList<WidgetRun> ToggleMessageCompanion = new ArrayList<>();

    public RunGroup(WidgetRun widgetRun, int i) {
        this.ColorUtils = null;
        this.WakelockPlusApiCompanion = null;
        int i2 = ColorUtilsCompanion;
        this.FlutterError = i2;
        ColorUtilsCompanion = i2 + 1;
        this.ColorUtils = widgetRun;
        this.WakelockPlusApiCompanion = widgetRun;
        this.IsEnabledMessageCompanion = i;
    }

    private long ColorUtils(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.ToggleMessageCompanion;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.IsEnabledMessageCompanion.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = dependencyNode.IsEnabledMessageCompanion.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.ToggleMessageCompanion != widgetRun) {
                    jMax = Math.max(jMax, ColorUtils(dependencyNode2, ((long) dependencyNode2.IsEnabledMessage) + j));
                }
            }
        }
        if (dependencyNode != widgetRun.WakelockPlusApiCompanioncodec2) {
            return jMax;
        }
        long jIsEnabledMessageCompanion = j + widgetRun.IsEnabledMessageCompanion();
        return Math.max(Math.max(jMax, ColorUtils(widgetRun.IsEnabledMessage, jIsEnabledMessageCompanion)), jIsEnabledMessageCompanion - ((long) widgetRun.IsEnabledMessage.IsEnabledMessage));
    }

    private long FlutterError(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.ToggleMessageCompanion;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.IsEnabledMessageCompanion.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = dependencyNode.IsEnabledMessageCompanion.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.ToggleMessageCompanion != widgetRun) {
                    jMin = Math.min(jMin, FlutterError(dependencyNode2, ((long) dependencyNode2.IsEnabledMessage) + j));
                }
            }
        }
        if (dependencyNode != widgetRun.IsEnabledMessage) {
            return jMin;
        }
        long jIsEnabledMessageCompanion = j - widgetRun.IsEnabledMessageCompanion();
        return Math.min(Math.min(jMin, FlutterError(widgetRun.WakelockPlusApiCompanioncodec2, jIsEnabledMessageCompanion)), jIsEnabledMessageCompanion - ((long) widgetRun.WakelockPlusApiCompanioncodec2.IsEnabledMessage));
    }

    public final long ColorUtils(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        long jIsEnabledMessageCompanion;
        int i2;
        float f;
        WidgetRun widgetRun = this.ColorUtils;
        if (widgetRun instanceof ChainRun) {
            if (((ChainRun) widgetRun).ToggleMessage != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(widgetRun instanceof HorizontalWidgetRun)) {
                return 0L;
            }
        } else if (!(widgetRun instanceof VerticalWidgetRun)) {
            return 0L;
        }
        DependencyNode dependencyNode = i == 0 ? constraintWidgetContainer.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2 : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2;
        DependencyNode dependencyNode2 = i == 0 ? constraintWidgetContainer.ToggleMessageCompanion.IsEnabledMessage : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage;
        boolean zContains = this.ColorUtils.WakelockPlusApiCompanioncodec2.WakelockPlusApi.contains(dependencyNode);
        boolean zContains2 = this.ColorUtils.IsEnabledMessage.WakelockPlusApi.contains(dependencyNode2);
        long jIsEnabledMessageCompanion2 = this.ColorUtils.IsEnabledMessageCompanion();
        if (zContains && zContains2) {
            long jColorUtils = ColorUtils(this.ColorUtils.WakelockPlusApiCompanioncodec2, 0L);
            long jFlutterError = FlutterError(this.ColorUtils.IsEnabledMessage, 0L);
            long j = jColorUtils - jIsEnabledMessageCompanion2;
            if (j >= (-this.ColorUtils.IsEnabledMessage.IsEnabledMessage)) {
                j += (long) this.ColorUtils.IsEnabledMessage.IsEnabledMessage;
            }
            long j2 = ((-jFlutterError) - jIsEnabledMessageCompanion2) - ((long) this.ColorUtils.WakelockPlusApiCompanioncodec2.IsEnabledMessage);
            if (j2 >= this.ColorUtils.WakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                j2 -= (long) this.ColorUtils.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
            }
            ConstraintWidget constraintWidget = this.ColorUtils.WakelockPlusApiCodec;
            if (i == 0) {
                f = constraintWidget.IPostMessageServiceDefault;
            } else {
                f = i == 1 ? constraintWidget.MediaBrowserCompatMediaBrowserImplApi21 : -1.0f;
            }
            float f2 = f > 0.0f ? (long) ((j2 / f) + (j / (1.0f - f))) : 0L;
            jIsEnabledMessageCompanion = ((long) this.ColorUtils.WakelockPlusApiCompanioncodec2.IsEnabledMessage) + ((long) ((f2 * f) + 0.5f)) + jIsEnabledMessageCompanion2 + ((long) ((f2 * (1.0f - f)) + 0.5f));
            i2 = this.ColorUtils.IsEnabledMessage.IsEnabledMessage;
        } else {
            if (zContains) {
                return Math.max(ColorUtils(this.ColorUtils.WakelockPlusApiCompanioncodec2, this.ColorUtils.WakelockPlusApiCompanioncodec2.IsEnabledMessage), ((long) this.ColorUtils.WakelockPlusApiCompanioncodec2.IsEnabledMessage) + jIsEnabledMessageCompanion2);
            }
            if (zContains2) {
                return Math.max(-FlutterError(this.ColorUtils.IsEnabledMessage, this.ColorUtils.IsEnabledMessage.IsEnabledMessage), ((long) (-this.ColorUtils.IsEnabledMessage.IsEnabledMessage)) + jIsEnabledMessageCompanion2);
            }
            jIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion() + ((long) this.ColorUtils.WakelockPlusApiCompanioncodec2.IsEnabledMessage);
            i2 = this.ColorUtils.IsEnabledMessage.IsEnabledMessage;
        }
        return jIsEnabledMessageCompanion - ((long) i2);
    }
}
