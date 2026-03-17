package br.com.xpinc.financecomponenents.cell.futurestatement.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue;
import br.com.xpinc.financecomponenents.databinding.FinanceViewCellFutureStatementItemBinding;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR*\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/futurestatement/view/FinanceCellFutureStatementItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewCellFutureStatementItemBinding;", "FlutterError", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewCellFutureStatementItemBinding;", "ColorUtils", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "date", "getDate", "setDate", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceCellFutureStatementItemView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FinanceViewCellFutureStatementItemBinding ColorUtils;
    private String date;
    private String value;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceCellFutureStatementItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 69;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = IsEnabledMessage + 111;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceCellFutureStatementItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        FinanceViewCellFutureStatementItemBinding financeViewCellFutureStatementItemBindingIsEnabledMessage = FinanceViewCellFutureStatementItemBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(financeViewCellFutureStatementItemBindingIsEnabledMessage, "");
        this.ColorUtils = financeViewCellFutureStatementItemBindingIsEnabledMessage;
        this.value = ExtentionsKt.FlutterError(context);
        this.date = ExtentionsKt.FlutterError(context);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatMediaBrowserImplApi23, 0, i);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplBase5);
        if (string != null) {
            setDate(string);
            int i2 = ColorUtils + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplBase2);
        if (string2 != null) {
            setValue(string2);
            int i5 = IsEnabledMessage + 95;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        }
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.value = str;
        this.ColorUtils.IsEnabledMessageCompanion.setText(str);
        int i4 = ColorUtils + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
    }

    public final void setDate(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.date = str;
            this.ColorUtils.IsEnabledMessage.setText(str);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.date = str;
            this.ColorUtils.IsEnabledMessage.setText(str);
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/futurestatement/view/FinanceCellFutureStatementItemView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/cell/futurestatement/view/FinanceCellFutureStatementItemView;", "p0", "Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/cell/futurestatement/view/FinanceCellFutureStatementItemView;Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @BindingAdapter({"futureStatement"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(FinanceCellFutureStatementItemView p0, FutureStatementValue p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 51;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setDate(p1.getDate());
                p0.setValue(p1.getValue());
                int i3 = ColorUtilsCompanion + 107;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDate() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.date;
            int i4 = 22 / 0;
        } else {
            str = this.date;
        }
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @BindingAdapter({"futureStatement"})
    @JvmStatic
    public static final void setFutureStatement(FinanceCellFutureStatementItemView financeCellFutureStatementItemView, FutureStatementValue futureStatementValue) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(financeCellFutureStatementItemView, futureStatementValue);
        if (i3 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceCellFutureStatementItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceCellFutureStatementItemView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
