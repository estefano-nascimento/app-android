package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayoutStates {
    private final ConstraintLayout ColorUtils;
    ConstraintSet FlutterError;
    int IsEnabledMessageCompanion = -1;
    int IsEnabledMessage = -1;
    private SparseArray<State> WakelockPlusApiCompanion = new SparseArray<>();
    private SparseArray<ConstraintSet> ToggleMessageCompanion = new SparseArray<>();
    ConstraintsChangedListener ColorUtilsCompanion = null;

    /* JADX WARN: Removed duplicated region for block: B:107:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    ConstraintLayoutStates(android.content.Context r10, androidx.constraintlayout.widget.ConstraintLayout r11, int r12) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayoutStates.<init>(android.content.Context, androidx.constraintlayout.widget.ConstraintLayout, int):void");
    }

    public final void IsEnabledMessageCompanion(int i, float f, float f2) {
        ConstraintSet constraintSet;
        State stateValueAt;
        int iColorUtilsCompanion;
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 == i) {
            if (i == -1) {
                stateValueAt = this.WakelockPlusApiCompanion.valueAt(0);
            } else {
                stateValueAt = this.WakelockPlusApiCompanion.get(i2);
            }
            if ((this.IsEnabledMessage == -1 || !stateValueAt.ColorUtilsCompanion.get(this.IsEnabledMessage).ColorUtils(f, f2)) && this.IsEnabledMessage != (iColorUtilsCompanion = stateValueAt.ColorUtilsCompanion(f, f2))) {
                ConstraintSet constraintSet2 = iColorUtilsCompanion == -1 ? this.FlutterError : stateValueAt.ColorUtilsCompanion.get(iColorUtilsCompanion).IsEnabledMessage;
                if (iColorUtilsCompanion == -1) {
                    int i3 = stateValueAt.ColorUtils;
                } else {
                    int i4 = stateValueAt.ColorUtilsCompanion.get(iColorUtilsCompanion).ColorUtils;
                }
                if (constraintSet2 == null) {
                    return;
                }
                this.IsEnabledMessage = iColorUtilsCompanion;
                constraintSet2.IsEnabledMessageCompanion(this.ColorUtils);
                return;
            }
            return;
        }
        this.IsEnabledMessageCompanion = i;
        State state = this.WakelockPlusApiCompanion.get(i);
        int iColorUtilsCompanion2 = state.ColorUtilsCompanion(f, f2);
        if (iColorUtilsCompanion2 == -1) {
            constraintSet = state.IsEnabledMessage;
        } else {
            constraintSet = state.ColorUtilsCompanion.get(iColorUtilsCompanion2).IsEnabledMessage;
        }
        if (iColorUtilsCompanion2 == -1) {
            int i5 = state.ColorUtils;
        } else {
            int i6 = state.ColorUtilsCompanion.get(iColorUtilsCompanion2).ColorUtils;
        }
        if (constraintSet == null) {
            return;
        }
        this.IsEnabledMessage = iColorUtilsCompanion2;
        constraintSet.IsEnabledMessageCompanion(this.ColorUtils);
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class State {
        int ColorUtils;
        ArrayList<Variant> ColorUtilsCompanion = new ArrayList<>();
        ConstraintSet IsEnabledMessage;
        int IsEnabledMessageCompanion;

        public State(Context context, XmlPullParser xmlPullParser) {
            this.ColorUtils = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.ContextAwareKtwithContextAvailable2listener1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ActivityResultCompanionCREATOR1) {
                    this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getResourceId(index, this.IsEnabledMessageCompanion);
                } else if (index == R.styleable.getResultCode) {
                    this.ColorUtils = typedArrayObtainStyledAttributes.getResourceId(index, this.ColorUtils);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.ColorUtils);
                    context.getResources().getResourceName(this.ColorUtils);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.IsEnabledMessage = constraintSet;
                        constraintSet.ColorUtils((ConstraintLayout) LayoutInflater.from(context).inflate(this.ColorUtils, (ViewGroup) null));
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public final int ColorUtilsCompanion(float f, float f2) {
            for (int i = 0; i < this.ColorUtilsCompanion.size(); i++) {
                if (this.ColorUtilsCompanion.get(i).ColorUtils(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Variant {
        int ColorUtils;
        float ColorUtilsCompanion;
        float FlutterError;
        ConstraintSet IsEnabledMessage;
        float IsEnabledMessageCompanion;
        float Messages_gKt;

        public Variant(Context context, XmlPullParser xmlPullParser) {
            this.Messages_gKt = Float.NaN;
            this.IsEnabledMessageCompanion = Float.NaN;
            this.ColorUtilsCompanion = Float.NaN;
            this.FlutterError = Float.NaN;
            this.ColorUtils = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.IntentSenderRequestCompanionCREATOR1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.PickVisualMediaRequestBuilder) {
                    this.ColorUtils = typedArrayObtainStyledAttributes.getResourceId(index, this.ColorUtils);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.ColorUtils);
                    context.getResources().getResourceName(this.ColorUtils);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.IsEnabledMessage = constraintSet;
                        constraintSet.ColorUtils((ConstraintLayout) LayoutInflater.from(context).inflate(this.ColorUtils, (ViewGroup) null));
                    }
                } else if (index == R.styleable.PickVisualMediaRequest) {
                    this.FlutterError = typedArrayObtainStyledAttributes.getDimension(index, this.FlutterError);
                } else if (index == R.styleable.ActivityResultContract) {
                    this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getDimension(index, this.IsEnabledMessageCompanion);
                } else if (index == R.styleable.PickVisualMediaRequestKt) {
                    this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getDimension(index, this.ColorUtilsCompanion);
                } else if (index == R.styleable.ActivityResultContractsCaptureVideo) {
                    this.Messages_gKt = typedArrayObtainStyledAttributes.getDimension(index, this.Messages_gKt);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        final boolean ColorUtils(float f, float f2) {
            if (!Float.isNaN(this.Messages_gKt) && f < this.Messages_gKt) {
                return false;
            }
            if (!Float.isNaN(this.IsEnabledMessageCompanion) && f2 < this.IsEnabledMessageCompanion) {
                return false;
            }
            if (Float.isNaN(this.ColorUtilsCompanion) || f <= this.ColorUtilsCompanion) {
                return Float.isNaN(this.FlutterError) || f2 <= this.FlutterError;
            }
            return false;
        }
    }
}
