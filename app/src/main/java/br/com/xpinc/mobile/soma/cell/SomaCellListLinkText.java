package br.com.xpinc.mobile.soma.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellListLinkTextBinding;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001<B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u000f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R*\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168\u0017@WX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010&\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\u0017\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010'\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R*\u0010.\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0011\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00103\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0011\u001a\u0004\b4\u00100\"\u0004\b5\u00102R*\u00106\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010'\u001a\u0004\b7\u0010)\"\u0004\b8\u0010+R*\u00109\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0011\u001a\u0004\b:\u00100\"\u0004\b;\u00102"}, d2 = {"Lbr/com/xpinc/mobile/soma/cell/SomaCellListLinkText;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "FlutterError", "I", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCellListLinkTextBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCellListLinkTextBinding;", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "getValue", "setValue", "tvLabelColor", "getTvLabelColor", "()I", "setTvLabelColor", "(I)V", "tvValueColor", "getTvValueColor", "setTvValueColor", "textAction", "getTextAction", "setTextAction", "tvActionTextColor", "getTvActionTextColor", "setTvActionTextColor", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellListLinkText extends LinearLayout implements StateComponent {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ViewSomaXpCellListLinkTextBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;
    private StateComponent.State currentState;
    private View currentView;
    private String label;
    private String textAction;
    private int tvActionTextColor;
    private int tvLabelColor;
    private int tvValueColor;
    private String value;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCellListLinkText(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = Messages_gKt + 9;
            ToggleMessageCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.IsEnabledMessageCompanion;
            int i6 = ToggleMessageCompanion + 29;
            Messages_gKt = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 3;
            } else {
                int i8 = 2 % 2;
            }
        }
        if ((i3 & 8) != 0) {
            int i9 = Messages_gKt + 59;
            ToggleMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            i2 = R.style.ToggleMessageCompanion;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCellListLinkText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = R.layout.ICustomTabsCallbackStubProxy;
        this.ColorUtils = R.layout.ICustomTabsServiceDefault;
        ViewSomaXpCellListLinkTextBinding viewSomaXpCellListLinkTextBindingIsEnabledMessageCompanion = ViewSomaXpCellListLinkTextBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpCellListLinkTextBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = viewSomaXpCellListLinkTextBindingIsEnabledMessageCompanion;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        ConstraintLayout constraintLayoutColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        this.currentView = constraintLayoutColorUtilsCompanion;
        this.label = ExtentionsKt.FlutterError(context);
        this.value = ExtentionsKt.FlutterError(context);
        this.textAction = ExtentionsKt.FlutterError(context);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompatApi21Impl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ParcelableVolumeInfo1);
        if (string != null) {
            setLabel(string);
            int i3 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatApi22Impl);
        if (string2 != null) {
            setValue(string2);
            int i4 = 2 % 2;
        }
        setTvValueColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomActionBuilder, 0));
        setTvLabelColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction1, 0));
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatCustomAction);
        if (string3 != null) {
            int i5 = Messages_gKt + 121;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            setTextAction(string3);
            int i7 = ToggleMessageCompanion + 103;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        }
        setTvActionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatActions, 0));
        if (typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatBuilder, 0) == 1) {
            int i10 = ToggleMessageCompanion + 113;
            Messages_gKt = i10 % 128;
            if (i10 % 2 == 0) {
                setCurrentState(StateComponent.State.WakelockPlusApi);
                int i11 = 89 / 0;
            } else {
                setCurrentState(StateComponent.State.WakelockPlusApi);
            }
            int i12 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtilsCompanion();
        int i4 = Messages_gKt + 19;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        removeAllViews();
        r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellListLinkTextBinding.IsEnabledMessageCompanion(android.view.LayoutInflater.from(getContext()), r4);
        r4.IsEnabledMessageCompanion = r1;
        setCurrentView(r1.ColorUtilsCompanion());
        IsEnabledMessageCompanion();
        r1 = br.com.xpinc.mobile.soma.cell.SomaCellListLinkText.Messages_gKt + 9;
        br.com.xpinc.mobile.soma.cell.SomaCellListLinkText.ToggleMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0063, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        removeAllViews();
        setCurrentView(android.view.LayoutInflater.from(getContext()).inflate(r4.ColorUtils, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r1 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if (r1 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r1 == 2) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cell.SomaCellListLinkText.Messages_gKt
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cell.SomaCellListLinkText.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 == 0) goto L1e
            com.xpinc.soma.view.StateComponent$State r1 = r4.getCurrentState()
            int[] r3 = br.com.xpinc.mobile.soma.cell.SomaCellListLinkText.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L64
            goto L2c
        L1e:
            com.xpinc.soma.view.StateComponent$State r1 = r4.getCurrentState()
            int[] r3 = br.com.xpinc.mobile.soma.cell.SomaCellListLinkText.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L64
        L2c:
            if (r1 == r0) goto L3a
            java.lang.Class r0 = r4.getClass()
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            r0.getSimpleName()
            return
        L3a:
            r4.removeAllViews()
            android.content.Context r1 = r4.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r2 = r4
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellListLinkTextBinding r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellListLinkTextBinding.IsEnabledMessageCompanion(r1, r2)
            r4.IsEnabledMessageCompanion = r1
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.ColorUtilsCompanion()
            android.view.View r1 = (android.view.View) r1
            r4.setCurrentView(r1)
            r4.IsEnabledMessageCompanion()
            int r1 = br.com.xpinc.mobile.soma.cell.SomaCellListLinkText.Messages_gKt
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cell.SomaCellListLinkText.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            return
        L64:
            r4.removeAllViews()
            android.content.Context r0 = r4.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = r4.ColorUtils
            r2 = r4
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            android.view.View r0 = r0.inflate(r1, r2)
            r4.setCurrentView(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cell.SomaCellListLinkText.ColorUtilsCompanion():void");
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setText(this.label);
        int i4 = ToggleMessageCompanion + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.value = str;
        this.IsEnabledMessageCompanion.FlutterError.setText(str);
        int i4 = Messages_gKt + 35;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
    }

    public final void setTvLabelColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 77;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            this.tvLabelColor = i;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.setTextColor(this.tvLabelColor);
        } else {
            this.tvLabelColor = i;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.setTextColor(this.tvLabelColor);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setTvValueColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 63;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            this.tvValueColor = i;
            this.IsEnabledMessageCompanion.FlutterError.setTextColor(this.tvValueColor);
            throw null;
        }
        this.tvValueColor = i;
        this.IsEnabledMessageCompanion.FlutterError.setTextColor(this.tvValueColor);
        int i4 = ToggleMessageCompanion + 75;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setTextAction(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.textAction = str;
        this.IsEnabledMessageCompanion.IsEnabledMessage.setText(this.textAction);
        int i4 = Messages_gKt + 119;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTvActionTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 21;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.tvActionTextColor = i;
        this.IsEnabledMessageCompanion.IsEnabledMessage.setTextColor(this.tvActionTextColor);
        int i5 = ToggleMessageCompanion + 23;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        setLabel(this.label);
        setValue(this.value);
        setTvLabelColor(this.tvLabelColor);
        setTvValueColor(this.tvValueColor);
        setTextAction(this.textAction);
        setTvActionTextColor(this.tvActionTextColor);
        int i4 = ToggleMessageCompanion + 117;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cell/SomaCellListLinkText$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            throw null;
        }
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 89;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 75;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 90 / 0;
        }
        return str;
    }

    public final int getTvValueColor() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 119;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.tvValueColor;
        int i6 = i2 + 93;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 99 / 0;
        }
        return i5;
    }

    public final int getTvLabelColor() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 63;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.tvLabelColor;
        int i6 = i2 + 119;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getTvActionTextColor() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tvActionTextColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTextAction() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 103;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.textAction;
        int i5 = i2 + 11;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        if (i3 == 0) {
            int i4 = 58 / 0;
        }
        return str;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        View view = this.currentView;
        int i5 = i3 + 7;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return view;
        }
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 69;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i2 + 31;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellListLinkText(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellListLinkText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
                int i = IsEnabledMessage + 61;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = ColorUtilsCompanion + 19;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellListLinkText(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ColorUtilsCompanion + 105;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 25 / 0;
        }
    }
}
