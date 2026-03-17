package br.com.xpinc.stock.trading.stoptrading.domain;

import android.os.Bundle;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ParametersKt;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0016J'\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ'\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\rJ'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\rJ'\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ'\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\rJ'\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\rJ'\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0019J'\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0019R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0016\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopTradeAnalyticsModel;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopTradeAnalyticsModel;)V", "", "", "p2", "", "ColorUtilsCompanion", "(Ljava/lang/String;ZZ)V", "ColorUtils", "(Z)V", "IsEnabledMessageCompanion", "Messages_gKt", "FlutterError", "p3", "(Ljava/lang/String;ZZLjava/lang/String;)V", "IsEnabledMessage", "()V", "WakelockPlusApi", "WakelockPlusApiCompanion", "(Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopTradeAnalyticsModel;ZZ)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopTradeAnalyticsModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingStopTradeAnalyticsImpl implements StockTradingStopTradeAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public StockTradingStopTradeAnalyticsModel IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~((~i5) | i7);
        int i9 = (~i3) | (~(i7 | i5));
        int i10 = i5 | i3 | i7;
        int i11 = i3 + i4 + i + (1635157569 * i6) + ((-1141649966) * i2);
        int i12 = i11 * i11;
        int i13 = (((-1186836012) * i3) - 711983104) + (488484398 * i4) + (i8 * 1309823443) + (1309823443 * i9) + ((-1309823443) * i10) + (1798307840 * i) + (1462763520 * i6) + (1566572544 * i2) + (1631846400 * i12);
        int i14 = (i3 * 1521345644) + 2088555610 + (i4 * 1521346098) + (i8 * (-227)) + (i9 * (-227)) + (i10 * 227) + (i * 1521345871) + (i6 * (-1382509809)) + (i2 * 37969358) + (i12 * (-671350784));
        switch (i13 + (i14 * i14 * (-1069809664))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                final StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl = (StockTradingStopTradeAnalyticsImpl) objArr[0];
                final String str = (String) objArr[1];
                boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                final boolean zBooleanValue2 = ((Boolean) objArr[3]).booleanValue();
                int i15 = 2 % 2;
                Intrinsics.checkNotNullParameter(str, "");
                final String feedbackValue = stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getFeedbackValue(zBooleanValue);
                stockTradingStopTradeAnalyticsImpl.ColorUtilsCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda4
                    private static int IsEnabledMessage = 0;
                    private static int ToggleMessage = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i16 = 2 % 2;
                        int i17 = ToggleMessage + 93;
                        IsEnabledMessage = i17 % 128;
                        Object obj2 = null;
                        if (i17 % 2 != 0) {
                            StockTradingStopTradeAnalyticsImpl.ColorUtils(feedbackValue, str, stockTradingStopTradeAnalyticsImpl, zBooleanValue2, (Bundle) obj);
                            throw null;
                        }
                        Unit unitColorUtils = StockTradingStopTradeAnalyticsImpl.ColorUtils(feedbackValue, str, stockTradingStopTradeAnalyticsImpl, zBooleanValue2, (Bundle) obj);
                        int i18 = IsEnabledMessage + 85;
                        ToggleMessage = i18 % 128;
                        if (i18 % 2 != 0) {
                            return unitColorUtils;
                        }
                        obj2.hashCode();
                        throw null;
                    }
                });
                int i16 = FlutterError + 67;
                IsEnabledMessageCompanion = i16 % 128;
                int i17 = i16 % 2;
                return null;
            case 6:
                StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl2 = (StockTradingStopTradeAnalyticsImpl) objArr[0];
                boolean zBooleanValue3 = ((Boolean) objArr[1]).booleanValue();
                Bundle bundle = (Bundle) objArr[2];
                int i18 = 2 % 2;
                int i19 = FlutterError + 79;
                IsEnabledMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsImpl2, "");
                Intrinsics.checkNotNullParameter(bundle, "");
                bundle.putString("Bolsa_Ativos", "Termo Aceite Investidor");
                bundle.putString(PendingItem.CATEGORY_ORDER_STRING, stockTradingStopTradeAnalyticsImpl2.IsEnabledMessageCompanion.getStopType(zBooleanValue3));
                Unit unit = Unit.INSTANCE;
                int i21 = FlutterError + 109;
                IsEnabledMessageCompanion = i21 % 128;
                int i22 = i21 % 2;
                return unit;
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                int i23 = 2 % 2;
                ((StockTradingStopTradeAnalyticsImpl) objArr[0]).ColorUtilsCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda2
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i24 = 2 % 2;
                        int i25 = IsEnabledMessageCompanion + 43;
                        IsEnabledMessage = i25 % 128;
                        Bundle bundle2 = (Bundle) obj;
                        if (i25 % 2 == 0) {
                            return StockTradingStopTradeAnalyticsImpl.ColorUtils(bundle2);
                        }
                        StockTradingStopTradeAnalyticsImpl.ColorUtils(bundle2);
                        throw null;
                    }
                });
                int i24 = IsEnabledMessageCompanion + 5;
                FlutterError = i24 % 128;
                int i25 = i24 % 2;
                return null;
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public StockTradingStopTradeAnalyticsImpl(IAnalytics iAnalytics, StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsModel, "");
        this.ColorUtilsCompanion = iAnalytics;
        this.IsEnabledMessageCompanion = stockTradingStopTradeAnalyticsModel;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void ColorUtilsCompanion(final String p0, boolean p1, final boolean p2) {
        final String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1) {
            int i3 = FlutterError + 73;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = "Comprar";
        } else {
            str = "Vender";
        }
        this.ColorUtilsCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda14
            private static int FlutterError = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = WakelockPlusApiCompanion + 11;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    return (Unit) StockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion(new Object[]{str, p0, this, Boolean.valueOf(p2), (Bundle) obj}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), -1602068858, 1602068861, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
                }
                int i7 = 8 / 0;
                return (Unit) StockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion(new Object[]{str, p0, this, Boolean.valueOf(p2), (Bundle) obj}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), -1602068858, 1602068861, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
            }
        });
    }

    private static final Unit ToggleMessage(String str, String str2, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getStopType(z));
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void ColorUtils(boolean p0) {
        final String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (!(!p0)) {
            str = "Explicação Stop Gain";
        } else {
            int i5 = i3 + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = "Explicação Stop Loss";
        }
        this.ColorUtilsCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 83;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                Unit unitColorUtilsCompanion = StockTradingStopTradeAnalyticsImpl.ColorUtilsCompanion(str, (Bundle) obj);
                int i10 = ColorUtils + 103;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
    }

    private static final Unit IsEnabledMessage(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("category", "Bolsa_RV-Ativos");
            bundle.putString("screen", str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("category", "Bolsa_RV-Ativos");
        bundle.putString("screen", str);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final String str;
        StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl = (StockTradingStopTradeAnalyticsImpl) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (!zBooleanValue) {
            int i5 = i3 + 97;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str = "FAQ Stop Loss";
        } else {
            int i7 = i3 + 101;
            FlutterError = i7 % 128;
            str = "FAQ Stop Gain";
            if (i7 % 2 == 0) {
                int i8 = 50 / 0;
            }
        }
        stockTradingStopTradeAnalyticsImpl.ColorUtilsCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i9 = 2 % 2;
                int i10 = ColorUtils + 33;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
                Unit unitColorUtils = StockTradingStopTradeAnalyticsImpl.ColorUtils(str, (Bundle) obj);
                int i12 = ColorUtils + 31;
                IsEnabledMessage = i12 % 128;
                if (i12 % 2 == 0) {
                    int i13 = 35 / 0;
                }
                return unitColorUtils;
            }
        });
        return null;
    }

    private static final Unit ToggleMessage(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("category", "Bolsa_RV-Ativos");
        bundle.putString("screen", str);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void Messages_gKt(final String p0, final boolean p1, final boolean p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int ToggleMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 119;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingStopTradeAnalyticsImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, p1, p2, p0, (Bundle) obj);
                int i5 = FlutterError + 103;
                ToggleMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 14 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 95 / 0;
        }
    }

    private static final Unit ColorUtils(StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, boolean z2, String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", "Negociar");
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getItemVariantFormatted(z, z2));
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getStopType(z2));
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void FlutterError(boolean p0) {
        final String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0) {
            int i4 = i2 + 95;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = "ligado";
        } else {
            str = "desligado";
        }
        this.ColorUtilsCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 123;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    StockTradingStopTradeAnalyticsImpl.FlutterError(str, (Bundle) obj2);
                    throw null;
                }
                Unit unitFlutterError = StockTradingStopTradeAnalyticsImpl.FlutterError(str, (Bundle) obj2);
                int i8 = FlutterError + 105;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 34 / 0;
                }
                return unitFlutterError;
            }
        });
    }

    private static final Unit IsEnabledMessageCompanion(String str, Bundle bundle) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "Negociar");
            bundle.putString("stop_gain", str);
            unit = Unit.INSTANCE;
            int i3 = 82 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "Negociar");
            bundle.putString("stop_gain", str);
            unit = Unit.INSTANCE;
        }
        int i4 = IsEnabledMessageCompanion + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void ColorUtilsCompanion(final String p0, final boolean p1, final boolean p2, String p3) {
        String sellFeedbackMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p3, "");
        StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel = this.IsEnabledMessageCompanion;
        if (!(!p1)) {
            sellFeedbackMessage = stockTradingStopTradeAnalyticsModel.getBuyFeedbackMessage(p3);
        } else {
            sellFeedbackMessage = stockTradingStopTradeAnalyticsModel.getSellFeedbackMessage(p3);
            int i4 = FlutterError + 95;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        final String str = sellFeedbackMessage;
        this.ColorUtilsCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda8
            private static int ToggleMessage = 1;
            private static int WakelockPlusApi;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ToggleMessage + 33;
                WakelockPlusApi = i7 % 128;
                int i8 = i7 % 2;
                Object obj2 = null;
                String str2 = str;
                StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl = this;
                if (i8 != 0) {
                    StockTradingStopTradeAnalyticsImpl.FlutterError(str2, stockTradingStopTradeAnalyticsImpl, p1, p2, p0, (Bundle) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = StockTradingStopTradeAnalyticsImpl.FlutterError(str2, stockTradingStopTradeAnalyticsImpl, p1, p2, p0, (Bundle) obj);
                int i9 = ToggleMessage + 39;
                WakelockPlusApi = i9 % 128;
                if (i9 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        });
    }

    private static final Unit ColorUtilsCompanion(String str, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, boolean z2, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getItemVariantFormatted(z, z2));
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getStopType(z2));
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void IsEnabledMessage(final boolean p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion(this.ColorUtils, p0, (Bundle) obj);
                int i5 = ColorUtilsCompanion + 119;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 48 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "Termo Aceito");
        bundle.putString("stop_loss", "Confirmado");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void IsEnabledMessageCompanion(final String p0, boolean p1, final boolean p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final String feedbackValue = this.IsEnabledMessageCompanion.getFeedbackValue(p1);
        this.ColorUtilsCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 0;
            private static int Messages_gKt = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = Messages_gKt + 121;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingStopTradeAnalyticsImpl.IsEnabledMessage(feedbackValue, p0, this, p2, (Bundle) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = StockTradingStopTradeAnalyticsImpl.IsEnabledMessage(feedbackValue, p0, this, p2, (Bundle) obj);
                int i4 = ColorUtilsCompanion + 103;
                Messages_gKt = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 82 / 0;
                }
                return unitIsEnabledMessage;
            }
        });
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(String str, String str2, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Erro");
        bundle.putString("Bolsa_Ativos", sb.toString());
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getStopType(z));
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void FlutterError(final String p0, boolean p1, boolean p2) {
        final String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final String feedbackValue = this.IsEnabledMessageCompanion.getFeedbackValue(p1);
        if (p2) {
            int i2 = IsEnabledMessageCompanion + 83;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 3;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = "post_trade_stop_loss_gain";
        } else {
            str = "post_trade_stop_loss";
        }
        this.ColorUtilsCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    StockTradingStopTradeAnalyticsImpl.FlutterError(feedbackValue, str, p0, (Bundle) obj);
                    throw null;
                }
                Unit unitFlutterError = StockTradingStopTradeAnalyticsImpl.FlutterError(feedbackValue, str, p0, (Bundle) obj);
                int i9 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return unitFlutterError;
            }
        });
    }

    private static final Unit IsEnabledMessageCompanion(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Erro");
        bundle.putString("screen", sb.toString());
        bundle.putString(str2, str3);
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void IsEnabledMessage(final String p0, boolean p1, final boolean p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final String feedbackValue = this.IsEnabledMessageCompanion.getFeedbackValue(p1);
        this.ColorUtilsCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = WakelockPlusApiCompanion + 99;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtilsCompanion = StockTradingStopTradeAnalyticsImpl.ColorUtilsCompanion(feedbackValue, p0, this, p2, (Bundle) obj);
                    int i4 = 11 / 0;
                } else {
                    unitColorUtilsCompanion = StockTradingStopTradeAnalyticsImpl.ColorUtilsCompanion(feedbackValue, p0, this, p2, (Bundle) obj);
                }
                int i5 = FlutterError + 109;
                WakelockPlusApiCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ToggleMessageCompanion(String str, String str2, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Tentar novamente");
        bundle.putString("Bolsa_Ativos", sb.toString());
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getStopType(z));
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void ColorUtils(final String p0, boolean p1, boolean p2) {
        final String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final String feedbackValue = this.IsEnabledMessageCompanion.getFeedbackValue(p1);
        if (!(!p2)) {
            int i4 = IsEnabledMessageCompanion + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str = "post_trade_stop_loss_gain";
        } else {
            str = "post_trade_stop_loss";
        }
        this.ColorUtilsCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                Unit unitColorUtilsCompanion = StockTradingStopTradeAnalyticsImpl.ColorUtilsCompanion(feedbackValue, str, p0, (Bundle) obj);
                int i9 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i6 = IsEnabledMessageCompanion + 109;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Tentar novamente");
        bundle.putString("screen", sb.toString());
        bundle.putString(str2, str3);
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl = (StockTradingStopTradeAnalyticsImpl) objArr[2];
        boolean zBooleanValue = ((Boolean) objArr[3]).booleanValue();
        Bundle bundle = (Bundle) objArr[4];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Sucesso");
        bundle.putString("Bolsa_Ativos", sb.toString());
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getStopType(zBooleanValue));
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final String str;
        StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl = (StockTradingStopTradeAnalyticsImpl) objArr[0];
        final String str2 = (String) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[3]).booleanValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str2, "");
        final String feedbackValue = stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getFeedbackValue(zBooleanValue);
        if (!(!zBooleanValue2)) {
            int i2 = FlutterError + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            str = "post_trade_stop_loss_gain";
        } else {
            int i4 = FlutterError + 47;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = "post_trade_stop_loss";
        }
        stockTradingStopTradeAnalyticsImpl.ColorUtilsCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 117;
                IsEnabledMessage = i7 % 128;
                Object obj2 = null;
                if (i7 % 2 != 0) {
                    StockTradingStopTradeAnalyticsImpl.ColorUtils(feedbackValue, str, str2, (Bundle) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = StockTradingStopTradeAnalyticsImpl.ColorUtils(feedbackValue, str, str2, (Bundle) obj);
                int i8 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        });
        return null;
    }

    private static final Unit WakelockPlusApi(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Sucesso");
        bundle.putString("screen", sb.toString());
        bundle.putString(str2, str3);
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 22 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl = (StockTradingStopTradeAnalyticsImpl) objArr[0];
        final StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel = (StockTradingStopTradeAnalyticsModel) objArr[1];
        final boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        final boolean zBooleanValue2 = ((Boolean) objArr[3]).booleanValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsModel, "");
        stockTradingStopTradeAnalyticsImpl.ColorUtilsCompanion.FlutterError("purchase", new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int Messages_gKt = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = Messages_gKt + 15;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingStopTradeAnalyticsImpl.ColorUtils(stockTradingStopTradeAnalyticsModel, stockTradingStopTradeAnalyticsImpl, zBooleanValue, zBooleanValue2, (Bundle) obj);
                    throw null;
                }
                Unit unitColorUtils = StockTradingStopTradeAnalyticsImpl.ColorUtils(stockTradingStopTradeAnalyticsModel, stockTradingStopTradeAnalyticsImpl, zBooleanValue, zBooleanValue2, (Bundle) obj);
                int i4 = Messages_gKt + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        });
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, boolean z2, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsModel, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString(FirebaseAnalytics.Param.TRANSACTION_ID, stockTradingStopTradeAnalyticsModel.getOrderId());
        bundle.putString(FirebaseAnalytics.Param.CURRENCY, "BRL");
        bundle.putString("total_value", stockTradingStopTradeAnalyticsModel.getTotalValue());
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, stockTradingStopTradeAnalyticsModel.getTicker());
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, stockTradingStopTradeAnalyticsModel.getDueDate());
        bundle.putString(FirebaseAnalytics.Param.ITEM_CATEGORY, "RV");
        String lowerCase = stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getItemVariantFormatted(z, z2).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, lowerCase);
        bundle.putDouble("item_price", stockTradingStopTradeAnalyticsModel.getPrice());
        bundle.putDouble("item_price_stop", stockTradingStopTradeAnalyticsModel.getPriceStop());
        bundle.putDouble("item_quantity", stockTradingStopTradeAnalyticsModel.getQuantity());
        bundle.putDouble("item_price_trigger", stockTradingStopTradeAnalyticsModel.getPriceStop());
        if (z2 && stockTradingStopTradeAnalyticsModel.getPriceGain() != null) {
            int i2 = FlutterError + 47;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                stockTradingStopTradeAnalyticsModel.getPriceTriggerGain();
                throw null;
            }
            if (stockTradingStopTradeAnalyticsModel.getPriceTriggerGain() != null) {
                bundle.putDouble("item_price_gain", stockTradingStopTradeAnalyticsModel.getPriceGain().doubleValue());
                bundle.putDouble("item_price_trigger_gain", stockTradingStopTradeAnalyticsModel.getPriceTriggerGain().doubleValue());
            }
        }
        Unit unit = Unit.INSTANCE;
        int i3 = FlutterError + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl = (StockTradingStopTradeAnalyticsImpl) objArr[0];
        final StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel = (StockTradingStopTradeAnalyticsModel) objArr[1];
        final boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        final boolean zBooleanValue2 = ((Boolean) objArr[3]).booleanValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsModel, "");
        stockTradingStopTradeAnalyticsImpl.ColorUtilsCompanion.FlutterError(FirebaseAnalytics.Event.ADD_TO_CART, new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl$$ExternalSyntheticLambda13
            private static int IsEnabledMessage = 0;
            private static int ToggleMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessage + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingStopTradeAnalyticsImpl.IsEnabledMessage(stockTradingStopTradeAnalyticsModel, stockTradingStopTradeAnalyticsImpl, zBooleanValue, zBooleanValue2, (Bundle) obj);
                int i5 = ToggleMessage + 111;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 17 / 0;
                }
                return unitIsEnabledMessage;
            }
        });
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
        return null;
    }

    private static final Unit ColorUtilsCompanion(StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, boolean z2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsModel, "");
        Intrinsics.checkNotNullParameter(stockTradingStopTradeAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString(FirebaseAnalytics.Param.CURRENCY, "BRL");
        bundle.putString("total_value", stockTradingStopTradeAnalyticsModel.getTotalValue());
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, stockTradingStopTradeAnalyticsModel.getTicker());
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, stockTradingStopTradeAnalyticsModel.getDueDate());
        bundle.putString(FirebaseAnalytics.Param.ITEM_CATEGORY, "RV");
        String lowerCase = stockTradingStopTradeAnalyticsImpl.IsEnabledMessageCompanion.getItemVariantFormatted(z, z2).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, lowerCase);
        bundle.putDouble("item_price", stockTradingStopTradeAnalyticsModel.getPrice());
        bundle.putDouble("item_price_stop", stockTradingStopTradeAnalyticsModel.getPriceStop());
        bundle.putDouble("item_quantity", stockTradingStopTradeAnalyticsModel.getQuantity());
        bundle.putDouble("item_price_trigger", stockTradingStopTradeAnalyticsModel.getPriceStop());
        if (z2 && stockTradingStopTradeAnalyticsModel.getPriceGain() != null) {
            int i4 = IsEnabledMessageCompanion + 55;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                stockTradingStopTradeAnalyticsModel.getPriceTriggerGain();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (stockTradingStopTradeAnalyticsModel.getPriceTriggerGain() != null) {
                bundle.putDouble("item_price_gain", stockTradingStopTradeAnalyticsModel.getPriceGain().doubleValue());
                bundle.putDouble("item_price_trigger_gain", stockTradingStopTradeAnalyticsModel.getPriceTriggerGain().doubleValue());
                int i5 = IsEnabledMessageCompanion + 95;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        return Unit.INSTANCE;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl = (StockTradingStopTradeAnalyticsImpl) objArr[2];
        boolean zBooleanValue = ((Boolean) objArr[3]).booleanValue();
        Bundle bundle = (Bundle) objArr[4];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(str, str2, stockTradingStopTradeAnalyticsImpl, zBooleanValue, bundle);
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return unitToggleMessage;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void IsEnabledMessageCompanion(boolean p0) {
        IsEnabledMessageCompanion(new Object[]{this, Boolean.valueOf(p0)}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), 1470919225, -1470919224, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void WakelockPlusApi(String p0, boolean p1, boolean p2) {
        IsEnabledMessageCompanion(new Object[]{this, p0, Boolean.valueOf(p1), Boolean.valueOf(p2)}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), 1168424071, -1168424066, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void WakelockPlusApiCompanion(String p0, boolean p1, boolean p2) {
        IsEnabledMessageCompanion(new Object[]{this, p0, Boolean.valueOf(p1), Boolean.valueOf(p2)}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), 213982452, -213982450, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void FlutterError(StockTradingStopTradeAnalyticsModel p0, boolean p1, boolean p2) {
        IsEnabledMessageCompanion(new Object[]{this, p0, Boolean.valueOf(p1), Boolean.valueOf(p2)}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), 1804089540, -1804089536, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void ColorUtils(StockTradingStopTradeAnalyticsModel p0, boolean p1, boolean p2) {
        IsEnabledMessageCompanion(new Object[]{this, p0, Boolean.valueOf(p1), Boolean.valueOf(p2)}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), -1998208662, 1998208662, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics
    public final void ColorUtils() {
        IsEnabledMessageCompanion(new Object[]{this}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), -738122323, 738122331, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
    }

    private static final Unit WakelockPlusApi(String str, String str2, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, Bundle bundle) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{str, str2, stockTradingStopTradeAnalyticsImpl, Boolean.valueOf(z), bundle}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), -1771349622, 1771349629, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
    }

    private static final Unit IsEnabledMessage(StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, Bundle bundle) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{stockTradingStopTradeAnalyticsImpl, Boolean.valueOf(z), bundle}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), -750097086, 750097092, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
    }

    static {
        int i = WakelockPlusApiCompanion + 121;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit ColorUtils(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(str, str2, str3, bundle);
        int i4 = FlutterError + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, String str2, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, stockTradingStopTradeAnalyticsImpl, z, bundle);
        int i4 = IsEnabledMessageCompanion + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, boolean z2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingStopTradeAnalyticsModel, stockTradingStopTradeAnalyticsImpl, z, z2, bundle);
        int i4 = IsEnabledMessageCompanion + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(str, bundle);
        int i4 = FlutterError + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(new Object[]{stockTradingStopTradeAnalyticsImpl, Boolean.valueOf(z), bundle}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), -750097086, 750097092, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
        int i4 = FlutterError + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(str, str2, str3, bundle);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, str3, bundle);
        int i3 = FlutterError + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(str, str2, str3, bundle);
        int i4 = FlutterError + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(String str, String str2, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, Bundle bundle) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{str, str2, stockTradingStopTradeAnalyticsImpl, Boolean.valueOf(z), bundle}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), -1602068858, 1602068861, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(String str, String str2, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(new Object[]{str, str2, stockTradingStopTradeAnalyticsImpl, Boolean.valueOf(z), bundle}, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), -1771349622, 1771349629, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
        int i4 = IsEnabledMessageCompanion + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(bundle);
        int i4 = FlutterError + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(String str, String str2, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessageCompanion(str, str2, stockTradingStopTradeAnalyticsImpl, z, bundle);
            throw null;
        }
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(str, str2, stockTradingStopTradeAnalyticsImpl, z, bundle);
        int i3 = IsEnabledMessageCompanion + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit FlutterError(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, bundle);
        int i4 = FlutterError + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, boolean z2, String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(stockTradingStopTradeAnalyticsImpl, z, z2, str, bundle);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockTradingStopTradeAnalyticsImpl, z, z2, str, bundle);
        int i3 = FlutterError + 21;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, boolean z2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingStopTradeAnalyticsModel, stockTradingStopTradeAnalyticsImpl, z, z2, bundle);
        int i4 = FlutterError + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(str, bundle);
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        int i5 = FlutterError + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit FlutterError(String str, StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl, boolean z, boolean z2, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(str, stockTradingStopTradeAnalyticsImpl, z, z2, str2, bundle);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(str, stockTradingStopTradeAnalyticsImpl, z, z2, str2, bundle);
        int i3 = IsEnabledMessageCompanion + 93;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }
}
