package br.com.xpinc.financecomponenents.cell.futureinformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue;
import br.com.xpinc.financecomponenents.databinding.FinanceViewFutureInformationBinding;
import com.xpinc.soma.typography.LinkText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR:\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R:\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R.\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010 \u001a\u0004\u0018\u00010\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR.\u0010#\u001a\u0004\u0018\u00010\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR.\u0010&\u001a\u0004\u0018\u00010\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001f"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/futureinformation/FinanceFutureInformationView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewFutureInformationBinding;", "FlutterError", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewFutureInformationBinding;", "Lkotlin/Function0;", "", "value", "onFutureDialogCallback", "Lkotlin/jvm/functions/Function0;", "getOnFutureDialogCallback", "()Lkotlin/jvm/functions/Function0;", "setOnFutureDialogCallback", "(Lkotlin/jvm/functions/Function0;)V", "onFutureLinkCallback", "getOnFutureLinkCallback", "setOnFutureLinkCallback", "Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "granteesValue", "Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "getGranteesValue", "()Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "setGranteesValue", "(Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;)V", "otherValues", "getOtherValues", "setOtherValues", "pendingTerms", "getPendingTerms", "setPendingTerms", "pendingFundsWithdrawals", "getPendingFundsWithdrawals", "setPendingFundsWithdrawals"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceFutureInformationView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FinanceViewFutureInformationBinding FlutterError;
    private FutureStatementValue granteesValue;
    private Function0<Unit> onFutureDialogCallback;
    private Function0<Unit> onFutureLinkCallback;
    private FutureStatementValue otherValues;
    private FutureStatementValue pendingFundsWithdrawals;
    private FutureStatementValue pendingTerms;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceFutureInformationView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 27;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 65;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i9 = ColorUtils + 81;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceFutureInformationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        FinanceViewFutureInformationBinding financeViewFutureInformationBindingIsEnabledMessageCompanion = FinanceViewFutureInformationBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(financeViewFutureInformationBindingIsEnabledMessageCompanion, "");
        this.FlutterError = financeViewFutureInformationBindingIsEnabledMessageCompanion;
    }

    private static final Unit IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void setOnFutureDialogCallback(final Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.onFutureDialogCallback = function0;
            throw null;
        }
        this.onFutureDialogCallback = function0;
        if (function0 != null) {
            DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
            LinearLayout linearLayout = this.FlutterError.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            DebounceClickListener.Companion.IsEnabledMessage(linearLayout, new Function0() { // from class: br.com.xpinc.financecomponenents.cell.futureinformation.FinanceFutureInformationView$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 1;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    Function0 function02 = function0;
                    if (i5 == 0) {
                        return FinanceFutureInformationView.IsEnabledMessage(function02);
                    }
                    FinanceFutureInformationView.IsEnabledMessage(function02);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            int i3 = ColorUtils + 69;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static final Unit FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 65;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    public final void setOnFutureLinkCallback(final Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.onFutureLinkCallback = function0;
        if (function0 != null) {
            DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
            LinkText linkText = this.FlutterError.WakelockPlusApiCompanion;
            Intrinsics.checkNotNullExpressionValue(linkText, "");
            DebounceClickListener.Companion.IsEnabledMessage(linkText, new Function0() { // from class: br.com.xpinc.financecomponenents.cell.futureinformation.FinanceFutureInformationView$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 33;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitColorUtils = FinanceFutureInformationView.ColorUtils(function0);
                    int i7 = ColorUtilsCompanion + 39;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 != 0) {
                        int i8 = 66 / 0;
                    }
                    return unitColorUtils;
                }
            });
        }
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
    }

    public final void setGranteesValue(FutureStatementValue futureStatementValue) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            this.granteesValue = futureStatementValue;
            int i4 = 17 / 0;
            if (futureStatementValue == null) {
                return;
            }
        } else {
            this.granteesValue = futureStatementValue;
            if (futureStatementValue == null) {
                return;
            }
        }
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            this.FlutterError.ColorUtilsCompanion.setDate(futureStatementValue.getDate());
            this.FlutterError.ColorUtilsCompanion.setValue(futureStatementValue.getValue());
        } else {
            this.FlutterError.ColorUtilsCompanion.setDate(futureStatementValue.getDate());
            this.FlutterError.ColorUtilsCompanion.setValue(futureStatementValue.getValue());
            throw null;
        }
    }

    public final void setOtherValues(FutureStatementValue futureStatementValue) {
        int i = 2 % 2;
        this.otherValues = futureStatementValue;
        if (futureStatementValue != null) {
            int i2 = IsEnabledMessageCompanion + 77;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                this.FlutterError.FlutterError.setDate(futureStatementValue.getDate());
                this.FlutterError.FlutterError.setValue(futureStatementValue.getValue());
                throw null;
            }
            this.FlutterError.FlutterError.setDate(futureStatementValue.getDate());
            this.FlutterError.FlutterError.setValue(futureStatementValue.getValue());
        }
        int i3 = IsEnabledMessageCompanion + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setPendingTerms(FutureStatementValue futureStatementValue) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.pendingTerms = futureStatementValue;
            throw null;
        }
        this.pendingTerms = futureStatementValue;
        if (futureStatementValue != null) {
            this.FlutterError.IsEnabledMessageCompanion.setDate(futureStatementValue.getDate());
            this.FlutterError.IsEnabledMessageCompanion.setValue(futureStatementValue.getValue());
            int i3 = IsEnabledMessageCompanion + 47;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final void setPendingFundsWithdrawals(FutureStatementValue futureStatementValue) {
        int i = 2 % 2;
        this.pendingFundsWithdrawals = futureStatementValue;
        if (futureStatementValue != null) {
            int i2 = IsEnabledMessageCompanion + 3;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                this.FlutterError.ColorUtils.setDate(futureStatementValue.getDate());
                this.FlutterError.ColorUtils.setValue(futureStatementValue.getValue());
                int i3 = 68 / 0;
            } else {
                this.FlutterError.ColorUtils.setDate(futureStatementValue.getDate());
                this.FlutterError.ColorUtils.setValue(futureStatementValue.getValue());
            }
        }
        int i4 = ColorUtils + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final FutureStatementValue getPendingTerms() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.pendingTerms;
        }
        throw null;
    }

    public final FutureStatementValue getPendingFundsWithdrawals() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FutureStatementValue futureStatementValue = this.pendingFundsWithdrawals;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return futureStatementValue;
    }

    public final FutureStatementValue getOtherValues() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FutureStatementValue futureStatementValue = this.otherValues;
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return futureStatementValue;
    }

    public final Function0<Unit> getOnFutureLinkCallback() {
        Function0<Unit> function0;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            function0 = this.onFutureLinkCallback;
            int i4 = 79 / 0;
        } else {
            function0 = this.onFutureLinkCallback;
        }
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
        return function0;
    }

    public final Function0<Unit> getOnFutureDialogCallback() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onFutureDialogCallback;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final FutureStatementValue getGranteesValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        FutureStatementValue futureStatementValue = this.granteesValue;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return futureStatementValue;
        }
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceFutureInformationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceFutureInformationView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(function0);
        int i4 = ColorUtils + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(function0);
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }
}
