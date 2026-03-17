package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.ArrayRow;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Barrier extends HelperWidget {
    public int ColorUtils = 0;
    public boolean IsEnabledMessage = true;
    public int FlutterError = 0;
    boolean IsEnabledMessageCompanion = false;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean FlutterError() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.HelperWidget, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void ColorUtilsCompanion(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.ColorUtilsCompanion(constraintWidget, map);
        Barrier barrier = (Barrier) constraintWidget;
        this.ColorUtils = barrier.ColorUtils;
        this.IsEnabledMessage = barrier.IsEnabledMessage;
        this.FlutterError = barrier.FlutterError;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public String toString() {
        StringBuilder sb = new StringBuilder("[Barrier] ");
        sb.append(this.ICustomTabsCallback_Parcel);
        sb.append(" {");
        String string = sb.toString();
        for (int i = 0; i < this.MediaDescriptionCompat; i++) {
            ConstraintWidget constraintWidget = this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i];
            if (i > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(", ");
                string = sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(constraintWidget.ICustomTabsCallback_Parcel);
            string = sb3.toString();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(string);
        sb4.append("}");
        return sb4.toString();
    }

    protected final void IsEnabledMessageCompanion() {
        for (int i = 0; i < this.MediaDescriptionCompat; i++) {
            ConstraintWidget constraintWidget = this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i];
            int i2 = this.ColorUtils;
            if (i2 == 0 || i2 == 1) {
                constraintWidget.FlutterError(0, true);
            } else if (i2 == 2 || i2 == 3) {
                constraintWidget.FlutterError(1, true);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void ColorUtils(LinearSystem linearSystem, boolean z) {
        boolean z2;
        int i;
        int i2;
        int i3;
        this.ITrustedWebActivityServiceDefault[0] = this.ITrustedWebActivityCallbackStubProxy;
        this.ITrustedWebActivityServiceDefault[2] = this.MediaBrowserCompatMediaBrowserImpl;
        this.ITrustedWebActivityServiceDefault[1] = this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
        this.ITrustedWebActivityServiceDefault[3] = this.ArtificialStackFrames;
        for (int i4 = 0; i4 < this.ITrustedWebActivityServiceDefault.length; i4++) {
            this.ITrustedWebActivityServiceDefault[i4].Messages_gKt = linearSystem.IsEnabledMessageCompanion(this.ITrustedWebActivityServiceDefault[i4]);
        }
        int i5 = this.ColorUtils;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor = this.ITrustedWebActivityServiceDefault[this.ColorUtils];
        if (!this.IsEnabledMessageCompanion) {
            IsEnabledMessage();
        }
        if (this.IsEnabledMessageCompanion) {
            this.IsEnabledMessageCompanion = false;
            int i6 = this.ColorUtils;
            if (i6 == 0 || i6 == 1) {
                linearSystem.IsEnabledMessageCompanion(this.ITrustedWebActivityCallbackStubProxy.Messages_gKt, this.MediaBrowserCompatMediaBrowserImplApi26);
                linearSystem.IsEnabledMessageCompanion(this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.Messages_gKt, this.MediaBrowserCompatMediaBrowserImplApi26);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    linearSystem.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImpl.Messages_gKt, this.MediaBrowserCompatMediaBrowserImplBase1);
                    linearSystem.IsEnabledMessageCompanion(this.ArtificialStackFrames.Messages_gKt, this.MediaBrowserCompatMediaBrowserImplBase1);
                    return;
                }
                return;
            }
        }
        for (int i7 = 0; i7 < this.MediaDescriptionCompat; i7++) {
            ConstraintWidget constraintWidget = this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i7];
            if ((this.IsEnabledMessage || constraintWidget.FlutterError()) && ((((i2 = this.ColorUtils) == 0 || i2 == 1) && constraintWidget.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi != null && constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi != null) || (((i3 = this.ColorUtils) == 2 || i3 == 3) && constraintWidget.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi != null && constraintWidget.ArtificialStackFrames.WakelockPlusApi != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = this.ITrustedWebActivityCallbackStubProxy.FlutterError() || this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.FlutterError();
        boolean z4 = this.MediaBrowserCompatMediaBrowserImpl.FlutterError() || this.ArtificialStackFrames.FlutterError();
        int i8 = (z2 || !(((i = this.ColorUtils) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        for (int i9 = 0; i9 < this.MediaDescriptionCompat; i9++) {
            ConstraintWidget constraintWidget2 = this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i9];
            if (this.IsEnabledMessage || constraintWidget2.FlutterError()) {
                SolverVariable solverVariableIsEnabledMessageCompanion = linearSystem.IsEnabledMessageCompanion(constraintWidget2.ITrustedWebActivityServiceDefault[this.ColorUtils]);
                constraintWidget2.ITrustedWebActivityServiceDefault[this.ColorUtils].Messages_gKt = solverVariableIsEnabledMessageCompanion;
                int i10 = (constraintWidget2.ITrustedWebActivityServiceDefault[this.ColorUtils].WakelockPlusApi == null || constraintWidget2.ITrustedWebActivityServiceDefault[this.ColorUtils].WakelockPlusApi.WakelockPlusApiCompanion != this) ? 0 : constraintWidget2.ITrustedWebActivityServiceDefault[this.ColorUtils].IsEnabledMessageCompanion;
                int i11 = this.ColorUtils;
                if (i11 == 0 || i11 == 2) {
                    SolverVariable solverVariable = constraintAnchor.Messages_gKt;
                    int i12 = this.FlutterError - i10;
                    ArrayRow arrayRowFlutterError = linearSystem.FlutterError();
                    SolverVariable solverVariableColorUtilsCompanion = linearSystem.ColorUtilsCompanion();
                    solverVariableColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
                    arrayRowFlutterError.IsEnabledMessageCompanion(solverVariable, solverVariableIsEnabledMessageCompanion, solverVariableColorUtilsCompanion, i12);
                    linearSystem.ColorUtilsCompanion(arrayRowFlutterError);
                } else {
                    SolverVariable solverVariable2 = constraintAnchor.Messages_gKt;
                    int i13 = this.FlutterError + i10;
                    ArrayRow arrayRowFlutterError2 = linearSystem.FlutterError();
                    SolverVariable solverVariableColorUtilsCompanion2 = linearSystem.ColorUtilsCompanion();
                    solverVariableColorUtilsCompanion2.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
                    arrayRowFlutterError2.ColorUtils(solverVariable2, solverVariableIsEnabledMessageCompanion, solverVariableColorUtilsCompanion2, i13);
                    linearSystem.ColorUtilsCompanion(arrayRowFlutterError2);
                }
                linearSystem.IsEnabledMessageCompanion(constraintAnchor.Messages_gKt, solverVariableIsEnabledMessageCompanion, this.FlutterError + i10, i8);
            }
        }
        int i14 = this.ColorUtils;
        if (i14 == 0) {
            linearSystem.IsEnabledMessageCompanion(this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.Messages_gKt, this.ITrustedWebActivityCallbackStubProxy.Messages_gKt, 0, 8);
            linearSystem.IsEnabledMessageCompanion(this.ITrustedWebActivityCallbackStubProxy.Messages_gKt, this.MediaBrowserCompatCallbackHandler.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.Messages_gKt, 0, 4);
            linearSystem.IsEnabledMessageCompanion(this.ITrustedWebActivityCallbackStubProxy.Messages_gKt, this.MediaBrowserCompatCallbackHandler.ITrustedWebActivityCallbackStubProxy.Messages_gKt, 0, 0);
            return;
        }
        if (i14 == 1) {
            linearSystem.IsEnabledMessageCompanion(this.ITrustedWebActivityCallbackStubProxy.Messages_gKt, this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.Messages_gKt, 0, 8);
            linearSystem.IsEnabledMessageCompanion(this.ITrustedWebActivityCallbackStubProxy.Messages_gKt, this.MediaBrowserCompatCallbackHandler.ITrustedWebActivityCallbackStubProxy.Messages_gKt, 0, 4);
            linearSystem.IsEnabledMessageCompanion(this.ITrustedWebActivityCallbackStubProxy.Messages_gKt, this.MediaBrowserCompatCallbackHandler.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.Messages_gKt, 0, 0);
        } else if (i14 == 2) {
            linearSystem.IsEnabledMessageCompanion(this.ArtificialStackFrames.Messages_gKt, this.MediaBrowserCompatMediaBrowserImpl.Messages_gKt, 0, 8);
            linearSystem.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImpl.Messages_gKt, this.MediaBrowserCompatCallbackHandler.ArtificialStackFrames.Messages_gKt, 0, 4);
            linearSystem.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImpl.Messages_gKt, this.MediaBrowserCompatCallbackHandler.MediaBrowserCompatMediaBrowserImpl.Messages_gKt, 0, 0);
        } else if (i14 == 3) {
            linearSystem.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImpl.Messages_gKt, this.ArtificialStackFrames.Messages_gKt, 0, 8);
            linearSystem.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImpl.Messages_gKt, this.MediaBrowserCompatCallbackHandler.MediaBrowserCompatMediaBrowserImpl.Messages_gKt, 0, 4);
            linearSystem.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImpl.Messages_gKt, this.MediaBrowserCompatCallbackHandler.ArtificialStackFrames.Messages_gKt, 0, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessage() {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.Barrier.IsEnabledMessage():boolean");
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }
}
