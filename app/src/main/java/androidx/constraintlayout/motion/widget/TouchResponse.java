package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.R;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes2.dex */
class TouchResponse {
    float ArtificialStackFrames;
    float CoroutineDebuggingKt;
    float FlutterError;
    float ICustomTabsCallbackDefault;
    private int ICustomTabsCallbackStub;
    private int ICustomTabsServiceDefault;
    float IsEnabledMessage;
    int IsEnabledMessageCompanion;
    int Messages_gKt;
    float ToggleMessage;
    float ToggleMessageCompanion;
    float WakelockPlusApi;
    int WakelockPlusApiCodec;
    float WakelockPlusApiCompanion;
    int WakelockPlusApiCompanionExternalSyntheticLambda0;
    final MotionLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    boolean WakelockPlusApiCompanioncodec2;
    float _BOUNDARY;
    int _CREATION;
    private static final float[][] ICustomTabsCallbackStubProxy = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final float[][] ICustomTabsCallback = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};
    boolean ColorUtilsCompanion = false;
    float[] ColorUtils = new float[2];

    TouchResponse(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.ICustomTabsCallbackStub = 0;
        this.ICustomTabsServiceDefault = 0;
        this.WakelockPlusApiCodec = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        this._CREATION = -1;
        this.Messages_gKt = -1;
        this.ICustomTabsCallbackDefault = 0.5f;
        this.ArtificialStackFrames = 0.5f;
        this.CoroutineDebuggingKt = 0.0f;
        this._BOUNDARY = 1.0f;
        this.WakelockPlusApi = 4.0f;
        this.WakelockPlusApiCompanion = 1.2f;
        this.WakelockPlusApiCompanioncodec2 = true;
        this.FlutterError = 1.0f;
        this.IsEnabledMessageCompanion = 0;
        this.IsEnabledMessage = 10.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = motionLayout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.PredictiveBackHandlerKtPredictiveBackHandler31);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.ReportDrawnKtReportDrawnAfter2) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getResourceId(index, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            } else if (index == R.styleable.ReportDrawnKtReportDrawnAfter11) {
                int i2 = typedArrayObtainStyledAttributes.getInt(index, this.ICustomTabsCallbackStub);
                this.ICustomTabsCallbackStub = i2;
                float[] fArr = ICustomTabsCallbackStubProxy[i2];
                this.ArtificialStackFrames = fArr[0];
                this.ICustomTabsCallbackDefault = fArr[1];
            } else if (index == R.styleable.PredictiveBackHandlerKtPredictiveBackHandler4) {
                int i3 = typedArrayObtainStyledAttributes.getInt(index, this.ICustomTabsServiceDefault);
                this.ICustomTabsServiceDefault = i3;
                float[] fArr2 = ICustomTabsCallback[i3];
                this.CoroutineDebuggingKt = fArr2[0];
                this._BOUNDARY = fArr2[1];
            } else if (index == R.styleable.ReportDrawnKtReportDrawn1) {
                this.WakelockPlusApi = typedArrayObtainStyledAttributes.getFloat(index, this.WakelockPlusApi);
            } else if (index == R.styleable.ReportDrawnKtReportDrawn2) {
                this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getFloat(index, this.WakelockPlusApiCompanion);
            } else if (index == R.styleable.ReportDrawnCompositionobserveReporter1) {
                this.WakelockPlusApiCompanioncodec2 = typedArrayObtainStyledAttributes.getBoolean(index, this.WakelockPlusApiCompanioncodec2);
            } else if (index == R.styleable.ReportDrawnComposition) {
                this.FlutterError = typedArrayObtainStyledAttributes.getFloat(index, this.FlutterError);
            } else if (index == R.styleable.ReportDrawnCompositioncheckReporter1) {
                this.IsEnabledMessage = typedArrayObtainStyledAttributes.getFloat(index, this.IsEnabledMessage);
            } else if (index == R.styleable.ReportDrawnKtReportDrawnWhen11) {
                this._CREATION = typedArrayObtainStyledAttributes.getResourceId(index, this._CREATION);
            } else if (index == R.styleable.ReportDrawnKt) {
                this.WakelockPlusApiCodec = typedArrayObtainStyledAttributes.getInt(index, this.WakelockPlusApiCodec);
            } else if (index == R.styleable.ReportDrawnCompositionsnapshotStateObserver1) {
                this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == R.styleable.PredictiveBackHandlerKtPredictiveBackHandler31invokeinlinedonDispose1) {
                this.Messages_gKt = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void ColorUtilsCompanion(boolean z) {
        if (z) {
            float[][] fArr = ICustomTabsCallback;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = ICustomTabsCallbackStubProxy;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = ICustomTabsCallback;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = ICustomTabsCallbackStubProxy;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = ICustomTabsCallbackStubProxy[this.ICustomTabsCallbackStub];
        this.ArtificialStackFrames = fArr5[0];
        this.ICustomTabsCallbackDefault = fArr5[1];
        float[] fArr6 = ICustomTabsCallback[this.ICustomTabsServiceDefault];
        this.CoroutineDebuggingKt = fArr6[0];
        this._BOUNDARY = fArr6[1];
    }

    final void IsEnabledMessageCompanion() {
        View viewFindViewById;
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i != -1) {
            viewFindViewById = this.WakelockPlusApiCompanionExternalSyntheticLambda1.findViewById(i);
            if (viewFindViewById == null) {
                Debug.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1.getContext(), this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: androidx.constraintlayout.motion.widget.TouchResponse.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return false;
                }
            });
            nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: androidx.constraintlayout.motion.widget.TouchResponse.2
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public final void FlutterError(NestedScrollView nestedScrollView2, int i2, int i3, int i4, int i5) {
                }
            });
        }
    }

    final RectF FlutterError(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i = this._CREATION;
        if (i == -1 || (viewFindViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.CoroutineDebuggingKt);
        sb.append(" , ");
        sb.append(this._BOUNDARY);
        return sb.toString();
    }
}
