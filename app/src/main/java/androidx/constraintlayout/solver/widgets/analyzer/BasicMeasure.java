package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BasicMeasure {
    public ConstraintWidgetContainer IsEnabledMessage;
    public final ArrayList<ConstraintWidget> IsEnabledMessageCompanion = new ArrayList<>();
    private Measure FlutterError = new Measure();

    /* JADX INFO: loaded from: classes2.dex */
    public static class Measure {
        public static int FlutterError = 1;
        public static int IsEnabledMessage = 0;
        public static int IsEnabledMessageCompanion = 2;
        public int ArtificialStackFrames;
        public ConstraintWidget.DimensionBehaviour ColorUtils;
        public int ColorUtilsCompanion;
        public int Messages_gKt;
        public boolean ToggleMessage;
        public boolean ToggleMessageCompanion;
        public int WakelockPlusApi;
        public int WakelockPlusApiCompanion;
        public ConstraintWidget.DimensionBehaviour WakelockPlusApiCompanionExternalSyntheticLambda1;
        public int WakelockPlusApiCompanioncodec2;
    }

    public interface Measurer {
        void ColorUtils();

        void FlutterError(ConstraintWidget constraintWidget, Measure measure);
    }

    public final void ColorUtils(ConstraintWidgetContainer constraintWidgetContainer) {
        this.IsEnabledMessageCompanion.clear();
        int size = constraintWidgetContainer.RatingCompat.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = constraintWidgetContainer.RatingCompat.get(i);
            if (constraintWidget.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                this.IsEnabledMessageCompanion.add(constraintWidget);
            }
        }
        constraintWidgetContainer.ColorUtils.ColorUtils = true;
    }

    public BasicMeasure(ConstraintWidgetContainer constraintWidgetContainer) {
        this.IsEnabledMessage = constraintWidgetContainer;
    }

    public final void IsEnabledMessage(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2) {
        int iV_ = constraintWidgetContainer.v_();
        int iWakelockPlusApiCompanion = constraintWidgetContainer.WakelockPlusApiCompanion();
        constraintWidgetContainer.Messages_gKt(0);
        constraintWidgetContainer.ToggleMessageCompanion(0);
        constraintWidgetContainer.WakelockPlusApi(i);
        constraintWidgetContainer.ColorUtilsCompanion(i2);
        constraintWidgetContainer.Messages_gKt(iV_);
        constraintWidgetContainer.ToggleMessageCompanion(iWakelockPlusApiCompanion);
        this.IsEnabledMessage.ICustomTabsServiceDefault();
    }

    public final boolean ColorUtilsCompanion(Measurer measurer, ConstraintWidget constraintWidget, int i) {
        this.FlutterError.ColorUtils = constraintWidget.ITrustedWebActivityService[0];
        this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintWidget.ITrustedWebActivityService[1];
        this.FlutterError.ColorUtilsCompanion = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217;
        this.FlutterError.WakelockPlusApiCompanioncodec2 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback;
        this.FlutterError.ToggleMessageCompanion = false;
        this.FlutterError.WakelockPlusApiCompanion = i;
        boolean z = this.FlutterError.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z2 = this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z3 = z && constraintWidget.ICustomTabsCallbackStub > 0.0f;
        boolean z4 = z2 && constraintWidget.ICustomTabsCallbackStub > 0.0f;
        if (z3 && constraintWidget.MediaBrowserCompatItemCallback[0] == 4) {
            this.FlutterError.ColorUtils = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z4 && constraintWidget.MediaBrowserCompatItemCallback[1] == 4) {
            this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        measurer.FlutterError(constraintWidget, this.FlutterError);
        constraintWidget.WakelockPlusApi(this.FlutterError.ArtificialStackFrames);
        constraintWidget.ColorUtilsCompanion(this.FlutterError.WakelockPlusApi);
        constraintWidget.WakelockPlusApi = this.FlutterError.ToggleMessage;
        int i2 = this.FlutterError.Messages_gKt;
        constraintWidget.WakelockPlusApiCodec = i2;
        constraintWidget.WakelockPlusApi = i2 > 0;
        this.FlutterError.WakelockPlusApiCompanion = Measure.IsEnabledMessage;
        return this.FlutterError.ToggleMessageCompanion;
    }
}
