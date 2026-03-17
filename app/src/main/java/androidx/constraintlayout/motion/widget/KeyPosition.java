package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPosition extends KeyPositionBase {
    String ICustomTabsCallback = null;
    int Messages_gKt = ColorUtils;
    int WakelockPlusApiCompanion = 0;
    float WakelockPlusApiCompanionExternalSyntheticLambda1 = Float.NaN;
    float WakelockPlusApiCodec = Float.NaN;
    float WakelockPlusApiCompanionExternalSyntheticLambda0 = Float.NaN;
    float ArtificialStackFrames = Float.NaN;
    float WakelockPlusApi = Float.NaN;
    float ToggleMessageCompanion = Float.NaN;
    int WakelockPlusApiCompanioncodec2 = 0;
    private float _CREATION = Float.NaN;
    private float ICustomTabsCallbackDefault = Float.NaN;

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void FlutterError(HashMap<String, SplineSet> map) {
    }

    public KeyPosition() {
        this.ToggleMessage = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void ColorUtils(Context context, AttributeSet attributeSet) {
        Loader.FlutterError(this, context.obtainStyledAttributes(attributeSet, R.styleable.removeOnConfigurationChangedListener));
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Loader {
        private static SparseIntArray IsEnabledMessageCompanion;

        private Loader() {
        }

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            IsEnabledMessageCompanion = sparseIntArray;
            sparseIntArray.append(R.styleable.removeOnNewIntentListener, 1);
            IsEnabledMessageCompanion.append(R.styleable.removeOnContextAvailableListener, 2);
            IsEnabledMessageCompanion.append(R.styleable.setContentView, 3);
            IsEnabledMessageCompanion.append(R.styleable.removeMenuProvider, 4);
            IsEnabledMessageCompanion.append(R.styleable.registerForActivityResult, 5);
            IsEnabledMessageCompanion.append(R.styleable.removeOnUserLeaveHintListener, 6);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityExternalSyntheticLambda0, 7);
            IsEnabledMessageCompanion.append(R.styleable.peekAvailableContext, 9);
            IsEnabledMessageCompanion.append(R.styleable.startIntentSenderForResult, 8);
            IsEnabledMessageCompanion.append(R.styleable.removeOnPictureInPictureModeChangedListener, 11);
            IsEnabledMessageCompanion.append(R.styleable.removeOnTrimMemoryListener, 12);
            IsEnabledMessageCompanion.append(R.styleable.removeOnMultiWindowModeChangedListener, 10);
        }

        static /* synthetic */ void FlutterError(KeyPosition keyPosition, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (IsEnabledMessageCompanion.get(index)) {
                    case 1:
                        if (MotionLayout.ColorUtils) {
                            keyPosition.IsEnabledMessageCompanion = typedArray.getResourceId(index, keyPosition.IsEnabledMessageCompanion);
                            if (keyPosition.IsEnabledMessageCompanion == -1) {
                                keyPosition.FlutterError = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyPosition.FlutterError = typedArray.getString(index);
                        } else {
                            keyPosition.IsEnabledMessageCompanion = typedArray.getResourceId(index, keyPosition.IsEnabledMessageCompanion);
                        }
                        break;
                    case 2:
                        keyPosition.IsEnabledMessage = typedArray.getInt(index, keyPosition.IsEnabledMessage);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            keyPosition.ICustomTabsCallback = typedArray.getString(index);
                        } else {
                            keyPosition.ICustomTabsCallback = Easing.FlutterError[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        keyPosition._BOUNDARY = typedArray.getInteger(index, keyPosition._BOUNDARY);
                        break;
                    case 5:
                        keyPosition.WakelockPlusApiCompanion = typedArray.getInt(index, keyPosition.WakelockPlusApiCompanion);
                        break;
                    case 6:
                        keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArray.getFloat(index, keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        break;
                    case 7:
                        keyPosition.ArtificialStackFrames = typedArray.getFloat(index, keyPosition.ArtificialStackFrames);
                        break;
                    case 8:
                        float f = typedArray.getFloat(index, keyPosition.WakelockPlusApiCodec);
                        keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda1 = f;
                        keyPosition.WakelockPlusApiCodec = f;
                        break;
                    case 9:
                        keyPosition.WakelockPlusApiCompanioncodec2 = typedArray.getInt(index, keyPosition.WakelockPlusApiCompanioncodec2);
                        break;
                    case 10:
                        keyPosition.Messages_gKt = typedArray.getInt(index, keyPosition.Messages_gKt);
                        break;
                    case 11:
                        keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArray.getFloat(index, keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda1);
                        break;
                    case 12:
                        keyPosition.WakelockPlusApiCodec = typedArray.getFloat(index, keyPosition.WakelockPlusApiCodec);
                        break;
                    default:
                        IsEnabledMessageCompanion.get(index);
                        break;
                }
            }
            int i2 = keyPosition.IsEnabledMessage;
        }
    }
}
