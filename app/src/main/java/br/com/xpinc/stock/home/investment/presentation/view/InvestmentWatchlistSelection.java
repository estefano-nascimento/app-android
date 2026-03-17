package br.com.xpinc.stock.home.investment.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.stock.home.investment.databinding.InvestmentWatchlistSelectionBinding;
import br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter;
import br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionOption;
import com.dynatrace.android.callback.Callback;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R0\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0018\u00010\u00138\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001a8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 "}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/view/InvestmentWatchlistSelection;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "selectedWatchlistId", "", "Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentWatchlistSelectionOption;", "watchlistOptions", "", "setValues", "(Ljava/lang/String;Ljava/util/List;)V", "Lbr/com/xpinc/stock/home/investment/databinding/InvestmentWatchlistSelectionBinding;", "FlutterError", "Lbr/com/xpinc/stock/home/investment/databinding/InvestmentWatchlistSelectionBinding;", "Lkotlin/Function1;", "onWatchlistSelected", "Lkotlin/jvm/functions/Function1;", "getOnWatchlistSelected", "()Lkotlin/jvm/functions/Function1;", "setOnWatchlistSelected", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onCreateWatchlistSelected", "Lkotlin/jvm/functions/Function0;", "getOnCreateWatchlistSelected", "()Lkotlin/jvm/functions/Function0;", "setOnCreateWatchlistSelected", "(Lkotlin/jvm/functions/Function0;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentWatchlistSelection extends ConstraintLayout {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final InvestmentWatchlistSelectionBinding FlutterError;
    private Function0<Unit> onCreateWatchlistSelected;
    private Function1<? super String, Unit> onWatchlistSelected;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InvestmentWatchlistSelection(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 103;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 91;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentWatchlistSelection(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        InvestmentWatchlistSelectionBinding investmentWatchlistSelectionBindingColorUtils = InvestmentWatchlistSelectionBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(investmentWatchlistSelectionBindingColorUtils, "");
        this.FlutterError = investmentWatchlistSelectionBindingColorUtils;
    }

    private static final void ColorUtils(InvestmentWatchlistSelection investmentWatchlistSelection) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentWatchlistSelection, "");
        Function0<Unit> function0 = investmentWatchlistSelection.onCreateWatchlistSelected;
        if (function0 != null) {
            int i4 = IsEnabledMessage + 79;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
        }
    }

    public final void setValues(String selectedWatchlistId, List<InvestmentWatchlistSelectionOption> watchlistOptions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(selectedWatchlistId, "");
        Intrinsics.checkNotNullParameter(watchlistOptions, "");
        InvestmentWatchlistSelectionAdapter investmentWatchlistSelectionAdapter = new InvestmentWatchlistSelectionAdapter(selectedWatchlistId, watchlistOptions);
        this.FlutterError.ColorUtils.setAdapter(investmentWatchlistSelectionAdapter);
        this.FlutterError.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentWatchlistSelection$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    InvestmentWatchlistSelection.IsEnabledMessageCompanion(this.FlutterError, view);
                    throw null;
                }
                InvestmentWatchlistSelection.IsEnabledMessageCompanion(this.FlutterError, view);
                int i4 = ColorUtilsCompanion + 7;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 10 / 0;
                }
            }
        });
        investmentWatchlistSelectionAdapter.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.stock.home.investment.presentation.view.InvestmentWatchlistSelection$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessage = InvestmentWatchlistSelection.IsEnabledMessage(this.ColorUtilsCompanion, (InvestmentWatchlistSelectionOption) obj);
                    int i4 = 2 / 0;
                } else {
                    unitIsEnabledMessage = InvestmentWatchlistSelection.IsEnabledMessage(this.ColorUtilsCompanion, (InvestmentWatchlistSelectionOption) obj);
                }
                int i5 = ColorUtils + 107;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(InvestmentWatchlistSelection investmentWatchlistSelection, InvestmentWatchlistSelectionOption investmentWatchlistSelectionOption) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentWatchlistSelection, "");
        Intrinsics.checkNotNullParameter(investmentWatchlistSelectionOption, "");
        Function1<? super String, Unit> function1 = investmentWatchlistSelection.onWatchlistSelected;
        if (function1 != null) {
            int i4 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(investmentWatchlistSelectionOption.ColorUtilsCompanion());
        }
        Unit unit = Unit.INSTANCE;
        int i6 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOnWatchlistSelected(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.onWatchlistSelected = function1;
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
    }

    public final void setOnCreateWatchlistSelected(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.onCreateWatchlistSelected = function0;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final Function1<String, Unit> getOnWatchlistSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.onWatchlistSelected;
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getOnCreateWatchlistSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onCreateWatchlistSelected;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        throw null;
    }

    private static /* synthetic */ void IsEnabledMessage(InvestmentWatchlistSelection investmentWatchlistSelection, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(investmentWatchlistSelection);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 35 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InvestmentWatchlistSelection(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentWatchlistSelection investmentWatchlistSelection, InvestmentWatchlistSelectionOption investmentWatchlistSelectionOption) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(investmentWatchlistSelection, investmentWatchlistSelectionOption);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentWatchlistSelection, investmentWatchlistSelectionOption);
        int i3 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(InvestmentWatchlistSelection investmentWatchlistSelection, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(investmentWatchlistSelection, view);
        int i4 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
