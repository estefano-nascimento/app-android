package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class KeyCycle extends Key {
    private String ICustomTabsCallback_Parcel = null;
    private int ICustomTabsCallbackStubProxy = 0;
    int ICustomTabsService = -1;
    float _CREATION = Float.NaN;
    float CoroutineDebuggingKt = 0.0f;
    float ToggleMessageCompanion = Float.NaN;
    int ICustomTabsCallbackStub = -1;
    float WakelockPlusApi = Float.NaN;
    float WakelockPlusApiCompanion = Float.NaN;
    float Messages_gKt = Float.NaN;
    float WakelockPlusApiCompanionExternalSyntheticLambda0 = Float.NaN;
    float WakelockPlusApiCompanionExternalSyntheticLambda1 = Float.NaN;
    float WakelockPlusApiCompanioncodec2 = Float.NaN;
    float ArtificialStackFrames = Float.NaN;
    float WakelockPlusApiCodec = Float.NaN;
    float ICustomTabsCallbackDefault = Float.NaN;
    float ICustomTabsCallback = Float.NaN;
    float _BOUNDARY = Float.NaN;

    public KeyCycle() {
        this.ToggleMessage = 4;
        this.ColorUtilsCompanion = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void ColorUtils(Context context, AttributeSet attributeSet) {
        Loader.IsEnabledMessage(this, context.obtainStyledAttributes(attributeSet, R.styleable.getLifecycle));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void IsEnabledMessageCompanion(HashSet<String> hashSet) {
        if (!Float.isNaN(this.WakelockPlusApi)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanion)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.Messages_gKt)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanioncodec2)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.ArtificialStackFrames)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.WakelockPlusApiCodec)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.ICustomTabsCallbackDefault)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.ICustomTabsCallback)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this._BOUNDARY)) {
            hashSet.add("translationZ");
        }
        if (this.ColorUtilsCompanion.size() > 0) {
            for (String str : this.ColorUtilsCompanion.keySet()) {
                StringBuilder sb = new StringBuilder("CUSTOM,");
                sb.append(str);
                hashSet.add(sb.toString());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    @Override // androidx.constraintlayout.motion.widget.Key
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.widget.SplineSet> r5) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyCycle.FlutterError(java.util.HashMap):void");
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Loader {
        private static SparseIntArray IsEnabledMessage;

        private Loader() {
        }

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            IsEnabledMessage = sparseIntArray;
            sparseIntArray.append(R.styleable.onPreparePanel, 1);
            IsEnabledMessage.append(R.styleable.onRequestPermissionsResult, 2);
            IsEnabledMessage.append(R.styleable.onNewIntent, 3);
            IsEnabledMessage.append(R.styleable.onPictureInPictureModeChanged, 4);
            IsEnabledMessage.append(R.styleable.onTrimMemory, 5);
            IsEnabledMessage.append(R.styleable.onSaveInstanceState, 6);
            IsEnabledMessage.append(R.styleable.onRetainNonConfigurationInstance, 7);
            IsEnabledMessage.append(R.styleable.onUserLeaveHint, 8);
            IsEnabledMessage.append(R.styleable.initializeViewTreeOwners, 9);
            IsEnabledMessage.append(R.styleable.invalidateMenu, 10);
            IsEnabledMessage.append(R.styleable.onActivityResult, 11);
            IsEnabledMessage.append(R.styleable.onBackPressed, 12);
            IsEnabledMessage.append(R.styleable.getViewModelStore, 13);
            IsEnabledMessage.append(R.styleable.onRetainCustomNonConfigurationInstance, 14);
            IsEnabledMessage.append(R.styleable.onMultiWindowModeChanged, 15);
            IsEnabledMessage.append(R.styleable.onCreate, 16);
            IsEnabledMessage.append(R.styleable.onCreatePanelMenu, 17);
            IsEnabledMessage.append(R.styleable.onConfigurationChanged, 18);
            IsEnabledMessage.append(R.styleable.onMenuItemSelected, 19);
            IsEnabledMessage.append(R.styleable.onPanelClosed, 20);
        }

        static /* synthetic */ void IsEnabledMessage(KeyCycle keyCycle, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (IsEnabledMessage.get(index)) {
                    case 1:
                        if (MotionLayout.ColorUtils) {
                            keyCycle.IsEnabledMessageCompanion = typedArray.getResourceId(index, keyCycle.IsEnabledMessageCompanion);
                            if (keyCycle.IsEnabledMessageCompanion == -1) {
                                keyCycle.FlutterError = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyCycle.FlutterError = typedArray.getString(index);
                        } else {
                            keyCycle.IsEnabledMessageCompanion = typedArray.getResourceId(index, keyCycle.IsEnabledMessageCompanion);
                        }
                        break;
                    case 2:
                        keyCycle.IsEnabledMessage = typedArray.getInt(index, keyCycle.IsEnabledMessage);
                        break;
                    case 3:
                        keyCycle.ICustomTabsCallback_Parcel = typedArray.getString(index);
                        break;
                    case 4:
                        keyCycle.ICustomTabsCallbackStubProxy = typedArray.getInteger(index, keyCycle.ICustomTabsCallbackStubProxy);
                        break;
                    case 5:
                        keyCycle.ICustomTabsService = typedArray.getInt(index, keyCycle.ICustomTabsService);
                        break;
                    case 6:
                        keyCycle._CREATION = typedArray.getFloat(index, keyCycle._CREATION);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            keyCycle.CoroutineDebuggingKt = typedArray.getDimension(index, keyCycle.CoroutineDebuggingKt);
                        } else {
                            keyCycle.CoroutineDebuggingKt = typedArray.getFloat(index, keyCycle.CoroutineDebuggingKt);
                        }
                        break;
                    case 8:
                        keyCycle.ICustomTabsCallbackStub = typedArray.getInt(index, keyCycle.ICustomTabsCallbackStub);
                        break;
                    case 9:
                        keyCycle.WakelockPlusApi = typedArray.getFloat(index, keyCycle.WakelockPlusApi);
                        break;
                    case 10:
                        keyCycle.WakelockPlusApiCompanion = typedArray.getDimension(index, keyCycle.WakelockPlusApiCompanion);
                        break;
                    case 11:
                        keyCycle.Messages_gKt = typedArray.getFloat(index, keyCycle.Messages_gKt);
                        break;
                    case 12:
                        keyCycle.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArray.getFloat(index, keyCycle.WakelockPlusApiCompanionExternalSyntheticLambda1);
                        break;
                    case 13:
                        keyCycle.WakelockPlusApiCompanioncodec2 = typedArray.getFloat(index, keyCycle.WakelockPlusApiCompanioncodec2);
                        break;
                    case 14:
                        keyCycle.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArray.getFloat(index, keyCycle.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        break;
                    case 15:
                        keyCycle.ArtificialStackFrames = typedArray.getFloat(index, keyCycle.ArtificialStackFrames);
                        break;
                    case 16:
                        keyCycle.WakelockPlusApiCodec = typedArray.getFloat(index, keyCycle.WakelockPlusApiCodec);
                        break;
                    case 17:
                        keyCycle.ICustomTabsCallbackDefault = typedArray.getDimension(index, keyCycle.ICustomTabsCallbackDefault);
                        break;
                    case 18:
                        keyCycle.ICustomTabsCallback = typedArray.getDimension(index, keyCycle.ICustomTabsCallback);
                        break;
                    case 19:
                        keyCycle._BOUNDARY = typedArray.getDimension(index, keyCycle._BOUNDARY);
                        break;
                    case 20:
                        keyCycle.ToggleMessageCompanion = typedArray.getFloat(index, keyCycle.ToggleMessageCompanion);
                        break;
                    default:
                        IsEnabledMessage.get(index);
                        break;
                }
            }
        }
    }
}
