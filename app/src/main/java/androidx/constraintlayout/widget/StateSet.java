package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes2.dex */
public class StateSet {
    int FlutterError;
    int IsEnabledMessage = -1;
    int ColorUtils = -1;
    public SparseArray<State> IsEnabledMessageCompanion = new SparseArray<>();
    private SparseArray<ConstraintSet> ColorUtilsCompanion = new SparseArray<>();
    private ConstraintsChangedListener Messages_gKt = null;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public StateSet(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public final int IsEnabledMessage(int i, float f, float f2) {
        State stateValueAt;
        int iIsEnabledMessage;
        if (-1 != i) {
            State state = this.IsEnabledMessageCompanion.get(i);
            if (state == null) {
                return -1;
            }
            int iIsEnabledMessage2 = state.IsEnabledMessage(-1.0f, -1.0f);
            return iIsEnabledMessage2 == -1 ? state.IsEnabledMessage : state.ColorUtilsCompanion.get(iIsEnabledMessage2).ColorUtils;
        }
        if (i == -1) {
            stateValueAt = this.IsEnabledMessageCompanion.valueAt(0);
        } else {
            stateValueAt = this.IsEnabledMessageCompanion.get(this.IsEnabledMessage);
        }
        if (stateValueAt == null) {
            return -1;
        }
        if ((this.ColorUtils == -1 || !stateValueAt.ColorUtilsCompanion.get(-1).ColorUtils(-1.0f, -1.0f)) && -1 != (iIsEnabledMessage = stateValueAt.IsEnabledMessage(-1.0f, -1.0f))) {
            return iIsEnabledMessage == -1 ? stateValueAt.IsEnabledMessage : stateValueAt.ColorUtilsCompanion.get(iIsEnabledMessage).ColorUtils;
        }
        return -1;
    }

    public static class State {
        public ArrayList<Variant> ColorUtilsCompanion = new ArrayList<>();
        boolean FlutterError;
        public int IsEnabledMessage;
        int IsEnabledMessageCompanion;

        public State(Context context, XmlPullParser xmlPullParser) {
            this.IsEnabledMessage = -1;
            this.FlutterError = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.ContextAwareKtwithContextAvailable2listener1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ActivityResultCompanionCREATOR1) {
                    this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getResourceId(index, this.IsEnabledMessageCompanion);
                } else if (index == R.styleable.getResultCode) {
                    this.IsEnabledMessage = typedArrayObtainStyledAttributes.getResourceId(index, this.IsEnabledMessage);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.IsEnabledMessage);
                    context.getResources().getResourceName(this.IsEnabledMessage);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        this.FlutterError = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public final int IsEnabledMessage(float f, float f2) {
            for (int i = 0; i < this.ColorUtilsCompanion.size(); i++) {
                if (this.ColorUtilsCompanion.get(i).ColorUtils(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    public static class Variant {
        public int ColorUtils;
        float ColorUtilsCompanion;
        float FlutterError;
        float IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        float ToggleMessage;

        public Variant(Context context, XmlPullParser xmlPullParser) {
            this.ToggleMessage = Float.NaN;
            this.FlutterError = Float.NaN;
            this.IsEnabledMessage = Float.NaN;
            this.ColorUtilsCompanion = Float.NaN;
            this.ColorUtils = -1;
            this.IsEnabledMessageCompanion = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.IntentSenderRequestCompanionCREATOR1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.PickVisualMediaRequestBuilder) {
                    this.ColorUtils = typedArrayObtainStyledAttributes.getResourceId(index, this.ColorUtils);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.ColorUtils);
                    context.getResources().getResourceName(this.ColorUtils);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        this.IsEnabledMessageCompanion = true;
                    }
                } else if (index == R.styleable.PickVisualMediaRequest) {
                    this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getDimension(index, this.ColorUtilsCompanion);
                } else if (index == R.styleable.ActivityResultContract) {
                    this.FlutterError = typedArrayObtainStyledAttributes.getDimension(index, this.FlutterError);
                } else if (index == R.styleable.PickVisualMediaRequestKt) {
                    this.IsEnabledMessage = typedArrayObtainStyledAttributes.getDimension(index, this.IsEnabledMessage);
                } else if (index == R.styleable.ActivityResultContractsCaptureVideo) {
                    this.ToggleMessage = typedArrayObtainStyledAttributes.getDimension(index, this.ToggleMessage);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public final boolean ColorUtils(float f, float f2) {
            if (!Float.isNaN(this.ToggleMessage) && f < this.ToggleMessage) {
                return false;
            }
            if (!Float.isNaN(this.FlutterError) && f2 < this.FlutterError) {
                return false;
            }
            if (Float.isNaN(this.IsEnabledMessage) || f <= this.IsEnabledMessage) {
                return Float.isNaN(this.ColorUtilsCompanion) || f2 <= this.ColorUtilsCompanion;
            }
            return false;
        }
    }
}
