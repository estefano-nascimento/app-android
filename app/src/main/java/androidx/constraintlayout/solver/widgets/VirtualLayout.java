package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;

/* JADX INFO: loaded from: classes2.dex */
public class VirtualLayout extends HelperWidget {
    public int RatingCompatStyle = 0;
    public int RatingCompatApi19Impl = 0;
    public int RatingCompat1 = 0;
    public int MediaMetadataCompatBuilder = 0;
    public int RatingCompat = 0;
    public int RatingCompatStarStyle = 0;
    public int IMediaControllerCallbackStubProxy = 0;
    public int IMediaControllerCallbackStub = 0;
    public boolean MediaDescriptionCompatApi21Impl = false;
    public int MediaMetadataCompat = 0;
    public int MediaMetadataCompat1 = 0;
    protected BasicMeasure.Measure MediaDescriptionCompatBuilder = new BasicMeasure.Measure();
    BasicMeasure.Measurer MediaDescriptionCompatApi23Impl = null;

    public void IsEnabledMessage(int i, int i2, int i3, int i4) {
    }

    @Override // androidx.constraintlayout.solver.widgets.HelperWidget, androidx.constraintlayout.solver.widgets.Helper
    public final void ToggleMessage() {
        IsEnabledMessage();
    }

    public final void IsEnabledMessage() {
        for (int i = 0; i < this.MediaDescriptionCompat; i++) {
            ConstraintWidget constraintWidget = this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i];
            if (constraintWidget != null) {
                constraintWidget.ITrustedWebActivityCallbackDefault = true;
            }
        }
    }

    protected final boolean IsEnabledMessageCompanion() {
        BasicMeasure.Measurer measurerIsEnabledMessageCompanion = this.MediaBrowserCompatCallbackHandler != null ? ((ConstraintWidgetContainer) this.MediaBrowserCompatCallbackHandler).IsEnabledMessageCompanion() : null;
        if (measurerIsEnabledMessageCompanion == null) {
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= this.MediaDescriptionCompat) {
                return true;
            }
            ConstraintWidget constraintWidget = this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i];
            if (constraintWidget != null && !(constraintWidget instanceof Guideline)) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget.ITrustedWebActivityService[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget.ITrustedWebActivityService[1];
                if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.INotificationSideChannel == 1 || dimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.ITrustedWebActivityServiceStubProxy == 1) {
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    this.MediaDescriptionCompatBuilder.ColorUtils = dimensionBehaviour;
                    this.MediaDescriptionCompatBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1 = dimensionBehaviour2;
                    this.MediaDescriptionCompatBuilder.ColorUtilsCompanion = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217;
                    this.MediaDescriptionCompatBuilder.WakelockPlusApiCompanioncodec2 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback;
                    measurerIsEnabledMessageCompanion.FlutterError(constraintWidget, this.MediaDescriptionCompatBuilder);
                    constraintWidget.WakelockPlusApi(this.MediaDescriptionCompatBuilder.ArtificialStackFrames);
                    constraintWidget.ColorUtilsCompanion(this.MediaDescriptionCompatBuilder.WakelockPlusApi);
                    int i2 = this.MediaDescriptionCompatBuilder.Messages_gKt;
                    constraintWidget.WakelockPlusApiCodec = i2;
                    constraintWidget.WakelockPlusApi = i2 > 0;
                }
            }
            i++;
        }
    }

    protected final void IsEnabledMessageCompanion(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        while (this.MediaDescriptionCompatApi23Impl == null && this.MediaBrowserCompatCallbackHandler != null) {
            this.MediaDescriptionCompatApi23Impl = ((ConstraintWidgetContainer) this.MediaBrowserCompatCallbackHandler).IsEnabledMessageCompanion();
        }
        this.MediaDescriptionCompatBuilder.ColorUtils = dimensionBehaviour;
        this.MediaDescriptionCompatBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1 = dimensionBehaviour2;
        this.MediaDescriptionCompatBuilder.ColorUtilsCompanion = i;
        this.MediaDescriptionCompatBuilder.WakelockPlusApiCompanioncodec2 = i2;
        this.MediaDescriptionCompatApi23Impl.FlutterError(constraintWidget, this.MediaDescriptionCompatBuilder);
        constraintWidget.WakelockPlusApi(this.MediaDescriptionCompatBuilder.ArtificialStackFrames);
        constraintWidget.ColorUtilsCompanion(this.MediaDescriptionCompatBuilder.WakelockPlusApi);
        constraintWidget.WakelockPlusApi = this.MediaDescriptionCompatBuilder.ToggleMessage;
        int i3 = this.MediaDescriptionCompatBuilder.Messages_gKt;
        constraintWidget.WakelockPlusApiCodec = i3;
        constraintWidget.WakelockPlusApi = i3 > 0;
    }
}
