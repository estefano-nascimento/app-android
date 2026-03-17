package br.com.xpinc.financecomponenents.footer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import br.com.xpinc.financecomponenents.databinding.FooterInfoViewBinding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\b8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u000f\u001a\u00020\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/financecomponenents/footer/FooterInfoView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/LayoutInflater;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Landroid/view/LayoutInflater;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/databinding/FooterInfoViewBinding;", "binding", "Lbr/com/xpinc/financecomponenents/databinding/FooterInfoViewBinding;", "getBinding", "()Lbr/com/xpinc/financecomponenents/databinding/FooterInfoViewBinding;", "setBinding", "(Lbr/com/xpinc/financecomponenents/databinding/FooterInfoViewBinding;)V", "", "value", "valueText", "Ljava/lang/String;", "getValueText", "()Ljava/lang/String;", "setValueText", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FooterInfoView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;
    private FooterInfoViewBinding binding;
    private String valueText;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FooterInfoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 75;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 109;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FooterInfoView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.footer.FooterInfoView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 75;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                LayoutInflater layoutInflaterFlutterError = FooterInfoView.FlutterError(context);
                int i4 = ColorUtilsCompanion + 5;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return layoutInflaterFlutterError;
            }
        });
        FooterInfoViewBinding footerInfoViewBindingIsEnabledMessage = FooterInfoViewBinding.IsEnabledMessage(ColorUtilsCompanion(), this);
        Intrinsics.checkNotNullExpressionValue(footerInfoViewBindingIsEnabledMessage, "");
        this.binding = footerInfoViewBindingIsEnabledMessage;
        this.valueText = "";
    }

    private LayoutInflater ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LayoutInflater layoutInflater = (LayoutInflater) this.IsEnabledMessage.getValue();
        int i3 = ColorUtils + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 37 / 0;
        }
        return layoutInflater;
    }

    private static final LayoutInflater ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            Object systemService = context.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService2 = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService2, "");
        LayoutInflater layoutInflater = (LayoutInflater) systemService2;
        int i3 = IsEnabledMessage + 95;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return layoutInflater;
        }
        throw null;
    }

    public final void setValueText(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.valueText = str;
        this.binding.ColorUtils.setText(this.valueText);
        int i4 = IsEnabledMessage + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setBinding(FooterInfoViewBinding footerInfoViewBinding) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(footerInfoViewBinding, "");
        this.binding = footerInfoViewBinding;
        int i4 = ColorUtils + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String getValueText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.valueText;
        }
        throw null;
    }

    public final FooterInfoViewBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        FooterInfoViewBinding footerInfoViewBinding = this.binding;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return footerInfoViewBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ LayoutInflater FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LayoutInflater layoutInflaterColorUtils = ColorUtils(context);
        int i4 = ColorUtils + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return layoutInflaterColorUtils;
    }
}
