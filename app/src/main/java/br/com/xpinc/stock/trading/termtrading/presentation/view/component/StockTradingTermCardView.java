package br.com.xpinc.stock.trading.termtrading.presentation.view.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import br.com.xpinc.stock.trading.termtrading.databinding.StockTradingTermTradeItemBinding;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 12\u00020\u0001:\u00011B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R.\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R.\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R.\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0010\u001a\u0004\u0018\u00010 8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R:\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R:\u0010.\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/view/component/StockTradingTermCardView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/trading/termtrading/databinding/StockTradingTermTradeItemBinding;", "binding", "Lbr/com/xpinc/stock/trading/termtrading/databinding/StockTradingTermTradeItemBinding;", "getBinding", "()Lbr/com/xpinc/stock/trading/termtrading/databinding/StockTradingTermTradeItemBinding;", "setBinding", "(Lbr/com/xpinc/stock/trading/termtrading/databinding/StockTradingTermTradeItemBinding;)V", "", "value", "numbersOfDays", "Ljava/lang/String;", "getNumbersOfDays", "()Ljava/lang/String;", "setNumbersOfDays", "(Ljava/lang/String;)V", FirebaseAnalytics.Param.TAX, "getTax", "setTax", FirebaseAnalytics.Param.PRICE, "getPrice", "setPrice", "volume", "getVolume", "setVolume", "", "isSelected", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setSelected", "(Ljava/lang/Boolean;)V", "Lkotlin/Function0;", "", "selectItemCallBack", "Lkotlin/jvm/functions/Function0;", "getSelectItemCallBack", "()Lkotlin/jvm/functions/Function0;", "setSelectItemCallBack", "(Lkotlin/jvm/functions/Function0;)V", "cardCallBack", "getCardCallBack", "setCardCallBack", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTermCardView extends LinearLayoutCompat {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private StockTradingTermTradeItemBinding binding;
    private Function0<Unit> cardCallBack;
    private Boolean isSelected;
    private String numbersOfDays;
    private String price;
    private Function0<Unit> selectItemCallBack;
    private String tax;
    private String volume;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingTermCardView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 67;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 81;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StockTradingTermCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        StockTradingTermTradeItemBinding stockTradingTermTradeItemBindingIsEnabledMessageCompanion = StockTradingTermTradeItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(stockTradingTermTradeItemBindingIsEnabledMessageCompanion, "");
        this.binding = stockTradingTermTradeItemBindingIsEnabledMessageCompanion;
        this.numbersOfDays = "";
        this.tax = "";
        this.price = "";
        this.volume = "";
        this.isSelected = Boolean.FALSE;
    }

    public final void setNumbersOfDays(String str) {
        String str2;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.numbersOfDays = str;
            AppCompatTextView appCompatTextView = this.binding.FlutterError;
            String str3 = this.numbersOfDays;
            throw null;
        }
        this.numbersOfDays = str;
        AppCompatTextView appCompatTextView2 = this.binding.FlutterError;
        String str4 = this.numbersOfDays;
        if (str4 == null || StringsKt.isBlank(str4)) {
            str2 = Global.HYPHEN;
        } else {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 5;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            str2 = this.numbersOfDays;
            int i5 = i3 + 35;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        appCompatTextView2.setText(str2);
        int i7 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    public final void setTax(String str) {
        String str2;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.tax = str;
        AppCompatTextView appCompatTextView = this.binding.ToggleMessage;
        if (this.tax == null || !(!StringsKt.isBlank(r1))) {
            str2 = Global.HYPHEN;
        } else {
            int i4 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                str2 = this.tax;
                int i5 = 2 / 0;
            } else {
                str2 = this.tax;
            }
        }
        appCompatTextView.setText(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setPrice(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            r4.price = r5
            br.com.xpinc.stock.trading.termtrading.databinding.StockTradingTermTradeItemBinding r5 = r4.binding
            androidx.appcompat.widget.AppCompatTextView r5 = r5.Messages_gKt
            java.lang.String r1 = r4.price
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L23
            int r2 = br.com.xpinc.stock.trading.termtrading.presentation.view.component.StockTradingTermCardView.ColorUtilsCompanion
            int r2 = r2 + 15
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.view.component.StockTradingTermCardView.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            r1 = r1 ^ 1
            if (r1 == 0) goto L23
            java.lang.String r0 = r4.price
            goto L2e
        L23:
            int r1 = br.com.xpinc.stock.trading.termtrading.presentation.view.component.StockTradingTermCardView.IsEnabledMessageCompanion
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.termtrading.presentation.view.component.StockTradingTermCardView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r0 = "-"
        L2e:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r5.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.termtrading.presentation.view.component.StockTradingTermCardView.setPrice(java.lang.String):void");
    }

    public final void setVolume(String str) {
        String str2;
        int i = 2 % 2;
        this.volume = str;
        AppCompatTextView appCompatTextView = this.binding.ArtificialStackFrames;
        String str3 = this.volume;
        if (str3 == null || StringsKt.isBlank(str3)) {
            str2 = Global.HYPHEN;
        } else {
            int i2 = ColorUtilsCompanion + 13;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            str2 = this.volume;
            int i5 = i3 + 123;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        appCompatTextView.setText(str2);
    }

    public final void setSelected(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.isSelected = bool;
            this.binding.WakelockPlusApi.setChecked(Intrinsics.areEqual(this.isSelected, Boolean.TRUE));
            throw null;
        }
        this.isSelected = bool;
        this.binding.WakelockPlusApi.setChecked(Intrinsics.areEqual(this.isSelected, Boolean.TRUE));
        int i3 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setSelectItemCallBack(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.selectItemCallBack = function0;
        if (function0 != null) {
            this.binding.WakelockPlusApi.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.component.StockTradingTermCardView$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 39;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingTermCardView.IsEnabledMessageCompanion(this.FlutterError, view);
                    int i7 = IsEnabledMessageCompanion + 53;
                    ColorUtilsCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
        }
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
    }

    private static final void IsEnabledMessage(StockTradingTermCardView stockTradingTermCardView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermCardView, "");
        Function0<Unit> function0 = stockTradingTermCardView.selectItemCallBack;
        if (function0 != null) {
            int i4 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
            if (i5 == 0) {
                int i6 = 15 / 0;
            }
        }
    }

    public final void setCardCallBack(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.cardCallBack = function0;
        if (function0 != null) {
            this.binding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.component.StockTradingTermCardView$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 19;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    StockTradingTermCardView.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                    int i7 = IsEnabledMessage + 25;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
        }
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(StockTradingTermCardView stockTradingTermCardView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermCardView, "");
        Function0<Unit> function0 = stockTradingTermCardView.cardCallBack;
        if (function0 != null) {
            function0.invoke();
            int i4 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/view/component/StockTradingTermCardView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setBinding(StockTradingTermTradeItemBinding stockTradingTermTradeItemBinding) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeItemBinding, "");
        this.binding = stockTradingTermTradeItemBinding;
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public final Boolean isSelected() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isSelected;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getVolume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.volume;
        int i5 = i2 + 55;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 72 / 0;
        }
        return str;
    }

    public final String getTax() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tax;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Function0<Unit> getSelectItemCallBack() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.selectItemCallBack;
        }
        throw null;
    }

    public final String getPrice() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.price;
            int i4 = 25 / 0;
        } else {
            str = this.price;
        }
        int i5 = i3 + 59;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getNumbersOfDays() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.numbersOfDays;
        int i4 = i3 + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Function0<Unit> getCardCallBack() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.cardCallBack;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final StockTradingTermTradeItemBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingTermTradeItemBinding stockTradingTermTradeItemBinding = this.binding;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingTermTradeItemBinding;
    }

    private static /* synthetic */ void ColorUtilsCompanion(StockTradingTermCardView stockTradingTermCardView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(stockTradingTermCardView);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(stockTradingTermCardView);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(StockTradingTermCardView stockTradingTermCardView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(stockTradingTermCardView);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 37;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StockTradingTermCardView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IsEnabledMessage + 45;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(StockTradingTermCardView stockTradingTermCardView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(stockTradingTermCardView, view);
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StockTradingTermCardView stockTradingTermCardView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(stockTradingTermCardView, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
