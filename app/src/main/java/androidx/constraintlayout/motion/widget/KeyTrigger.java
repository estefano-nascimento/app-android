package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.R;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class KeyTrigger extends Key {
    Method ArtificialStackFrames;
    Method Messages_gKt;
    float WakelockPlusApiCompanionExternalSyntheticLambda0;
    Method WakelockPlusApiCompanioncodec2;
    private int IEngagementSignalsCallbackDefault = -1;
    String WakelockPlusApiCompanion = null;
    int ICustomTabsCallbackStubProxy = ColorUtils;
    String CoroutineDebuggingKt = null;
    String _BOUNDARY = null;
    int ICustomTabsCallback_Parcel = ColorUtils;
    int ICustomTabsServiceDefault = ColorUtils;
    View ICustomTabsCallbackStub = null;
    float ICustomTabsService = 0.1f;
    boolean ToggleMessageCompanion = true;
    boolean WakelockPlusApiCodec = true;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
    float _CREATION = Float.NaN;
    boolean ICustomTabsCallbackDefault = false;
    RectF WakelockPlusApi = new RectF();
    RectF ICustomTabsCallback = new RectF();

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void FlutterError(HashMap<String, SplineSet> map) {
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void IsEnabledMessageCompanion(HashSet<String> hashSet) {
    }

    public KeyTrigger() {
        this.ToggleMessage = 5;
        this.ColorUtilsCompanion = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public final void ColorUtils(Context context, AttributeSet attributeSet) {
        Loader.IsEnabledMessage(this, context.obtainStyledAttributes(attributeSet, R.styleable.ComponentActivityfullyDrawnReporter2));
    }

    static void IsEnabledMessageCompanion(RectF rectF, View view, boolean z) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z) {
            view.getMatrix().mapRect(rectF);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Loader {
        private static SparseIntArray IsEnabledMessageCompanion;

        private Loader() {
        }

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            IsEnabledMessageCompanion = sparseIntArray;
            sparseIntArray.append(R.styleable.ComponentActivitydefaultViewModelProviderFactory2, 8);
            IsEnabledMessageCompanion.append(R.styleable.r8lambdaKrBLxNpMJdSxVU3Lsj65hn0UyA, 4);
            IsEnabledMessageCompanion.append(R.styleable.ComponentDialog, 1);
            IsEnabledMessageCompanion.append(R.styleable.onStart, 2);
            IsEnabledMessageCompanion.append(R.styleable.onBackPressedDispatcherlambda1, 7);
            IsEnabledMessageCompanion.append(R.styleable.ComponentDialogExternalSyntheticApiModelOutline0, 6);
            IsEnabledMessageCompanion.append(R.styleable.ComponentDialogExternalSyntheticLambda1, 5);
            IsEnabledMessageCompanion.append(R.styleable.ComponentActivityonBackPressedDispatcher2ExternalSyntheticLambda1, 9);
            IsEnabledMessageCompanion.append(R.styleable.getLifecycleRegistry, 10);
            IsEnabledMessageCompanion.append(R.styleable.EdgeToEdge, 11);
        }

        public static void IsEnabledMessage(KeyTrigger keyTrigger, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (IsEnabledMessageCompanion.get(index)) {
                    case 1:
                        keyTrigger.CoroutineDebuggingKt = typedArray.getString(index);
                        continue;
                        break;
                    case 2:
                        keyTrigger._BOUNDARY = typedArray.getString(index);
                        continue;
                        break;
                    case 4:
                        keyTrigger.WakelockPlusApiCompanion = typedArray.getString(index);
                        continue;
                        break;
                    case 5:
                        keyTrigger.ICustomTabsService = typedArray.getFloat(index, keyTrigger.ICustomTabsService);
                        continue;
                        break;
                    case 6:
                        keyTrigger.ICustomTabsCallback_Parcel = typedArray.getResourceId(index, keyTrigger.ICustomTabsCallback_Parcel);
                        continue;
                        break;
                    case 7:
                        if (MotionLayout.ColorUtils) {
                            keyTrigger.IsEnabledMessageCompanion = typedArray.getResourceId(index, keyTrigger.IsEnabledMessageCompanion);
                            if (keyTrigger.IsEnabledMessageCompanion == -1) {
                                keyTrigger.FlutterError = typedArray.getString(index);
                            } else {
                                continue;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyTrigger.FlutterError = typedArray.getString(index);
                        } else {
                            keyTrigger.IsEnabledMessageCompanion = typedArray.getResourceId(index, keyTrigger.IsEnabledMessageCompanion);
                        }
                        break;
                    case 8:
                        keyTrigger.IsEnabledMessage = typedArray.getInteger(index, keyTrigger.IsEnabledMessage);
                        keyTrigger._CREATION = (keyTrigger.IsEnabledMessage + 0.5f) / 100.0f;
                        continue;
                        break;
                    case 9:
                        keyTrigger.ICustomTabsServiceDefault = typedArray.getResourceId(index, keyTrigger.ICustomTabsServiceDefault);
                        continue;
                        break;
                    case 10:
                        keyTrigger.ICustomTabsCallbackDefault = typedArray.getBoolean(index, keyTrigger.ICustomTabsCallbackDefault);
                        continue;
                        break;
                    case 11:
                        keyTrigger.ICustomTabsCallbackStubProxy = typedArray.getResourceId(index, keyTrigger.ICustomTabsCallbackStubProxy);
                        break;
                }
                IsEnabledMessageCompanion.get(index);
            }
        }
    }
}
