package br.com.xpinc.stock.widget.xpviewcomponents.textview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.databinding.BindingAdapter;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.ComponentTwoLineTickerItemBinding;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0010R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XpTwoLineItemView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "value", "", "setTitle", "(Ljava/lang/String;)V", "resId", "(Ljava/lang/Integer;)V", "IsEnabledMessage", "()Ljava/lang/String;", "setDescription", "setDescriptionColor", "setTitleColor", "Lbr/com/xpinc/stock/widget/databinding/ComponentTwoLineTickerItemBinding;", "ColorUtils", "Lbr/com/xpinc/stock/widget/databinding/ComponentTwoLineTickerItemBinding;", "IsEnabledMessageCompanion", "FlutterError", "I", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpTwoLineItemView extends FrameLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ComponentTwoLineTickerItemBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;
    private int FlutterError;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XpTwoLineItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = WakelockPlusApiCompanion + 115;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i4 = ToggleMessage + 75;
            WakelockPlusApiCompanion = i4 % 128;
            i = i4 % 2 != 0 ? 1 : 0;
            int i5 = 2 % 2;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XpTwoLineItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ComponentTwoLineTickerItemBinding componentTwoLineTickerItemBindingIsEnabledMessageCompanion = ComponentTwoLineTickerItemBinding.IsEnabledMessageCompanion(ExtentionsKt.ColorUtils(context), this);
        Intrinsics.checkNotNullExpressionValue(componentTwoLineTickerItemBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = componentTwoLineTickerItemBindingIsEnabledMessageCompanion;
        this.FlutterError = -1;
        this.IsEnabledMessage = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AnimatorRes, i, i);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        try {
            setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.AnyRes));
            setDescription(typedArrayObtainStyledAttributes.getString(R.styleable.AnimRes));
            int color = typedArrayObtainStyledAttributes.getColor(R.styleable.AnyThread, ViewExtensionsKt.FlutterError(context, R.attr.WakelockPlusApiCodec));
            int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultContractsTakePicturePreview, ViewExtensionsKt.FlutterError(context, android.R.attr.textColorPrimary));
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.setTextColor(color);
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setTextColor(color2);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setTitle(String value) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {value};
        if (!((Boolean) KotlinExtensionsKt.ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue()) {
            return;
        }
        int i4 = WakelockPlusApiCompanion + 125;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setText(value);
    }

    public final void setTitle(Integer resId) {
        String string;
        int i = 2 % 2;
        if (!KotlinExtensionsKt.ColorUtilsCompanion(resId)) {
            Context context = getContext();
            Intrinsics.checkNotNull(resId);
            string = context.getString(resId.intValue());
            int i2 = WakelockPlusApiCompanion + 51;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        } else {
            int i4 = ToggleMessage + 37;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            string = null;
        }
        setTitle(string);
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getText().toString();
            throw null;
        }
        String string = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getText().toString();
        int i3 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        obj.hashCode();
        throw null;
    }

    public final void setDescription(String value) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            ((Boolean) KotlinExtensionsKt.ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, new Object[]{value}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue();
            obj.hashCode();
            throw null;
        }
        Object[] objArr = {value};
        if (((Boolean) KotlinExtensionsKt.ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue()) {
            int i3 = WakelockPlusApiCompanion + 55;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(value);
                obj.hashCode();
                throw null;
            }
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(value);
        }
        int i4 = WakelockPlusApiCompanion + 109;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
    }

    public final void setDescription(Integer resId) {
        String string;
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (!KotlinExtensionsKt.ColorUtilsCompanion(resId)) {
            Context context = getContext();
            Intrinsics.checkNotNull(resId);
            string = context.getString(resId.intValue());
        } else {
            int i4 = ToggleMessage + 123;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            string = null;
        }
        setDescription(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setDescriptionColor(java.lang.Integer r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView.WakelockPlusApiCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView.ToggleMessage = r2
            int r1 = r1 % r0
            int r1 = r4.FlutterError
            if (r5 == 0) goto L2a
            int r2 = r2 + 45
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView.WakelockPlusApiCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L24
            int r2 = r5.intValue()
            r3 = 93
            int r3 = r3 / 0
            if (r2 == r1) goto L62
            goto L2a
        L24:
            int r2 = r5.intValue()
            if (r2 == r1) goto L62
        L2a:
            if (r5 == 0) goto L62
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView.ToggleMessage
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L52
            android.content.Context r1 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r5 = r5.intValue()
            int r1 = br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(r1, r5)
            int r5 = br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView.WakelockPlusApiCompanion
            int r5 = r5 + 33
            int r2 = r5 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView.ToggleMessage = r2
            int r5 = r5 % r0
            goto L62
        L52:
            android.content.Context r0 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            int r5 = r5.intValue()
            br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(r0, r5)
            r5 = 0
            throw r5
        L62:
            br.com.xpinc.stock.widget.databinding.ComponentTwoLineTickerItemBinding r5 = r4.IsEnabledMessageCompanion
            android.widget.TextView r5 = r5.IsEnabledMessageCompanion
            r5.setTextColor(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView.setDescriptionColor(java.lang.Integer):void");
    }

    public final void setTitleColor(Integer value) {
        int iColorUtils;
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.IsEnabledMessage;
        if ((value == null || value.intValue() != i4) && value != null) {
            int i5 = WakelockPlusApiCompanion + 41;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                iColorUtils = ContextExtensionKt.ColorUtils(context, value.intValue());
                int i6 = 55 / 0;
            } else {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                iColorUtils = ContextExtensionKt.ColorUtils(context2, value.intValue());
            }
            i4 = iColorUtils;
            int i7 = ToggleMessage + 101;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setTextColor(i4);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XpTwoLineItemView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XpTwoLineItemView;", "p0", "", "p1", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XpTwoLineItemView;Ljava/lang/Double;)V", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @BindingAdapter({"colorByValue"})
        @JvmStatic
        public static void IsEnabledMessage(XpTwoLineItemView p0, Double p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                if (p1.doubleValue() >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    p0.setDescriptionColor(Integer.valueOf(br.com.xpinc.stock.shared.R.color.IsEnabledMessage));
                    int i3 = ColorUtilsCompanion + 53;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    return;
                }
                p0.setDescriptionColor(Integer.valueOf(br.com.xpinc.stock.shared.R.color.FlutterError));
            }
            int i5 = FlutterError + 69;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }

        @BindingAdapter({"colorByValueLight"})
        @JvmStatic
        public final void ColorUtilsCompanion(XpTwoLineItemView p0, Double p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null) {
                p0.setDescriptionColor(Integer.valueOf(br.com.xpinc.stock.shared.R.color.IsEnabledMessageCompanion));
                return;
            }
            int i2 = FlutterError + 29;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0 ? p1.doubleValue() >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : p1.doubleValue() >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                p0.setDescriptionColor(Integer.valueOf(br.com.xpinc.stock.shared.R.color.ColorUtils));
                return;
            }
            p0.setDescriptionColor(Integer.valueOf(br.com.xpinc.stock.shared.R.color.ColorUtilsCompanion));
            int i3 = FlutterError + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter({"colorByValueLight"})
    @JvmStatic
    public static final void setColorByValueLight(XpTwoLineItemView xpTwoLineItemView, Double d) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.ColorUtilsCompanion(xpTwoLineItemView, d);
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
    }

    @BindingAdapter({"colorByValue"})
    @JvmStatic
    public static final void setColorByValue(XpTwoLineItemView xpTwoLineItemView, Double d) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(xpTwoLineItemView, d);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XpTwoLineItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XpTwoLineItemView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
