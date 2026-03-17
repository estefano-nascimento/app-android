package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class KeyTimeCycle extends Key {
    private String ICustomTabsCallbackStub;
    private int ICustomTabsCallback_Parcel = -1;
    float WakelockPlusApiCompanion = Float.NaN;
    float ToggleMessageCompanion = Float.NaN;
    float WakelockPlusApi = Float.NaN;
    float WakelockPlusApiCompanioncodec2 = Float.NaN;
    float WakelockPlusApiCodec = Float.NaN;
    float ArtificialStackFrames = Float.NaN;
    float WakelockPlusApiCompanionExternalSyntheticLambda0 = Float.NaN;
    float WakelockPlusApiCompanionExternalSyntheticLambda1 = Float.NaN;
    float ICustomTabsCallback = Float.NaN;
    float _BOUNDARY = Float.NaN;
    float ICustomTabsCallbackDefault = Float.NaN;
    float Messages_gKt = Float.NaN;
    int ICustomTabsServiceDefault = 0;
    float CoroutineDebuggingKt = Float.NaN;
    float _CREATION = 0.0f;

    public KeyTimeCycle() {
        this.ToggleMessage = 3;
        this.ColorUtilsCompanion = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void ColorUtils(Context context, AttributeSet attributeSet) {
        Loader.ColorUtilsCompanion(this, context.obtainStyledAttributes(attributeSet, R.styleable.reportFullyDrawn));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void IsEnabledMessageCompanion(HashSet<String> hashSet) {
        if (!Float.isNaN(this.WakelockPlusApiCompanion)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.ToggleMessageCompanion)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.WakelockPlusApi)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanioncodec2)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.WakelockPlusApiCodec)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.ICustomTabsCallback)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this._BOUNDARY)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.ICustomTabsCallbackDefault)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.ArtificialStackFrames)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.Messages_gKt)) {
            hashSet.add("progress");
        }
        if (this.ColorUtilsCompanion.size() > 0) {
            for (String str : this.ColorUtilsCompanion.keySet()) {
                StringBuilder sb = new StringBuilder("CUSTOM,");
                sb.append(str);
                hashSet.add(sb.toString());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void IsEnabledMessage(HashMap<String, Integer> map) {
        if (this.ICustomTabsCallback_Parcel == -1) {
            return;
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanion)) {
            map.put("alpha", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this.ToggleMessageCompanion)) {
            map.put("elevation", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this.WakelockPlusApi)) {
            map.put("rotation", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanioncodec2)) {
            map.put("rotationX", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this.WakelockPlusApiCodec)) {
            map.put("rotationY", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this.ICustomTabsCallback)) {
            map.put("translationX", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this._BOUNDARY)) {
            map.put("translationY", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this.ICustomTabsCallbackDefault)) {
            map.put("translationZ", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this.ArtificialStackFrames)) {
            map.put("transitionPathRotate", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            map.put("scaleX", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            map.put("scaleY", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (!Float.isNaN(this.Messages_gKt)) {
            map.put("progress", Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        if (this.ColorUtilsCompanion.size() > 0) {
            for (String str : this.ColorUtilsCompanion.keySet()) {
                StringBuilder sb = new StringBuilder("CUSTOM,");
                sb.append(str);
                map.put(sb.toString(), Integer.valueOf(this.ICustomTabsCallback_Parcel));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void FlutterError(HashMap<String, SplineSet> map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Loader {
        private static SparseIntArray IsEnabledMessageCompanion;

        private Loader() {
        }

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            IsEnabledMessageCompanion = sparseIntArray;
            sparseIntArray.append(R.styleable.startActivityForResult, 1);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityExternalSyntheticLambda2, 2);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityExternalSyntheticLambda4, 4);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityExternalSyntheticLambda1, 5);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityExternalSyntheticLambda5, 6);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityExternalSyntheticLambda3, 7);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityactivityResultRegistry1ExternalSyntheticLambda1, 8);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityactivityResultRegistry1ExternalSyntheticLambda0, 9);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityReportFullyDrawnExecutorImplExternalSyntheticLambda0, 10);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityactivityResultRegistry1, 12);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivity4, 13);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityCompanion, 14);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityApi33Impl, 15);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityReportFullyDrawnExecutor, 16);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityNonConfigurationInstances, 17);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityReportFullyDrawnExecutorImpl, 18);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityonBackPressedDispatcher2, 20);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityonBackPressedDispatcher2ExternalSyntheticLambda0, 21);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityfullyDrawnReporter21, 19);
        }

        public static void ColorUtilsCompanion(KeyTimeCycle keyTimeCycle, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (IsEnabledMessageCompanion.get(index)) {
                    case 1:
                        keyTimeCycle.WakelockPlusApiCompanion = typedArray.getFloat(index, keyTimeCycle.WakelockPlusApiCompanion);
                        break;
                    case 2:
                        keyTimeCycle.ToggleMessageCompanion = typedArray.getDimension(index, keyTimeCycle.ToggleMessageCompanion);
                        break;
                    case 3:
                    case 11:
                    default:
                        IsEnabledMessageCompanion.get(index);
                        break;
                    case 4:
                        keyTimeCycle.WakelockPlusApi = typedArray.getFloat(index, keyTimeCycle.WakelockPlusApi);
                        break;
                    case 5:
                        keyTimeCycle.WakelockPlusApiCompanioncodec2 = typedArray.getFloat(index, keyTimeCycle.WakelockPlusApiCompanioncodec2);
                        break;
                    case 6:
                        keyTimeCycle.WakelockPlusApiCodec = typedArray.getFloat(index, keyTimeCycle.WakelockPlusApiCodec);
                        break;
                    case 7:
                        keyTimeCycle.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArray.getFloat(index, keyTimeCycle.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        break;
                    case 8:
                        keyTimeCycle.ArtificialStackFrames = typedArray.getFloat(index, keyTimeCycle.ArtificialStackFrames);
                        break;
                    case 9:
                        keyTimeCycle.ICustomTabsCallbackStub = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.ColorUtils) {
                            keyTimeCycle.IsEnabledMessageCompanion = typedArray.getResourceId(index, keyTimeCycle.IsEnabledMessageCompanion);
                            if (keyTimeCycle.IsEnabledMessageCompanion == -1) {
                                keyTimeCycle.FlutterError = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyTimeCycle.FlutterError = typedArray.getString(index);
                        } else {
                            keyTimeCycle.IsEnabledMessageCompanion = typedArray.getResourceId(index, keyTimeCycle.IsEnabledMessageCompanion);
                        }
                        break;
                    case 12:
                        keyTimeCycle.IsEnabledMessage = typedArray.getInt(index, keyTimeCycle.IsEnabledMessage);
                        break;
                    case 13:
                        keyTimeCycle.ICustomTabsCallback_Parcel = typedArray.getInteger(index, keyTimeCycle.ICustomTabsCallback_Parcel);
                        break;
                    case 14:
                        keyTimeCycle.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArray.getFloat(index, keyTimeCycle.WakelockPlusApiCompanionExternalSyntheticLambda1);
                        break;
                    case 15:
                        keyTimeCycle.ICustomTabsCallback = typedArray.getDimension(index, keyTimeCycle.ICustomTabsCallback);
                        break;
                    case 16:
                        keyTimeCycle._BOUNDARY = typedArray.getDimension(index, keyTimeCycle._BOUNDARY);
                        break;
                    case 17:
                        keyTimeCycle.ICustomTabsCallbackDefault = typedArray.getDimension(index, keyTimeCycle.ICustomTabsCallbackDefault);
                        break;
                    case 18:
                        keyTimeCycle.Messages_gKt = typedArray.getFloat(index, keyTimeCycle.Messages_gKt);
                        break;
                    case 19:
                        keyTimeCycle.ICustomTabsServiceDefault = typedArray.getInt(index, keyTimeCycle.ICustomTabsServiceDefault);
                        break;
                    case 20:
                        keyTimeCycle.CoroutineDebuggingKt = typedArray.getFloat(index, keyTimeCycle.CoroutineDebuggingKt);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            keyTimeCycle._CREATION = typedArray.getDimension(index, keyTimeCycle._CREATION);
                        } else {
                            keyTimeCycle._CREATION = typedArray.getFloat(index, keyTimeCycle._CREATION);
                        }
                        break;
                }
            }
        }
    }
}
