package br.com.xpinc.stock.trading.newturbotrade.domain;

import android.os.Bundle;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.stock.trading.newturbotrade.domain.model.OrderAnalytics;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\f\u0010\u0010J'\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ/\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "p1", "p2", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessage", "(Ljava/lang/String;)V", "ColorUtils", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/OrderAnalytics;", "(Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/OrderAnalytics;)V", "p3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTurboAnalyticsImpl implements StockTradingTurboAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IAnalytics FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~i4;
        int i11 = ~(i8 | i10);
        int i12 = i9 | i11;
        int i13 = (~(i4 | i8 | i2)) | (~(i7 | i5)) | (~(i10 | i7));
        int i14 = i2 + i5 + i6 + ((-1336646162) * i3) + (1706069763 * i);
        int i15 = i14 * i14;
        int i16 = ((i2 * (-1709230891)) - 203685888) + ((-1709230891) * i5) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i6) + ((-602931200) * i3) + ((-1331167232) * i) + ((-1604583424) * i15);
        int i17 = ((i2 * 112646815) - 831444653) + (i5 * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i6 * 112647075) + (i3 * (-2078048118)) + (i * (-2015059991)) + (i15 * (-829161472));
        int i18 = i16 + (i17 * i17 * (-1266417664));
        if (i18 == 1) {
            String str = (String) objArr[0];
            Bundle bundle = (Bundle) objArr[1];
            int i19 = 2 % 2;
            int i20 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i20 % 128;
            int i21 = i20 % 2;
            Unit unitColorUtils = ColorUtils(str, bundle);
            int i22 = IsEnabledMessage + 23;
            ColorUtilsCompanion = i22 % 128;
            int i23 = i22 % 2;
            return unitColorUtils;
        }
        if (i18 != 2) {
            return i18 != 3 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
        }
        StockTradingTurboAnalyticsImpl stockTradingTurboAnalyticsImpl = (StockTradingTurboAnalyticsImpl) objArr[0];
        final String str2 = (String) objArr[1];
        final String str3 = (String) objArr[2];
        final String str4 = (String) objArr[3];
        int i24 = 2 % 2;
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        stockTradingTurboAnalyticsImpl.FlutterError.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalyticsImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i25 = 2 % 2;
                int i26 = ColorUtilsCompanion + 99;
                IsEnabledMessageCompanion = i26 % 128;
                int i27 = i26 % 2;
                Unit unitFlutterError = StockTradingTurboAnalyticsImpl.FlutterError(str2, str3, str4, (Bundle) obj);
                int i28 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i28 % 128;
                int i29 = i28 % 2;
                return unitFlutterError;
            }
        });
        int i25 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i25 % 128;
        int i26 = i25 % 2;
        return null;
    }

    @Inject
    public StockTradingTurboAnalyticsImpl(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.FlutterError = iAnalytics;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics
    public final void IsEnabledMessageCompanion(final String p0, final String p1, final String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.FlutterError.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalyticsImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                if (i4 != 0) {
                    return StockTradingTurboAnalyticsImpl.IsEnabledMessage(str, p1, p2, (Bundle) obj);
                }
                StockTradingTurboAnalyticsImpl.IsEnabledMessage(str, p1, p2, (Bundle) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit Messages_gKt(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", "Menu Visualizacao Oferta");
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, str2);
        bundle.putString("view_options", str3);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 31;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                Bundle bundle = (Bundle) obj;
                if (i4 == 0) {
                    return StockTradingTurboAnalyticsImpl.IsEnabledMessageCompanion(str, bundle);
                }
                StockTradingTurboAnalyticsImpl.IsEnabledMessageCompanion(str, bundle);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "Menu Visualizacao Oferta");
            bundle.putString("editar_visualizacao", str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "Menu Visualizacao Oferta");
        bundle.putString("editar_visualizacao", str);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics
    public final void IsEnabledMessage(final String p0, final String p1, final String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.FlutterError.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalyticsImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingTurboAnalyticsImpl.IsEnabledMessageCompanion(p0, p1, p2, (Bundle) obj);
                int i5 = IsEnabledMessage + 125;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit WakelockPlusApi(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", "Menu Tipo de Ordem");
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, str2);
        bundle.putString("view_options", str3);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics
    public final void ColorUtils(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) StockTradingTurboAnalyticsImpl.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{p0, (Bundle) obj}, -884685036, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 884685037, RxAppBarLayout.ColorUtilsCompanion());
                }
                int i4 = 20 / 0;
                return (Unit) StockTradingTurboAnalyticsImpl.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{p0, (Bundle) obj}, -884685036, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 884685037, RxAppBarLayout.ColorUtilsCompanion());
            }
        });
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "Menu Tipo de Ordem");
        bundle.putString("editar_ordem", str);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics
    public final void IsEnabledMessage(final OrderAnalytics p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.FlutterError("purchase", new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalyticsImpl$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingTurboAnalyticsImpl.ColorUtils(p0, (Bundle) obj);
                if (i4 == 0) {
                    int i5 = 35 / 0;
                }
                return unitColorUtils;
            }
        });
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 49 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(OrderAnalytics orderAnalytics, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(orderAnalytics, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString(FirebaseAnalytics.Param.TRANSACTION_ID, orderAnalytics.getTransactionId());
            bundle.putString(FirebaseAnalytics.Param.CURRENCY, "BRL");
            orderAnalytics.getTotalValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(orderAnalytics, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString(FirebaseAnalytics.Param.TRANSACTION_ID, orderAnalytics.getTransactionId());
        bundle.putString(FirebaseAnalytics.Param.CURRENCY, "BRL");
        Double totalValue = orderAnalytics.getTotalValue();
        if (totalValue != null) {
            bundle.putDouble("total_value", totalValue.doubleValue());
        }
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, orderAnalytics.getQuoteName());
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, orderAnalytics.getQuoteCompany());
        bundle.putString(FirebaseAnalytics.Param.ITEM_CATEGORY, "RV");
        String buyOrSellLabel = orderAnalytics.getBuyOrSellLabel();
        String type = orderAnalytics.getType();
        StringBuilder sb = new StringBuilder();
        sb.append(buyOrSellLabel);
        sb.append(" ");
        sb.append(type);
        String string = sb.toString();
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "");
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, lowerCase);
        Double price = orderAnalytics.getPrice();
        if (price != null) {
            int i3 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            bundle.putDouble("item_price", price.doubleValue());
        }
        Double quantity = orderAnalytics.getQuantity();
        if (quantity != null) {
            int i5 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                bundle.putDouble("item_quantity", quantity.doubleValue());
                throw null;
            }
            bundle.putDouble("item_quantity", quantity.doubleValue());
        }
        bundle.putString("item_risk", orderAnalytics.getRisk());
        String variation = orderAnalytics.getVariation();
        if (variation != null) {
            bundle.putString("item_var", variation);
        }
        Double lastPrice = orderAnalytics.getLastPrice();
        if (lastPrice != null) {
            bundle.putDouble("item_ult", lastPrice.doubleValue());
            int i6 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        bundle.putString("item_expiration", orderAnalytics.getOrderExpiration());
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics
    public final void ColorUtils(final String p0, final String p1, final String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.FlutterError.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalyticsImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingTurboAnalyticsImpl.ColorUtils(p0, p1, p2, (Bundle) obj);
                int i5 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        String str3 = (String) objArr[2];
        Bundle bundle = (Bundle) objArr[3];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, str3);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics
    public final void IsEnabledMessage(final String p0, final String p1, final String p2, final String p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        this.FlutterError.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 117;
                WakelockPlusApiCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                Unit unit = (Unit) StockTradingTurboAnalyticsImpl.ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{p3, p0, p1, p2, (Bundle) obj}, 179017670, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -179017670, RxAppBarLayout.ColorUtilsCompanion());
                int i4 = WakelockPlusApiCompanion + 123;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        });
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(String str, String str2, String str3, String str4, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        StringBuilder sb = new StringBuilder("Negociar");
        sb.append(str);
        bundle.putString("Bolsa_Ativos", sb.toString());
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, str3);
        bundle.putString("view_options", str4);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApiCompanion(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", str);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" - ");
        sb.append(str3);
        bundle.putString("acompanhar_ordem", sb.toString());
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 45 / 0;
        }
        return unit;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        String str3 = (String) objArr[2];
        String str4 = (String) objArr[3];
        Bundle bundle = (Bundle) objArr[4];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(str, str2, str3, str4, bundle);
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        return unitIsEnabledMessage;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics
    public final void FlutterError(String p0, String p1, String p2) {
        ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this, p0, p1, p2}, -1757850113, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1757850115, RxAppBarLayout.ColorUtilsCompanion());
    }

    private static final Unit ColorUtilsCompanion(String str, String str2, String str3, Bundle bundle) {
        return (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{str, str2, str3, bundle}, 1576615293, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1576615290, RxAppBarLayout.ColorUtilsCompanion());
    }

    static {
        int i = ColorUtils + 123;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit ColorUtils(OrderAnalytics orderAnalytics, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(orderAnalytics, bundle);
        int i4 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(str, bundle);
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApi(str, str2, str3, bundle);
        }
        WakelockPlusApi(str, str2, str3, bundle);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(str, str2, str3, bundle);
        int i4 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit FlutterError(String str, Bundle bundle) {
        return (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{str, bundle}, -884685036, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 884685037, RxAppBarLayout.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(str, str2, str3, bundle);
        int i4 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit FlutterError(String str, String str2, String str3, String str4, Bundle bundle) {
        return (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{str, str2, str3, str4, bundle}, 179017670, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -179017670, RxAppBarLayout.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ColorUtils(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(RxAppBarLayout.ColorUtilsCompanion(), new Object[]{str, str2, str3, bundle}, 1576615293, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1576615290, RxAppBarLayout.ColorUtilsCompanion());
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
