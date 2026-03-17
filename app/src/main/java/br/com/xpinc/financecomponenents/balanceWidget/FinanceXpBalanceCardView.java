package br.com.xpinc.financecomponenents.balanceWidget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import br.com.xpinc.financecomponenents.databinding.FinanceXpCardBalanceViewBinding;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0011\u0010\u0011\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000f\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\u00178G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\r\u0010\u0016"}, d2 = {"Lbr/com/xpinc/financecomponenents/balanceWidget/FinanceXpBalanceCardView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/financecomponenents/databinding/FinanceXpCardBalanceViewBinding;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/databinding/FinanceXpCardBalanceViewBinding;", "ColorUtils", "Lcom/xpinc/soma/typography/SomaHideableTextView;", "FlutterError", "()Lcom/xpinc/soma/typography/SomaHideableTextView;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/typography/SomaTextView;", "()Lcom/xpinc/soma/typography/SomaTextView;", "ColorUtilsCompanion", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "Landroid/view/View;", "ToggleMessageCompanion", "()Landroid/view/View;", "ToggleMessage", "Messages_gKt", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceXpBalanceCardView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FinanceXpCardBalanceViewBinding ColorUtils;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceXpBalanceCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtilsCompanion + 35;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceXpBalanceCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        FinanceXpCardBalanceViewBinding financeXpCardBalanceViewBindingColorUtils = FinanceXpCardBalanceViewBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(financeXpCardBalanceViewBindingColorUtils, "");
        this.ColorUtils = financeXpCardBalanceViewBindingColorUtils;
    }

    public final SomaHideableTextView FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            SomaHideableTextView somaHideableTextView = this.ColorUtils.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaHideableTextView, "");
            return somaHideableTextView;
        }
        Intrinsics.checkNotNullExpressionValue(this.ColorUtils.ColorUtils, "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaHideableTextView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaHideableTextView somaHideableTextView = this.ColorUtils.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaHideableTextView, "");
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return somaHideableTextView;
    }

    public final SomaTextView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaTextView somaTextView = this.ColorUtils.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return somaTextView;
        }
        throw null;
    }

    public final ImageView ColorUtilsCompanion() {
        ImageView imageView;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            imageView = this.ColorUtils.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            int i3 = 28 / 0;
        } else {
            imageView = this.ColorUtils.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
        }
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return imageView;
    }

    public final View ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        View view = this.ColorUtils.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(view, "");
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return view;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaTextView Messages_gKt() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            SomaTextView somaTextView = this.ColorUtils.WakelockPlusApiCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            return somaTextView;
        }
        Intrinsics.checkNotNullExpressionValue(this.ColorUtils.WakelockPlusApiCompanion, "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ImageView ColorUtils() {
        ImageView imageView;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            imageView = this.ColorUtils.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            int i3 = 11 / 0;
        } else {
            imageView = this.ColorUtils.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
        }
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return imageView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceXpBalanceCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceXpBalanceCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
