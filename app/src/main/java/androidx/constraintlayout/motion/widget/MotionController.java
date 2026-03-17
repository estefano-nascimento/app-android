package androidx.constraintlayout.motion.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class MotionController {
    String ColorUtilsCompanion;
    public HashMap<String, SplineSet> FlutterError;
    private int[] ICustomTabsCallback_Parcel;
    private String[] ICustomTabsServiceDefault;
    private HashMap<String, TimeCycleSplineSet> ICustomTabsServiceStubProxy;
    private KeyTrigger[] IEngagementSignalsCallback;
    public CurveFit IsEnabledMessage;
    public HashMap<String, KeyCycleOscillator> IsEnabledMessageCompanion;
    int Messages_gKt;
    public double[] ToggleMessage;
    public int[] ToggleMessageCompanion;
    public double[] WakelockPlusApiCompanion;
    public CurveFit[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    View _CREATION;
    private int ICustomTabsService = -1;
    public MotionPaths ICustomTabsCallbackDefault = new MotionPaths();
    public MotionPaths ColorUtils = new MotionPaths();
    MotionConstrainedPoint _BOUNDARY = new MotionConstrainedPoint();
    private MotionConstrainedPoint ICustomTabsCallbackStub = new MotionConstrainedPoint();
    float ArtificialStackFrames = Float.NaN;
    float WakelockPlusApiCompanionExternalSyntheticLambda0 = 0.0f;
    float ICustomTabsCallback = 1.0f;
    private int ICustomTabsCallbackStubProxy = 4;
    private float[] ICustomTabsService_Parcel = new float[4];
    ArrayList<MotionPaths> WakelockPlusApiCompanioncodec2 = new ArrayList<>();
    public float[] CoroutineDebuggingKt = new float[1];
    ArrayList<Key> WakelockPlusApi = new ArrayList<>();
    int WakelockPlusApiCodec = Key.ColorUtils;

    MotionController(View view) {
        this._CREATION = view;
        this.Messages_gKt = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.ColorUtilsCompanion = ((ConstraintLayout.LayoutParams) layoutParams).WakelockPlusApiCompanion;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:214:0x048d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:213:0x048c A[PHI: r1 r5 r6 r14 r48
      0x048c: PHI (r1v207 java.lang.String) = 
      (r1v149 java.lang.String)
      (r1v150 java.lang.String)
      (r1v151 java.lang.String)
      (r1v152 java.lang.String)
      (r1v153 java.lang.String)
      (r1v208 java.lang.String)
     binds: [B:211:0x0488, B:208:0x0476, B:205:0x0462, B:202:0x0450, B:200:0x043f, B:173:0x03c1] A[DONT_GENERATE, DONT_INLINE]
      0x048c: PHI (r5v117 java.lang.String) = 
      (r5v93 java.lang.String)
      (r5v94 java.lang.String)
      (r5v95 java.lang.String)
      (r5v96 java.lang.String)
      (r5v98 java.lang.String)
      (r5v118 java.lang.String)
     binds: [B:211:0x0488, B:208:0x0476, B:205:0x0462, B:202:0x0450, B:200:0x043f, B:173:0x03c1] A[DONT_GENERATE, DONT_INLINE]
      0x048c: PHI (r6v97 java.lang.Object) = 
      (r6v73 java.lang.Object)
      (r6v75 java.lang.Object)
      (r6v76 java.lang.Object)
      (r6v77 java.lang.Object)
      (r6v78 java.lang.Object)
      (r6v98 java.lang.Object)
     binds: [B:211:0x0488, B:208:0x0476, B:205:0x0462, B:202:0x0450, B:200:0x043f, B:173:0x03c1] A[DONT_GENERATE, DONT_INLINE]
      0x048c: PHI (r14v76 java.lang.Object) = 
      (r14v55 java.lang.Object)
      (r14v56 java.lang.Object)
      (r14v57 java.lang.Object)
      (r14v58 java.lang.Object)
      (r14v59 java.lang.Object)
      (r14v77 java.lang.Object)
     binds: [B:211:0x0488, B:208:0x0476, B:205:0x0462, B:202:0x0450, B:200:0x043f, B:173:0x03c1] A[DONT_GENERATE, DONT_INLINE]
      0x048c: PHI (r48v11 java.util.Iterator<java.lang.String>) = 
      (r48v2 java.util.Iterator<java.lang.String>)
      (r48v3 java.util.Iterator<java.lang.String>)
      (r48v4 java.util.Iterator<java.lang.String>)
      (r48v5 java.util.Iterator<java.lang.String>)
      (r48v6 java.util.Iterator<java.lang.String>)
      (r48v12 java.util.Iterator<java.lang.String>)
     binds: [B:211:0x0488, B:208:0x0476, B:205:0x0462, B:202:0x0450, B:200:0x043f, B:173:0x03c1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(int r45, int r46, long r47) {
        /*
            Method dump skipped, instruction units count: 4266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionController.IsEnabledMessageCompanion(int, int, long):void");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        sb.append(this.ICustomTabsCallbackDefault.WakelockPlusApiCompanionExternalSyntheticLambda0);
        sb.append(" y: ");
        sb.append(this.ICustomTabsCallbackDefault._CREATION);
        sb.append(" end: x: ");
        sb.append(this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0);
        sb.append(" y: ");
        sb.append(this.ColorUtils._CREATION);
        return sb.toString();
    }

    private void IsEnabledMessageCompanion(MotionPaths motionPaths) {
        float x2 = (int) this._CREATION.getX();
        float y = (int) this._CREATION.getY();
        float width = this._CREATION.getWidth();
        float height = this._CREATION.getHeight();
        motionPaths.WakelockPlusApiCompanionExternalSyntheticLambda0 = x2;
        motionPaths._CREATION = y;
        motionPaths.ArtificialStackFrames = width;
        motionPaths.IsEnabledMessage = height;
    }

    final void ColorUtils(ConstraintWidget constraintWidget, ConstraintSet constraintSet) {
        this.ICustomTabsCallbackDefault.WakelockPlusApiCodec = 0.0f;
        this.ICustomTabsCallbackDefault.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
        IsEnabledMessageCompanion(this.ICustomTabsCallbackDefault);
        MotionPaths motionPaths = this.ICustomTabsCallbackDefault;
        float fWakelockPlusApiCompanionExternalSyntheticLambda1 = constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda1();
        float fWakelockPlusApiCompanionExternalSyntheticLambda0 = constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda0();
        float f = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217;
        int i = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.IEngagementSignalsCallback : 0;
        motionPaths.WakelockPlusApiCompanionExternalSyntheticLambda0 = fWakelockPlusApiCompanionExternalSyntheticLambda1;
        motionPaths._CREATION = fWakelockPlusApiCompanionExternalSyntheticLambda0;
        motionPaths.ArtificialStackFrames = f;
        motionPaths.IsEnabledMessage = i;
        ConstraintSet.Constraint constraintIsEnabledMessageCompanion = constraintSet.IsEnabledMessageCompanion(this.Messages_gKt);
        this.ICustomTabsCallbackDefault.FlutterError(constraintIsEnabledMessageCompanion);
        this.ArtificialStackFrames = constraintIsEnabledMessageCompanion.ColorUtils.ColorUtils;
        this._BOUNDARY.IsEnabledMessage(constraintWidget, constraintSet, this.Messages_gKt);
    }

    final void ColorUtilsCompanion(ConstraintWidget constraintWidget, ConstraintSet constraintSet) {
        this.ColorUtils.WakelockPlusApiCodec = 1.0f;
        this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1.0f;
        IsEnabledMessageCompanion(this.ColorUtils);
        MotionPaths motionPaths = this.ColorUtils;
        float fWakelockPlusApiCompanionExternalSyntheticLambda1 = constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda1();
        float fWakelockPlusApiCompanionExternalSyntheticLambda0 = constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda0();
        float f = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217;
        int i = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.IEngagementSignalsCallback : 0;
        motionPaths.WakelockPlusApiCompanionExternalSyntheticLambda0 = fWakelockPlusApiCompanionExternalSyntheticLambda1;
        motionPaths._CREATION = fWakelockPlusApiCompanionExternalSyntheticLambda0;
        motionPaths.ArtificialStackFrames = f;
        motionPaths.IsEnabledMessage = i;
        this.ColorUtils.FlutterError(constraintSet.IsEnabledMessageCompanion(this.Messages_gKt));
        this.ICustomTabsCallbackStub.IsEnabledMessage(constraintWidget, constraintSet, this.Messages_gKt);
    }

    public final float ColorUtils(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.ICustomTabsCallback;
            if (f3 != 1.0d) {
                float f4 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = (f - f4) * f3;
                }
            }
        }
        Easing easing = this.ICustomTabsCallbackDefault.FlutterError;
        float f5 = Float.NaN;
        for (MotionPaths motionPaths : this.WakelockPlusApiCompanioncodec2) {
            if (motionPaths.FlutterError != null) {
                if (motionPaths.WakelockPlusApiCodec < f) {
                    easing = motionPaths.FlutterError;
                    f2 = motionPaths.WakelockPlusApiCodec;
                } else if (Float.isNaN(f5)) {
                    f5 = motionPaths.WakelockPlusApiCodec;
                }
            }
        }
        if (easing != null) {
            float f6 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
            double d = (f - f2) / f6;
            f = (((float) easing.ColorUtilsCompanion(d)) * f6) + f2;
            if (fArr != null) {
                fArr[0] = (float) easing.FlutterError(d);
            }
        }
        return f;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0330  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean ColorUtilsCompanion(android.view.View r27, float r28, long r29, androidx.constraintlayout.motion.widget.KeyCache r31) {
        /*
            Method dump skipped, instruction units count: 1215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionController.ColorUtilsCompanion(android.view.View, float, long, androidx.constraintlayout.motion.widget.KeyCache):boolean");
    }

    public final void IsEnabledMessageCompanion(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float fColorUtils = ColorUtils(f, this.CoroutineDebuggingKt);
        CurveFit[] curveFitArr = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i = 0;
        if (curveFitArr != null) {
            double d = fColorUtils;
            curveFitArr[0].FlutterError(d, this.WakelockPlusApiCompanion);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1[0].ColorUtilsCompanion(d, this.ToggleMessage);
            float f4 = this.CoroutineDebuggingKt[0];
            while (true) {
                dArr = this.WakelockPlusApiCompanion;
                if (i >= dArr.length) {
                    break;
                }
                dArr[i] = dArr[i] * ((double) f4);
                i++;
            }
            CurveFit curveFit = this.IsEnabledMessage;
            if (curveFit != null) {
                double[] dArr2 = this.ToggleMessage;
                if (dArr2.length > 0) {
                    curveFit.ColorUtilsCompanion(d, dArr2);
                    this.IsEnabledMessage.FlutterError(d, this.WakelockPlusApiCompanion);
                    MotionPaths.IsEnabledMessage(f2, f3, fArr, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.ToggleMessage);
                    return;
                }
                return;
            }
            MotionPaths.IsEnabledMessage(f2, f3, fArr, this.ToggleMessageCompanion, dArr, this.ToggleMessage);
            return;
        }
        float f5 = this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0 - this.ICustomTabsCallbackDefault.WakelockPlusApiCompanionExternalSyntheticLambda0;
        float f6 = this.ColorUtils._CREATION - this.ICustomTabsCallbackDefault._CREATION;
        float f7 = this.ColorUtils.ArtificialStackFrames;
        float f8 = this.ICustomTabsCallbackDefault.ArtificialStackFrames;
        float f9 = this.ColorUtils.IsEnabledMessage;
        float f10 = this.ICustomTabsCallbackDefault.IsEnabledMessage;
        fArr[0] = ((1.0f - f2) * f5) + (((f7 - f8) + f5) * f2);
        fArr[1] = ((1.0f - f3) * f6) + (((f9 - f10) + f6) * f3);
    }
}
