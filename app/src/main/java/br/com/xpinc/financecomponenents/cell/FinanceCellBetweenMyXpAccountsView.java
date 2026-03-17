package br.com.xpinc.financecomponenents.cell;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import br.com.xpinc.financecomponenents.databinding.ViewFinanceCellBetweenMyAccountsBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR*\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0016\u001a\u00020\u00158\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/FinanceCellBetweenMyXpAccountsView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "value", "betweenMyAccountsHeading", "Ljava/lang/String;", "getBetweenMyAccountsHeading", "()Ljava/lang/String;", "setBetweenMyAccountsHeading", "(Ljava/lang/String;)V", "betweenMyAccountsDescription", "getBetweenMyAccountsDescription", "setBetweenMyAccountsDescription", "Lbr/com/xpinc/financecomponenents/databinding/ViewFinanceCellBetweenMyAccountsBinding;", "binding", "Lbr/com/xpinc/financecomponenents/databinding/ViewFinanceCellBetweenMyAccountsBinding;", "getBinding", "()Lbr/com/xpinc/financecomponenents/databinding/ViewFinanceCellBetweenMyAccountsBinding;", "setBinding", "(Lbr/com/xpinc/financecomponenents/databinding/ViewFinanceCellBetweenMyAccountsBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceCellBetweenMyXpAccountsView extends LinearLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private String betweenMyAccountsDescription;
    private String betweenMyAccountsHeading;
    private ViewFinanceCellBetweenMyAccountsBinding binding;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceCellBetweenMyXpAccountsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 67;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 69;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i8 = IsEnabledMessageCompanion + 67;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceCellBetweenMyXpAccountsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.betweenMyAccountsHeading = "";
        this.betweenMyAccountsDescription = "";
        ViewFinanceCellBetweenMyAccountsBinding viewFinanceCellBetweenMyAccountsBindingColorUtilsCompanion = ViewFinanceCellBetweenMyAccountsBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewFinanceCellBetweenMyAccountsBindingColorUtilsCompanion, "");
        this.binding = viewFinanceCellBetweenMyAccountsBindingColorUtilsCompanion;
    }

    public final void setBetweenMyAccountsHeading(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.betweenMyAccountsHeading = str;
            this.binding.FlutterError.setText(str);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.betweenMyAccountsHeading = str;
            this.binding.FlutterError.setText(str);
            int i3 = 12 / 0;
        }
    }

    public final void setBetweenMyAccountsDescription(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.betweenMyAccountsDescription = str;
        this.binding.ColorUtils.setText(str);
        int i4 = FlutterError + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
    }

    public final void setBinding(ViewFinanceCellBetweenMyAccountsBinding viewFinanceCellBetweenMyAccountsBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewFinanceCellBetweenMyAccountsBinding, "");
        this.binding = viewFinanceCellBetweenMyAccountsBinding;
        int i4 = IsEnabledMessageCompanion + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ViewFinanceCellBetweenMyAccountsBinding getBinding() {
        ViewFinanceCellBetweenMyAccountsBinding viewFinanceCellBetweenMyAccountsBinding;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            viewFinanceCellBetweenMyAccountsBinding = this.binding;
            int i4 = 22 / 0;
        } else {
            viewFinanceCellBetweenMyAccountsBinding = this.binding;
        }
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return viewFinanceCellBetweenMyAccountsBinding;
        }
        throw null;
    }

    public final String getBetweenMyAccountsHeading() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.betweenMyAccountsHeading;
        }
        throw null;
    }

    public final String getBetweenMyAccountsDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.betweenMyAccountsDescription;
        int i5 = i2 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceCellBetweenMyXpAccountsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceCellBetweenMyXpAccountsView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
