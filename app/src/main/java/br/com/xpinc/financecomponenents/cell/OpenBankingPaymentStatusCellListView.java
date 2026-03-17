package br.com.xpinc.financecomponenents.cell;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.ViewOpenBankingPaymentStatusCellListBinding;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR*\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R*\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/OpenBankingPaymentStatusCellListView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/financecomponenents/databinding/ViewOpenBankingPaymentStatusCellListBinding;", "FlutterError", "Lbr/com/xpinc/financecomponenents/databinding/ViewOpenBankingPaymentStatusCellListBinding;", "", "value", "status", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "content", "getContent", "setContent", "icon", "I", "getIcon", "()I", "setIcon", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OpenBankingPaymentStatusCellListView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final ViewOpenBankingPaymentStatusCellListBinding FlutterError;
    private String content;
    private int icon;
    private String status;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OpenBankingPaymentStatusCellListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessage + 101;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = IsEnabledMessage + 37;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenBankingPaymentStatusCellListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewOpenBankingPaymentStatusCellListBinding viewOpenBankingPaymentStatusCellListBindingIsEnabledMessage = ViewOpenBankingPaymentStatusCellListBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewOpenBankingPaymentStatusCellListBindingIsEnabledMessage, "");
        this.FlutterError = viewOpenBankingPaymentStatusCellListBindingIsEnabledMessage;
        this.status = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.content = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
    }

    public final void setStatus(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.status = str;
        this.FlutterError.ColorUtils.setText(str);
        int i4 = IsEnabledMessage + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setContent(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.content = str;
        this.FlutterError.ColorUtilsCompanion.setText(str);
        int i4 = ColorUtils + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIcon(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 37;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            this.icon = i;
            throw null;
        }
        this.icon = i;
        if (i <= 0) {
            this.FlutterError.IsEnabledMessageCompanion.setVisibility(8);
            int i4 = IsEnabledMessage + 97;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        ViewOpenBankingPaymentStatusCellListBinding viewOpenBankingPaymentStatusCellListBinding = this.FlutterError;
        Drawable drawable = ContextCompat.getDrawable(getContext(), i);
        viewOpenBankingPaymentStatusCellListBinding.IsEnabledMessageCompanion.setVisibility(0);
        viewOpenBankingPaymentStatusCellListBinding.IsEnabledMessageCompanion.setImageDrawable(drawable);
        SomaTextView somaTextView = viewOpenBankingPaymentStatusCellListBinding.ColorUtils;
        ViewGroup.LayoutParams layoutParams = viewOpenBankingPaymentStatusCellListBinding.ColorUtils.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = (int) getResources().getDimension(R.dimen.ToggleMessage);
        somaTextView.setLayoutParams(layoutParams2);
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.icon;
        int i6 = i2 + 75;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String getContent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.content;
        int i4 = i3 + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenBankingPaymentStatusCellListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenBankingPaymentStatusCellListView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
