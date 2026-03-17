package br.com.xpinc.widgets.shared.extensions;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import com.microsoft.appcenter.utils.HandlerUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MoneyExtensionKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~i6;
        int i11 = i9 | (~(i10 | i5));
        int i12 = i8 | i3;
        int i13 = ~(i12 | i6);
        int i14 = (~(i5 | i7)) | (~(i8 | i10)) | (~i12);
        int i15 = i3 + i6 + i + (1650861130 * i2) + ((-924421097) * i4);
        int i16 = i15 * i15;
        int i17 = (i3 * (-405912681)) + 1474035712 + ((-405912681) * i6) + (i11 * (-1619411862)) + (1619411862 * i13) + ((-1619411862) * i14) + ((-2025324544) * i) + (986710016 * i2) + ((-948436992) * i4) + ((-1864630272) * i16);
        int i18 = ((i3 * (-959335331)) - 587927435) + (i6 * (-959335331)) + (i11 * 462) + (i13 * (-462)) + (i14 * 462) + (i * (-959334869)) + (i2 * 22983790) + (i4 * 637852125) + (i16 * (-1124859904));
        return i17 + ((i18 * i18) * (-1807482880)) != 1 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    private static final Unit ColorUtils(MutableLiveData mutableLiveData, Object obj) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(obj);
            unit = Unit.INSTANCE;
            int i3 = 86 / 0;
        } else {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(obj);
            unit = Unit.INSTANCE;
        }
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final Function0 function0 = (Function0) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        HandlerUtils.ColorUtils(new Runnable() { // from class: br.com.xpinc.widgets.shared.extensions.MoneyExtensionKt$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                MoneyExtensionKt.ColorUtilsCompanion(function0);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return unit;
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } else {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            int i3 = 84 / 0;
        }
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ColorUtils + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ColorUtils(Function0 function0) {
        ColorUtilsCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -363186346, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{function0}, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 363186347);
    }

    private static final Unit FlutterError() {
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        return (Unit) ColorUtilsCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 531752772, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[0], iIsEnabledMessageCompanion, -531752772);
    }

    public static /* synthetic */ Unit IsEnabledMessage(MutableLiveData mutableLiveData, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(mutableLiveData, obj);
        int i4 = ColorUtils + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        Unit unit = (Unit) ColorUtilsCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 531752772, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[0], iIsEnabledMessageCompanion, -531752772);
        int i4 = ColorUtils + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return unit;
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -363186346, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{function0}, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 363186347);
            throw null;
        }
        ColorUtilsCompanion(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -363186346, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{function0}, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 363186347);
        int i3 = ColorUtilsCompanion + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function0);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtils + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 14 / 0;
        }
    }
}
