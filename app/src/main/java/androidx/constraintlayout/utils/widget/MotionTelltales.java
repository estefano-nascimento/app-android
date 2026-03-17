package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.VelocityMatrix;
import androidx.constraintlayout.motion.widget.KeyCycleOscillator;
import androidx.constraintlayout.motion.widget.MotionController;
import androidx.constraintlayout.motion.widget.MotionInterpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionPaths;
import androidx.constraintlayout.motion.widget.SplineSet;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class MotionTelltales extends MockView {
    int ColorUtilsCompanion;
    float FlutterError;
    MotionLayout IsEnabledMessage;
    Matrix IsEnabledMessageCompanion;
    int Messages_gKt;
    float[] ToggleMessageCompanion;
    private Paint WakelockPlusApiCompanion;

    public MotionTelltales(Context context) {
        super(context);
        this.WakelockPlusApiCompanion = new Paint();
        this.ToggleMessageCompanion = new float[2];
        this.IsEnabledMessageCompanion = new Matrix();
        this.Messages_gKt = 0;
        this.ColorUtilsCompanion = -65281;
        this.FlutterError = 0.25f;
        FlutterError(context, null);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.WakelockPlusApiCompanion = new Paint();
        this.ToggleMessageCompanion = new float[2];
        this.IsEnabledMessageCompanion = new Matrix();
        this.Messages_gKt = 0;
        this.ColorUtilsCompanion = -65281;
        this.FlutterError = 0.25f;
        FlutterError(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.WakelockPlusApiCompanion = new Paint();
        this.ToggleMessageCompanion = new float[2];
        this.IsEnabledMessageCompanion = new Matrix();
        this.Messages_gKt = 0;
        this.ColorUtilsCompanion = -65281;
        this.FlutterError = 0.25f;
        FlutterError(context, attributeSet);
    }

    private void FlutterError(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BackHandlerKtBackHandlerbackCallback11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ComponentActivityKt) {
                    this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getColor(index, this.ColorUtilsCompanion);
                } else if (index == R.styleable.ManagedActivityResultLauncher) {
                    this.Messages_gKt = typedArrayObtainStyledAttributes.getInt(index, this.Messages_gKt);
                } else if (index == R.styleable.LocalActivityResultRegistryOwner) {
                    this.FlutterError = typedArrayObtainStyledAttributes.getFloat(index, this.FlutterError);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.WakelockPlusApiCompanion.setColor(this.ColorUtilsCompanion);
        this.WakelockPlusApiCompanion.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void setText(CharSequence charSequence) {
        this.ColorUtils = charSequence.toString();
        requestLayout();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        postInvalidate();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        float[] fArr;
        int i3;
        int i4;
        float[] fArr2;
        int i5;
        SplineSet splineSet;
        int i6;
        SplineSet splineSet2;
        SplineSet splineSet3;
        SplineSet splineSet4;
        SplineSet splineSet5;
        KeyCycleOscillator keyCycleOscillator;
        int i7;
        double[] dArr;
        VelocityMatrix velocityMatrix;
        MotionTelltales motionTelltales = this;
        super.onDraw(canvas);
        getMatrix().invert(motionTelltales.IsEnabledMessageCompanion);
        if (motionTelltales.IsEnabledMessage == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                motionTelltales.IsEnabledMessage = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i8 = 5;
        float[] fArr3 = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        int i9 = 0;
        while (i9 < i8) {
            float f2 = fArr3[i9];
            int i10 = 0;
            while (i10 < i8) {
                float f3 = fArr3[i10];
                MotionLayout motionLayout = motionTelltales.IsEnabledMessage;
                float[] fArr4 = motionTelltales.ToggleMessageCompanion;
                int i11 = motionTelltales.Messages_gKt;
                float fFlutterError = motionLayout._CREATION;
                float f4 = motionLayout.IEngagementSignalsCallbackStubProxy;
                if (motionLayout.WakelockPlusApiCodec != null) {
                    float fSignum = Math.signum(motionLayout.IEngagementSignalsCallback_Parcel - f4);
                    float interpolation = motionLayout.WakelockPlusApiCodec.getInterpolation(motionLayout.IEngagementSignalsCallbackStubProxy + 1.0E-5f);
                    float interpolation2 = motionLayout.WakelockPlusApiCodec.getInterpolation(motionLayout.IEngagementSignalsCallbackStubProxy);
                    fFlutterError = (fSignum * ((interpolation - interpolation2) / 1.0E-5f)) / motionLayout.IPostMessageServiceDefault;
                    f4 = interpolation2;
                }
                Interpolator interpolator = motionLayout.WakelockPlusApiCodec;
                if (interpolator instanceof MotionInterpolator) {
                    fFlutterError = ((MotionInterpolator) interpolator).FlutterError();
                }
                float f5 = fFlutterError;
                MotionController motionController = motionLayout.ToggleMessage.get(motionTelltales);
                if ((i11 & 1) == 0) {
                    int width2 = getWidth();
                    int height2 = getHeight();
                    float fColorUtils = motionController.ColorUtils(f4, motionController.CoroutineDebuggingKt);
                    HashMap<String, SplineSet> map = motionController.FlutterError;
                    SplineSet splineSet6 = map == null ? null : map.get("translationX");
                    HashMap<String, SplineSet> map2 = motionController.FlutterError;
                    fArr = fArr3;
                    if (map2 == null) {
                        i6 = i11;
                        splineSet = null;
                    } else {
                        splineSet = map2.get("translationY");
                        i6 = i11;
                    }
                    HashMap<String, SplineSet> map3 = motionController.FlutterError;
                    i3 = i9;
                    if (map3 == null) {
                        i5 = i10;
                        splineSet2 = null;
                    } else {
                        splineSet2 = map3.get("rotation");
                        i5 = i10;
                    }
                    HashMap<String, SplineSet> map4 = motionController.FlutterError;
                    i2 = height;
                    if (map4 == null) {
                        i = width;
                        splineSet3 = null;
                    } else {
                        splineSet3 = map4.get("scaleX");
                        i = width;
                    }
                    HashMap<String, SplineSet> map5 = motionController.FlutterError;
                    if (map5 == null) {
                        f = f5;
                        splineSet4 = null;
                    } else {
                        splineSet4 = map5.get("scaleY");
                        f = f5;
                    }
                    HashMap<String, KeyCycleOscillator> map6 = motionController.IsEnabledMessageCompanion;
                    KeyCycleOscillator keyCycleOscillator2 = map6 == null ? null : map6.get("translationX");
                    HashMap<String, KeyCycleOscillator> map7 = motionController.IsEnabledMessageCompanion;
                    KeyCycleOscillator keyCycleOscillator3 = map7 == null ? null : map7.get("translationY");
                    HashMap<String, KeyCycleOscillator> map8 = motionController.IsEnabledMessageCompanion;
                    KeyCycleOscillator keyCycleOscillator4 = map8 == null ? null : map8.get("rotation");
                    HashMap<String, KeyCycleOscillator> map9 = motionController.IsEnabledMessageCompanion;
                    KeyCycleOscillator keyCycleOscillator5 = map9 == null ? null : map9.get("scaleX");
                    HashMap<String, KeyCycleOscillator> map10 = motionController.IsEnabledMessageCompanion;
                    KeyCycleOscillator keyCycleOscillator6 = map10 != null ? map10.get("scaleY") : null;
                    VelocityMatrix velocityMatrix2 = new VelocityMatrix();
                    velocityMatrix2.IsEnabledMessageCompanion = 0.0f;
                    velocityMatrix2.ColorUtilsCompanion = 0.0f;
                    velocityMatrix2.ColorUtils = 0.0f;
                    velocityMatrix2.IsEnabledMessage = 0.0f;
                    velocityMatrix2.FlutterError = 0.0f;
                    if (splineSet2 != null) {
                        velocityMatrix2.IsEnabledMessageCompanion = splineSet2.IsEnabledMessage(fColorUtils);
                        velocityMatrix2.WakelockPlusApi = splineSet2.FlutterError(fColorUtils);
                    }
                    if (splineSet6 != null) {
                        velocityMatrix2.ColorUtils = splineSet6.IsEnabledMessage(fColorUtils);
                    }
                    if (splineSet != null) {
                        velocityMatrix2.ColorUtilsCompanion = splineSet.IsEnabledMessage(fColorUtils);
                    }
                    if (splineSet3 != null) {
                        velocityMatrix2.FlutterError = splineSet3.IsEnabledMessage(fColorUtils);
                    }
                    if (splineSet4 != null) {
                        velocityMatrix2.IsEnabledMessage = splineSet4.IsEnabledMessage(fColorUtils);
                    }
                    if (keyCycleOscillator4 != null) {
                        splineSet5 = splineSet;
                        keyCycleOscillator = keyCycleOscillator4;
                        velocityMatrix2.IsEnabledMessageCompanion = (float) keyCycleOscillator4.ColorUtils.FlutterError(fColorUtils);
                    } else {
                        splineSet5 = splineSet;
                        keyCycleOscillator = keyCycleOscillator4;
                    }
                    velocityMatrix2.ColorUtils(keyCycleOscillator2, keyCycleOscillator3, fColorUtils);
                    velocityMatrix2.ColorUtilsCompanion(keyCycleOscillator5, keyCycleOscillator6, fColorUtils);
                    CurveFit curveFit = motionController.IsEnabledMessage;
                    if (curveFit != null) {
                        double[] dArr2 = motionController.ToggleMessage;
                        if (dArr2.length > 0) {
                            double d = fColorUtils;
                            curveFit.ColorUtilsCompanion(d, dArr2);
                            motionController.IsEnabledMessage.FlutterError(d, motionController.WakelockPlusApiCompanion);
                            MotionPaths motionPaths = motionController.ICustomTabsCallbackDefault;
                            velocityMatrix = velocityMatrix2;
                            i7 = i6;
                            fArr2 = fArr4;
                            MotionPaths.IsEnabledMessage(f3, f2, fArr4, motionController.ToggleMessageCompanion, motionController.WakelockPlusApiCompanion, motionController.ToggleMessage);
                        } else {
                            velocityMatrix = velocityMatrix2;
                            fArr2 = fArr4;
                            i7 = i6;
                        }
                        velocityMatrix.FlutterError(f3, f2, width2, height2, fArr2);
                    } else {
                        i7 = i6;
                        if (motionController.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                            double dColorUtils = motionController.ColorUtils(fColorUtils, motionController.CoroutineDebuggingKt);
                            motionController.WakelockPlusApiCompanionExternalSyntheticLambda1[0].FlutterError(dColorUtils, motionController.WakelockPlusApiCompanion);
                            motionController.WakelockPlusApiCompanionExternalSyntheticLambda1[0].ColorUtilsCompanion(dColorUtils, motionController.ToggleMessage);
                            float f6 = motionController.CoroutineDebuggingKt[0];
                            int i12 = 0;
                            while (true) {
                                dArr = motionController.WakelockPlusApiCompanion;
                                if (i12 >= dArr.length) {
                                    break;
                                }
                                dArr[i12] = dArr[i12] * ((double) f6);
                                i12++;
                            }
                            MotionPaths motionPaths2 = motionController.ICustomTabsCallbackDefault;
                            MotionPaths.IsEnabledMessage(f3, f2, fArr4, motionController.ToggleMessageCompanion, dArr, motionController.ToggleMessage);
                            velocityMatrix2.FlutterError(f3, f2, width2, height2, fArr4);
                            fArr2 = fArr4;
                        } else {
                            i4 = i7;
                            float f7 = motionController.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0 - motionController.ICustomTabsCallbackDefault.WakelockPlusApiCompanionExternalSyntheticLambda0;
                            float f8 = motionController.ColorUtils._CREATION - motionController.ICustomTabsCallbackDefault._CREATION;
                            float f9 = motionController.ColorUtils.ArtificialStackFrames;
                            KeyCycleOscillator keyCycleOscillator7 = keyCycleOscillator5;
                            float f10 = motionController.ICustomTabsCallbackDefault.ArtificialStackFrames;
                            KeyCycleOscillator keyCycleOscillator8 = keyCycleOscillator2;
                            float f11 = motionController.ColorUtils.IsEnabledMessage;
                            float f12 = motionController.ICustomTabsCallbackDefault.IsEnabledMessage;
                            fArr4[0] = ((1.0f - f3) * f7) + (((f9 - f10) + f7) * f3);
                            fArr4[1] = ((1.0f - f2) * f8) + (((f11 - f12) + f8) * f2);
                            velocityMatrix2.IsEnabledMessageCompanion = 0.0f;
                            velocityMatrix2.ColorUtilsCompanion = 0.0f;
                            velocityMatrix2.ColorUtils = 0.0f;
                            velocityMatrix2.IsEnabledMessage = 0.0f;
                            velocityMatrix2.FlutterError = 0.0f;
                            if (splineSet2 != null) {
                                velocityMatrix2.IsEnabledMessageCompanion = splineSet2.IsEnabledMessage(fColorUtils);
                                velocityMatrix2.WakelockPlusApi = splineSet2.FlutterError(fColorUtils);
                            }
                            if (splineSet6 != null) {
                                velocityMatrix2.ColorUtils = splineSet6.IsEnabledMessage(fColorUtils);
                            }
                            if (splineSet5 != null) {
                                velocityMatrix2.ColorUtilsCompanion = splineSet5.IsEnabledMessage(fColorUtils);
                            }
                            if (splineSet3 != null) {
                                velocityMatrix2.FlutterError = splineSet3.IsEnabledMessage(fColorUtils);
                            }
                            if (splineSet4 != null) {
                                velocityMatrix2.IsEnabledMessage = splineSet4.IsEnabledMessage(fColorUtils);
                            }
                            if (keyCycleOscillator != null) {
                                velocityMatrix2.IsEnabledMessageCompanion = (float) keyCycleOscillator.ColorUtils.FlutterError(fColorUtils);
                            }
                            velocityMatrix2.ColorUtils(keyCycleOscillator8, keyCycleOscillator3, fColorUtils);
                            velocityMatrix2.ColorUtilsCompanion(keyCycleOscillator7, keyCycleOscillator6, fColorUtils);
                            fArr2 = fArr4;
                            velocityMatrix2.FlutterError(f3, f2, width2, height2, fArr4);
                        }
                    }
                    i4 = i7;
                } else {
                    i = width;
                    i2 = height;
                    f = f5;
                    fArr = fArr3;
                    i3 = i9;
                    i4 = i11;
                    fArr2 = fArr4;
                    i5 = i10;
                    motionController.IsEnabledMessageCompanion(f4, f3, f2, fArr2);
                }
                if (i4 < 2) {
                    fArr2[0] = fArr2[0] * f;
                    fArr2[1] = fArr2[1] * f;
                }
                motionTelltales = this;
                motionTelltales.IsEnabledMessageCompanion.mapVectors(motionTelltales.ToggleMessageCompanion);
                width = i;
                float f13 = width * f3;
                height = i2;
                float f14 = height * f2;
                float[] fArr5 = motionTelltales.ToggleMessageCompanion;
                float f15 = fArr5[0];
                float f16 = motionTelltales.FlutterError;
                float f17 = fArr5[1];
                motionTelltales.IsEnabledMessageCompanion.mapVectors(fArr5);
                canvas.drawLine(f13, f14, f13 - (f15 * f16), f14 - (f17 * f16), motionTelltales.WakelockPlusApiCompanion);
                i10 = i5 + 1;
                fArr3 = fArr;
                i9 = i3;
                i8 = 5;
            }
            i9++;
            i8 = 5;
        }
    }
}
