package br.com.xpinc.mobile.soma.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleBinding;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0001KB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R*\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0017@WX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010(\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\u0019\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010)\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R*\u00100\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0016\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u00105\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0016\u001a\u0004\b6\u00102\"\u0004\b7\u00104R*\u00108\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0016\u001a\u0004\b9\u00102\"\u0004\b:\u00104R*\u0010;\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0016\u001a\u0004\b<\u00102\"\u0004\b=\u00104R*\u0010>\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0016\u001a\u0004\b?\u00102\"\u0004\b@\u00104R*\u0010A\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010\u0016\u001a\u0004\bB\u00102\"\u0004\bC\u00104R.\u0010E\u001a\u0004\u0018\u00010D2\b\u0010\u0019\u001a\u0004\u0018\u00010D8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J"}, d2 = {"Lbr/com/xpinc/mobile/soma/cell/SomaXpHotArticle;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCellHotArticleBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCellHotArticleBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCellHotArticleSkeletonBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCellHotArticleSkeletonBinding;", "I", "IsEnabledMessage", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "", "label", "Ljava/lang/CharSequence;", "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", "getValue", "setValue", "tvLabelColor", "getTvLabelColor", "()I", "setTvLabelColor", "(I)V", "tvValueColor", "getTvValueColor", "setTvValueColor", "layoutBackgroundColor", "getLayoutBackgroundColor", "setLayoutBackgroundColor", "skeletonBackground", "getSkeletonBackground", "setSkeletonBackground", "valueLinesCount", "getValueLinesCount", "setValueLinesCount", "labelLinesCount", "getLabelLinesCount", "setLabelLinesCount", "Landroid/graphics/drawable/Drawable;", "skeletonDrawable", "Landroid/graphics/drawable/Drawable;", "getSkeletonDrawable", "()Landroid/graphics/drawable/Drawable;", "setSkeletonDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpHotArticle extends LinearLayout implements StateComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ViewSomaXpCellHotArticleBinding FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ViewSomaXpCellHotArticleSkeletonBinding ColorUtils;
    private StateComponent.State currentState;
    private View currentView;
    private CharSequence label;
    private int labelLinesCount;
    private int layoutBackgroundColor;
    private int skeletonBackground;
    private Drawable skeletonDrawable;
    private int tvLabelColor;
    private int tvValueColor;
    private CharSequence value;
    private int valueLinesCount;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpHotArticle(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i3 & 2) != 0) {
            int i4 = ToggleMessageCompanion + 99;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.IsEnabledMessage;
            int i5 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i6 = WakelockPlusApi + 29;
            ToggleMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = R.style.Messages_gKt;
                obj.hashCode();
                throw null;
            }
            i2 = R.style.Messages_gKt;
            int i8 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpHotArticle(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpCellHotArticleBinding viewSomaXpCellHotArticleBindingIsEnabledMessage = ViewSomaXpCellHotArticleBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpCellHotArticleBindingIsEnabledMessage, "");
        this.FlutterError = viewSomaXpCellHotArticleBindingIsEnabledMessage;
        this.ColorUtilsCompanion = R.layout.CoroutineDebuggingKt;
        this.IsEnabledMessage = R.layout.ICustomTabsCallback_Parcel;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessageCompanion, "");
        this.currentView = constraintLayoutIsEnabledMessageCompanion;
        this.label = ExtentionsKt.FlutterError(context);
        this.value = ExtentionsKt.FlutterError(context);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItem, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatQueueItem1);
        if (string != null) {
            setLabel(string);
            int i3 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompat);
        if (string2 != null) {
            int i4 = WakelockPlusApi + 81;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            setValue(string2);
            int i6 = 2 % 2;
        }
        setTvValueColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatToken1, 0));
        setTvLabelColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ParcelableVolumeInfo, 0));
        setLabelLinesCount(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaSessionCompatToken, 0));
        setValueLinesCount(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaSessionCompatResultReceiverWrapper1, 0));
        setLayoutBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatRegistrationCallback, 0));
        setSkeletonDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaSessionCompatResultReceiverWrapper));
        if (typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompat1, 0) == 1) {
            int i7 = ToggleMessageCompanion + 75;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 == 0) {
                setCurrentState(StateComponent.State.WakelockPlusApi);
                throw null;
            }
            setCurrentState(StateComponent.State.WakelockPlusApi);
            int i8 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtils();
        int i4 = WakelockPlusApi + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ColorUtils() {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i2 == 1) {
            removeAllViews();
            setCurrentView(LayoutInflater.from(getContext()).inflate(this.IsEnabledMessage, this));
            this.FlutterError = ViewSomaXpCellHotArticleBinding.IsEnabledMessageCompanion(getCurrentView());
            FlutterError();
            int i3 = WakelockPlusApi + 97;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        int i5 = ToggleMessageCompanion;
        int i6 = i5 + 83;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
        if (i2 == 2) {
            removeAllViews();
            setCurrentView(LayoutInflater.from(getContext()).inflate(this.ColorUtilsCompanion, this));
            this.ColorUtils = ViewSomaXpCellHotArticleSkeletonBinding.ColorUtilsCompanion(getCurrentView());
            ColorUtilsCompanion();
            return;
        }
        int i8 = i5 + 55;
        WakelockPlusApi = i8 % 128;
        if (i8 % 2 != 0) {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        } else {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            int i9 = 74 / 0;
        }
    }

    public final void setLabel(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(charSequence, "");
            this.label = charSequence;
            this.FlutterError.IsEnabledMessageCompanion.setText(this.label);
        } else {
            Intrinsics.checkNotNullParameter(charSequence, "");
            this.label = charSequence;
            this.FlutterError.IsEnabledMessageCompanion.setText(this.label);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setValue(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(charSequence, "");
        this.value = charSequence;
        this.FlutterError.ColorUtils.setText(charSequence);
        int i4 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
    }

    public final void setTvLabelColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 81;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            this.tvLabelColor = i;
            this.FlutterError.IsEnabledMessageCompanion.setTextColor(this.tvLabelColor);
        } else {
            this.tvLabelColor = i;
            this.FlutterError.IsEnabledMessageCompanion.setTextColor(this.tvLabelColor);
            int i4 = 23 / 0;
        }
    }

    public final void setTvValueColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 79;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        this.tvValueColor = i;
        this.FlutterError.ColorUtils.setTextColor(this.tvValueColor);
        int i5 = ToggleMessageCompanion + 57;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setLayoutBackgroundColor(int i) {
        int i2 = 2 % 2;
        this.layoutBackgroundColor = i;
        this.FlutterError.ColorUtilsCompanion.getBackground().setColorFilter(new PorterDuffColorFilter(this.layoutBackgroundColor, PorterDuff.Mode.SRC_IN));
        int i3 = WakelockPlusApi + 3;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[PHI: r1
      0x001f: PHI (r1v5 br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding) = 
      (r1v4 br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding)
      (r1v8 br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding)
     binds: [B:8:0x001d, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSkeletonBackground(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cell.SomaXpHotArticle.WakelockPlusApi
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cell.SomaXpHotArticle.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L19
            r4.skeletonBackground = r5
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding r1 = r4.ColorUtils
            r2 = 22
            int r2 = r2 / 0
            if (r1 == 0) goto L47
            goto L1f
        L19:
            r4.skeletonBackground = r5
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding r1 = r4.ColorUtils
            if (r1 == 0) goto L47
        L1f:
            com.facebook.shimmer.ShimmerFrameLayout r1 = r1.IsEnabledMessage
            if (r1 == 0) goto L47
            int r2 = br.com.xpinc.mobile.soma.cell.SomaXpHotArticle.WakelockPlusApi
            int r2 = r2 + 11
            int r3 = r2 % 128
            br.com.xpinc.mobile.soma.cell.SomaXpHotArticle.ToggleMessageCompanion = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L3a
            android.content.Context r2 = r4.getContext()
            android.graphics.drawable.Drawable r5 = androidx.core.content.ContextCompat.getDrawable(r2, r5)
            r1.setBackground(r5)
            goto L47
        L3a:
            android.content.Context r0 = r4.getContext()
            android.graphics.drawable.Drawable r5 = androidx.core.content.ContextCompat.getDrawable(r0, r5)
            r1.setBackground(r5)
            r5 = 0
            throw r5
        L47:
            int r5 = br.com.xpinc.mobile.soma.cell.SomaXpHotArticle.ToggleMessageCompanion
            int r5 = r5 + 57
            int r1 = r5 % 128
            br.com.xpinc.mobile.soma.cell.SomaXpHotArticle.WakelockPlusApi = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L56
            r5 = 34
            int r5 = r5 / 0
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cell.SomaXpHotArticle.setSkeletonBackground(int):void");
    }

    public final void setValueLinesCount(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion;
        int i4 = i3 + 95;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        this.valueLinesCount = i;
        if (i > 0) {
            int i6 = i3 + 33;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            this.FlutterError.ColorUtils.setMaxLines(i);
            this.FlutterError.ColorUtils.setMinLines(i);
            int i8 = WakelockPlusApi + 27;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    public final void setLabelLinesCount(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi;
        int i4 = i3 + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.labelLinesCount = i;
        if (i > 0) {
            int i6 = i3 + 53;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            this.FlutterError.IsEnabledMessageCompanion.setMaxLines(i);
            this.FlutterError.IsEnabledMessageCompanion.setMinLines(i);
        }
        int i8 = WakelockPlusApi + 43;
        ToggleMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
    }

    public final void setSkeletonDrawable(Drawable drawable) {
        ShimmerFrameLayout shimmerFrameLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.skeletonDrawable = drawable;
        ViewSomaXpCellHotArticleSkeletonBinding viewSomaXpCellHotArticleSkeletonBinding = this.ColorUtils;
        if (viewSomaXpCellHotArticleSkeletonBinding == null || (shimmerFrameLayout = viewSomaXpCellHotArticleSkeletonBinding.IsEnabledMessage) == null) {
            return;
        }
        int i4 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        shimmerFrameLayout.setBackground(drawable);
        int i6 = WakelockPlusApi + 23;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        setLabel(this.label);
        setValue(this.value);
        setTvLabelColor(this.tvLabelColor);
        setTvValueColor(this.tvValueColor);
        setLayoutBackgroundColor(this.layoutBackgroundColor);
        setLabelLinesCount(this.labelLinesCount);
        setValueLinesCount(this.labelLinesCount);
        int i4 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 65 / 0;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            setSkeletonDrawable(this.skeletonDrawable);
        } else {
            setSkeletonDrawable(this.skeletonDrawable);
            int i3 = 37 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cell/SomaXpHotArticle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 != 0) {
            throw null;
        }
    }

    public final int getValueLinesCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 1;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.valueLinesCount;
        int i6 = i2 + 47;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final CharSequence getValue() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        throw null;
    }

    public final int getTvValueColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 121;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.tvValueColor;
        int i6 = i2 + 11;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getTvLabelColor() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 9;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.tvLabelColor;
        int i5 = i2 + 61;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final Drawable getSkeletonDrawable() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Drawable drawable = this.skeletonDrawable;
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
        return drawable;
    }

    public final int getSkeletonBackground() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.skeletonBackground;
        int i5 = i3 + 39;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return i4;
    }

    public final int getLayoutBackgroundColor() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 59;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.layoutBackgroundColor;
        int i6 = i2 + 115;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getLabelLinesCount() {
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion;
        int i4 = i3 + 73;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.labelLinesCount;
            int i5 = 53 / 0;
        } else {
            i = this.labelLinesCount;
        }
        int i6 = i3 + 53;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 7 / 0;
        }
        return i;
    }

    public final CharSequence getLabel() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CharSequence charSequence = this.label;
        int i4 = i3 + 29;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return charSequence;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        View view = this.currentView;
        int i4 = i3 + 91;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return view;
        }
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i3 + 67;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return state;
        }
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpHotArticle(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpHotArticle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
                int i = ColorUtilsCompanion + 115;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
                int i3 = ColorUtils + 13;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpHotArticle(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ToggleMessage + 9;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
