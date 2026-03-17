package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends ConstraintWidget {
    public boolean MediaBrowserCompatMediaBrowserImplBase6;
    protected float MediaBrowserCompatMediaBrowserImplBase2 = -1.0f;
    protected int IsEnabledMessageCompanion = -1;
    protected int FlutterError = -1;
    public ConstraintAnchor ColorUtils = this.MediaBrowserCompatMediaBrowserImpl;
    public int IsEnabledMessage = 0;
    private int MediaBrowserCompatMediaBrowserServiceCallbackImpl = 0;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean FlutterError() {
        return true;
    }

    public Guideline() {
        this.WakelockPlusApiCompanioncodec2.clear();
        this.WakelockPlusApiCompanioncodec2.add(this.ColorUtils);
        int length = this.ITrustedWebActivityServiceDefault.length;
        for (int i = 0; i < length; i++) {
            this.ITrustedWebActivityServiceDefault[i] = this.ColorUtils;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void ColorUtilsCompanion(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.ColorUtilsCompanion(constraintWidget, map);
        Guideline guideline = (Guideline) constraintWidget;
        this.MediaBrowserCompatMediaBrowserImplBase2 = guideline.MediaBrowserCompatMediaBrowserImplBase2;
        this.IsEnabledMessageCompanion = guideline.IsEnabledMessageCompanion;
        this.FlutterError = guideline.FlutterError;
        WakelockPlusApiCompanioncodec2(guideline.IsEnabledMessage);
    }

    public final void WakelockPlusApiCompanioncodec2(int i) {
        if (this.IsEnabledMessage == i) {
            return;
        }
        this.IsEnabledMessage = i;
        this.WakelockPlusApiCompanioncodec2.clear();
        if (this.IsEnabledMessage == 1) {
            this.ColorUtils = this.ITrustedWebActivityCallbackStubProxy;
        } else {
            this.ColorUtils = this.MediaBrowserCompatMediaBrowserImpl;
        }
        this.WakelockPlusApiCompanioncodec2.add(this.ColorUtils);
        int length = this.ITrustedWebActivityServiceDefault.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.ITrustedWebActivityServiceDefault[i2] = this.ColorUtils;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.widgets.Guideline$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                IsEnabledMessageCompanion[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final ConstraintAnchor IsEnabledMessage(ConstraintAnchor.Type type) {
        switch (AnonymousClass1.IsEnabledMessageCompanion[type.ordinal()]) {
            case 1:
            case 2:
                if (this.IsEnabledMessage == 1) {
                    return this.ColorUtils;
                }
                break;
            case 3:
            case 4:
                if (this.IsEnabledMessage == 0) {
                    return this.ColorUtils;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(type.name());
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void ColorUtils(LinearSystem linearSystem, boolean z) {
        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) this.MediaBrowserCompatCallbackHandler;
        if (constraintWidgetContainer == null) {
            return;
        }
        ConstraintAnchor constraintAnchorIsEnabledMessage = constraintWidgetContainer.IsEnabledMessage(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorIsEnabledMessage2 = constraintWidgetContainer.IsEnabledMessage(ConstraintAnchor.Type.RIGHT);
        boolean z2 = true;
        boolean z3 = this.MediaBrowserCompatCallbackHandler != null && this.MediaBrowserCompatCallbackHandler.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (this.IsEnabledMessage == 0) {
            constraintAnchorIsEnabledMessage = constraintWidgetContainer.IsEnabledMessage(ConstraintAnchor.Type.TOP);
            constraintAnchorIsEnabledMessage2 = constraintWidgetContainer.IsEnabledMessage(ConstraintAnchor.Type.BOTTOM);
            if (this.MediaBrowserCompatCallbackHandler == null || this.MediaBrowserCompatCallbackHandler.ITrustedWebActivityService[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                z2 = false;
            }
        } else {
            z2 = z3;
        }
        if (this.MediaBrowserCompatMediaBrowserImplBase6 && this.ColorUtils.FlutterError) {
            SolverVariable solverVariableIsEnabledMessageCompanion = linearSystem.IsEnabledMessageCompanion(this.ColorUtils);
            ConstraintAnchor constraintAnchor = this.ColorUtils;
            linearSystem.IsEnabledMessageCompanion(solverVariableIsEnabledMessageCompanion, !constraintAnchor.FlutterError ? 0 : constraintAnchor.ColorUtils);
            if (this.IsEnabledMessageCompanion != -1) {
                if (z2) {
                    linearSystem.ColorUtils(linearSystem.IsEnabledMessageCompanion(constraintAnchorIsEnabledMessage2), solverVariableIsEnabledMessageCompanion, 0, 5);
                }
            } else if (this.FlutterError != -1 && z2) {
                SolverVariable solverVariableIsEnabledMessageCompanion2 = linearSystem.IsEnabledMessageCompanion(constraintAnchorIsEnabledMessage2);
                linearSystem.ColorUtils(solverVariableIsEnabledMessageCompanion, linearSystem.IsEnabledMessageCompanion(constraintAnchorIsEnabledMessage), 0, 5);
                linearSystem.ColorUtils(solverVariableIsEnabledMessageCompanion2, solverVariableIsEnabledMessageCompanion, 0, 5);
            }
            this.MediaBrowserCompatMediaBrowserImplBase6 = false;
            return;
        }
        if (this.IsEnabledMessageCompanion != -1) {
            SolverVariable solverVariableIsEnabledMessageCompanion3 = linearSystem.IsEnabledMessageCompanion(this.ColorUtils);
            linearSystem.IsEnabledMessageCompanion(solverVariableIsEnabledMessageCompanion3, linearSystem.IsEnabledMessageCompanion(constraintAnchorIsEnabledMessage), this.IsEnabledMessageCompanion, 8);
            if (z2) {
                linearSystem.ColorUtils(linearSystem.IsEnabledMessageCompanion(constraintAnchorIsEnabledMessage2), solverVariableIsEnabledMessageCompanion3, 0, 5);
                return;
            }
            return;
        }
        if (this.FlutterError == -1) {
            if (this.MediaBrowserCompatMediaBrowserImplBase2 != -1.0f) {
                linearSystem.ColorUtilsCompanion(LinearSystem.ColorUtils(linearSystem, linearSystem.IsEnabledMessageCompanion(this.ColorUtils), linearSystem.IsEnabledMessageCompanion(constraintAnchorIsEnabledMessage2), this.MediaBrowserCompatMediaBrowserImplBase2));
                return;
            }
            return;
        }
        SolverVariable solverVariableIsEnabledMessageCompanion4 = linearSystem.IsEnabledMessageCompanion(this.ColorUtils);
        SolverVariable solverVariableIsEnabledMessageCompanion5 = linearSystem.IsEnabledMessageCompanion(constraintAnchorIsEnabledMessage2);
        linearSystem.IsEnabledMessageCompanion(solverVariableIsEnabledMessageCompanion4, solverVariableIsEnabledMessageCompanion5, -this.FlutterError, 8);
        if (z2) {
            linearSystem.ColorUtils(solverVariableIsEnabledMessageCompanion4, linearSystem.IsEnabledMessageCompanion(constraintAnchorIsEnabledMessage), 0, 5);
            linearSystem.ColorUtils(solverVariableIsEnabledMessageCompanion5, solverVariableIsEnabledMessageCompanion4, 0, 5);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void ColorUtilsCompanion(boolean z) {
        if (this.MediaBrowserCompatCallbackHandler == null) {
            return;
        }
        int iIsEnabledMessage = LinearSystem.IsEnabledMessage(this.ColorUtils);
        if (this.IsEnabledMessage == 1) {
            WakelockPlusApiCompanion(iIsEnabledMessage);
            ToggleMessage(0);
            ConstraintWidget constraintWidget = this.MediaBrowserCompatCallbackHandler;
            ColorUtilsCompanion(constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback);
            WakelockPlusApi(0);
            return;
        }
        WakelockPlusApiCompanion(0);
        ToggleMessage(iIsEnabledMessage);
        ConstraintWidget constraintWidget2 = this.MediaBrowserCompatCallbackHandler;
        WakelockPlusApi(constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget2.MediaBrowserCompatMediaBrowserImplApi217);
        ColorUtilsCompanion(0);
    }

    public final void ColorUtilsCompanion(float f) {
        if (f > -1.0f) {
            this.MediaBrowserCompatMediaBrowserImplBase2 = f;
            this.IsEnabledMessageCompanion = -1;
            this.FlutterError = -1;
        }
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0(int i) {
        if (i >= 0) {
            this.MediaBrowserCompatMediaBrowserImplBase2 = -1.0f;
            this.IsEnabledMessageCompanion = -1;
            this.FlutterError = i;
        }
    }

    public final void WakelockPlusApiCodec(int i) {
        if (i >= 0) {
            this.MediaBrowserCompatMediaBrowserImplBase2 = -1.0f;
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = -1;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean ColorUtilsCompanion() {
        return this.MediaBrowserCompatMediaBrowserImplBase6;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean ColorUtils() {
        return this.MediaBrowserCompatMediaBrowserImplBase6;
    }

    public final float ICustomTabsCallbackStub() {
        return this.MediaBrowserCompatMediaBrowserImplBase2;
    }

    public final int IsEnabledMessage() {
        return this.FlutterError;
    }

    public final int IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
