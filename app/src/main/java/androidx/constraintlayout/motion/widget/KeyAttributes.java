package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class KeyAttributes extends Key {
    private String CoroutineDebuggingKt;
    private int WakelockPlusApiCompanion = -1;
    private boolean ICustomTabsCallbackStub = false;
    private float ToggleMessageCompanion = Float.NaN;
    private float WakelockPlusApi = Float.NaN;
    private float WakelockPlusApiCompanionExternalSyntheticLambda0 = Float.NaN;
    private float WakelockPlusApiCompanionExternalSyntheticLambda1 = Float.NaN;
    private float WakelockPlusApiCompanioncodec2 = Float.NaN;
    private float Messages_gKt = Float.NaN;
    private float WakelockPlusApiCodec = Float.NaN;
    private float _CREATION = Float.NaN;
    private float _BOUNDARY = Float.NaN;
    private float ICustomTabsCallbackDefault = Float.NaN;
    private float ICustomTabsCallback = Float.NaN;
    private float ICustomTabsServiceDefault = Float.NaN;
    private float ICustomTabsCallback_Parcel = Float.NaN;
    private float ArtificialStackFrames = Float.NaN;

    public KeyAttributes() {
        this.ToggleMessage = 1;
        this.ColorUtilsCompanion = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void ColorUtils(Context context, AttributeSet attributeSet) {
        Loader.IsEnabledMessage(this, context.obtainStyledAttributes(attributeSet, R.styleable.addMenuProvider));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void IsEnabledMessageCompanion(HashSet<String> hashSet) {
        if (!Float.isNaN(this.ToggleMessageCompanion)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.WakelockPlusApi)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanioncodec2)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.Messages_gKt)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.WakelockPlusApiCodec)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.ICustomTabsCallback)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.ICustomTabsServiceDefault)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.ICustomTabsCallback_Parcel)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this._CREATION)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this._BOUNDARY)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.ICustomTabsCallbackDefault)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.ArtificialStackFrames)) {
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
        if (this.WakelockPlusApiCompanion == -1) {
            return;
        }
        if (!Float.isNaN(this.ToggleMessageCompanion)) {
            map.put("alpha", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.WakelockPlusApi)) {
            map.put("elevation", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            map.put("rotation", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
            map.put("rotationX", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanioncodec2)) {
            map.put("rotationY", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.Messages_gKt)) {
            map.put("transformPivotX", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.WakelockPlusApiCodec)) {
            map.put("transformPivotY", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.ICustomTabsCallback)) {
            map.put("translationX", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.ICustomTabsServiceDefault)) {
            map.put("translationY", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.ICustomTabsCallback_Parcel)) {
            map.put("translationZ", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this._CREATION)) {
            map.put("transitionPathRotate", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this._BOUNDARY)) {
            map.put("scaleX", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.ICustomTabsCallbackDefault)) {
            map.put("scaleY", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (!Float.isNaN(this.ArtificialStackFrames)) {
            map.put("progress", Integer.valueOf(this.WakelockPlusApiCompanion));
        }
        if (this.ColorUtilsCompanion.size() > 0) {
            for (String str : this.ColorUtilsCompanion.keySet()) {
                StringBuilder sb = new StringBuilder("CUSTOM,");
                sb.append(str);
                map.put(sb.toString(), Integer.valueOf(this.WakelockPlusApiCompanion));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc  */
    @Override // androidx.constraintlayout.motion.widget.Key
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.widget.SplineSet> r6) {
        /*
            Method dump skipped, instruction units count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyAttributes.FlutterError(java.util.HashMap):void");
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Loader {
        private static SparseIntArray ColorUtils;

        private Loader() {
        }

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            ColorUtils = sparseIntArray;
            sparseIntArray.append(R.styleable.menuHostHelperlambda0, 1);
            ColorUtils.append(R.styleable.getSavedStateRegistryControllerannotations, 2);
            ColorUtils.append(R.styleable.getOnBackPressedDispatcherannotations, 4);
            ColorUtils.append(R.styleable.addContentView, 5);
            ColorUtils.append(R.styleable.addOnMultiWindowModeChangedListener, 6);
            ColorUtils.append(R.styleable.addOnNewIntentListener, 19);
            ColorUtils.append(R.styleable.addOnConfigurationChangedListener, 20);
            ColorUtils.append(R.styleable.addOnContextAvailableListener, 7);
            ColorUtils.append(R.styleable.getSavedStateRegistry, 8);
            ColorUtils.append(R.styleable.getOnBackPressedDispatcher, 9);
            ColorUtils.append(R.styleable.getFullyDrawnReporter, 10);
            ColorUtils.append(R.styleable.getDefaultViewModelProviderFactory, 12);
            ColorUtils.append(R.styleable.getDefaultViewModelCreationExtras, 13);
            ColorUtils.append(R.styleable.addOnPictureInPictureModeChangedListener, 14);
            ColorUtils.append(R.styleable.addOnTrimMemoryListener, 15);
            ColorUtils.append(R.styleable.addOnUserLeaveHintListener, 16);
            ColorUtils.append(R.styleable.getActivityResultRegistry, 17);
            ColorUtils.append(R.styleable.getLastCustomNonConfigurationInstance, 18);
        }

        public static void IsEnabledMessage(KeyAttributes keyAttributes, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (ColorUtils.get(index)) {
                    case 1:
                        keyAttributes.ToggleMessageCompanion = typedArray.getFloat(index, keyAttributes.ToggleMessageCompanion);
                        break;
                    case 2:
                        keyAttributes.WakelockPlusApi = typedArray.getDimension(index, keyAttributes.WakelockPlusApi);
                        break;
                    case 3:
                    case 11:
                    default:
                        ColorUtils.get(index);
                        break;
                    case 4:
                        keyAttributes.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArray.getFloat(index, keyAttributes.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        break;
                    case 5:
                        keyAttributes.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArray.getFloat(index, keyAttributes.WakelockPlusApiCompanionExternalSyntheticLambda1);
                        break;
                    case 6:
                        keyAttributes.WakelockPlusApiCompanioncodec2 = typedArray.getFloat(index, keyAttributes.WakelockPlusApiCompanioncodec2);
                        break;
                    case 7:
                        keyAttributes._BOUNDARY = typedArray.getFloat(index, keyAttributes._BOUNDARY);
                        break;
                    case 8:
                        keyAttributes._CREATION = typedArray.getFloat(index, keyAttributes._CREATION);
                        break;
                    case 9:
                        keyAttributes.CoroutineDebuggingKt = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.ColorUtils) {
                            keyAttributes.IsEnabledMessageCompanion = typedArray.getResourceId(index, keyAttributes.IsEnabledMessageCompanion);
                            if (keyAttributes.IsEnabledMessageCompanion == -1) {
                                keyAttributes.FlutterError = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyAttributes.FlutterError = typedArray.getString(index);
                        } else {
                            keyAttributes.IsEnabledMessageCompanion = typedArray.getResourceId(index, keyAttributes.IsEnabledMessageCompanion);
                        }
                        break;
                    case 12:
                        keyAttributes.IsEnabledMessage = typedArray.getInt(index, keyAttributes.IsEnabledMessage);
                        break;
                    case 13:
                        keyAttributes.WakelockPlusApiCompanion = typedArray.getInteger(index, keyAttributes.WakelockPlusApiCompanion);
                        break;
                    case 14:
                        keyAttributes.ICustomTabsCallbackDefault = typedArray.getFloat(index, keyAttributes.ICustomTabsCallbackDefault);
                        break;
                    case 15:
                        keyAttributes.ICustomTabsCallback = typedArray.getDimension(index, keyAttributes.ICustomTabsCallback);
                        break;
                    case 16:
                        keyAttributes.ICustomTabsServiceDefault = typedArray.getDimension(index, keyAttributes.ICustomTabsServiceDefault);
                        break;
                    case 17:
                        keyAttributes.ICustomTabsCallback_Parcel = typedArray.getDimension(index, keyAttributes.ICustomTabsCallback_Parcel);
                        break;
                    case 18:
                        keyAttributes.ArtificialStackFrames = typedArray.getFloat(index, keyAttributes.ArtificialStackFrames);
                        break;
                    case 19:
                        keyAttributes.Messages_gKt = typedArray.getDimension(index, keyAttributes.Messages_gKt);
                        break;
                    case 20:
                        keyAttributes.WakelockPlusApiCodec = typedArray.getDimension(index, keyAttributes.WakelockPlusApiCodec);
                        break;
                }
            }
        }
    }
}
