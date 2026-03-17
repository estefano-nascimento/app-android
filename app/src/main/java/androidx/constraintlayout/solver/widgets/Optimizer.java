package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes2.dex */
public class Optimizer {
    static boolean[] FlutterError = new boolean[3];

    public static final boolean IsEnabledMessageCompanion(int i, int i2) {
        return (i & i2) == i2;
    }

    static void IsEnabledMessageCompanion(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ConstraintWidget constraintWidget) {
        constraintWidget.IEngagementSignalsCallbackStub = -1;
        constraintWidget.MediaBrowserCompatMediaBrowserImplApi216 = -1;
        if (constraintWidgetContainer.ITrustedWebActivityService[0] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i = constraintWidget.ITrustedWebActivityCallbackStubProxy.IsEnabledMessageCompanion;
            int i2 = (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi217) - constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.IsEnabledMessageCompanion;
            constraintWidget.ITrustedWebActivityCallbackStubProxy.Messages_gKt = linearSystem.IsEnabledMessageCompanion(constraintWidget.ITrustedWebActivityCallbackStubProxy);
            constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.Messages_gKt = linearSystem.IsEnabledMessageCompanion(constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
            linearSystem.IsEnabledMessageCompanion(constraintWidget.ITrustedWebActivityCallbackStubProxy.Messages_gKt, i);
            linearSystem.IsEnabledMessageCompanion(constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.Messages_gKt, i2);
            constraintWidget.IEngagementSignalsCallbackStub = 2;
            constraintWidget.IsEnabledMessage(i, i2);
        }
        if (constraintWidgetContainer.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || constraintWidget.ITrustedWebActivityService[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i3 = constraintWidget.MediaBrowserCompatMediaBrowserImpl.IsEnabledMessageCompanion;
        int i4 = (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidgetContainer.IEngagementSignalsCallback : 0) - constraintWidget.ArtificialStackFrames.IsEnabledMessageCompanion;
        constraintWidget.MediaBrowserCompatMediaBrowserImpl.Messages_gKt = linearSystem.IsEnabledMessageCompanion(constraintWidget.MediaBrowserCompatMediaBrowserImpl);
        constraintWidget.ArtificialStackFrames.Messages_gKt = linearSystem.IsEnabledMessageCompanion(constraintWidget.ArtificialStackFrames);
        linearSystem.IsEnabledMessageCompanion(constraintWidget.MediaBrowserCompatMediaBrowserImpl.Messages_gKt, i3);
        linearSystem.IsEnabledMessageCompanion(constraintWidget.ArtificialStackFrames.Messages_gKt, i4);
        if (constraintWidget.WakelockPlusApiCodec > 0 || constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
            constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt = linearSystem.IsEnabledMessageCompanion(constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda1);
            linearSystem.IsEnabledMessageCompanion(constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt, constraintWidget.WakelockPlusApiCodec + i3);
        }
        constraintWidget.MediaBrowserCompatMediaBrowserImplApi216 = 2;
        constraintWidget.IsEnabledMessageCompanion(i3, i4);
    }
}
