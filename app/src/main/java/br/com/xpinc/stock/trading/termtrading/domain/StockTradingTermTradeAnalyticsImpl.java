package br.com.xpinc.stock.trading.termtrading.domain;

import android.os.Bundle;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTradeAnalyticsModel;
import com.google.android.material.transition.FadeModeEvaluators;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0001!B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\u000bJ\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\tH\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\tH\u0016J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\tH\u0016J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\tH\u0016J\u0010\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeAnalytics;", "analytics", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "sendScreenView", "", "ticker", "", "message", "sendScreenView$termtrading_release", "sendSuccessListTermScreenView", "sendErrorListTermScreenView", "sendClosedMarketListTermScreenView", "sendEmptyListTermScreenView", "sendTermNoItemSelectedScreenView", "sendTradingTermTradeScreenView", "sendOverviewScreenView", "infoViewType", "sendSuccessFeedbackScreenView", "sendSuccessFeedbackEventClick", "event", "sendErrorFeedbackScreenView", "sendErrorFeedbackEventClick", "sendErrorTimeoutFeedbackScreenView", "sendErrorTimeoutFeedbackEventClick", "sendErrorClosedMarketFeedbackScreenView", "sendErrorClosedMarketFeedbackEventClick", "sendSendOrderPurchaseEvent", "model", "Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTradeAnalyticsModel;", "sendSendOrderAddToCartEvent", "Companion", "termtrading_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTermTradeAnalyticsImpl implements StockTradingTermTradeAnalytics {
    private static int ColorUtilsCompanion = 0;
    public static final Companion FlutterError = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;
    private final IAnalytics ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i3);
        int i9 = ~i3;
        int i10 = i8 | (~(i9 | i5));
        int i11 = ~(i9 | i);
        int i12 = i10 | i11;
        int i13 = ~i5;
        int i14 = i11 | (~(i13 | i));
        int i15 = (~(i3 | i7 | i13)) | (~(i13 | i9 | i));
        int i16 = i5 + i + i4 + ((-1369571145) * i2) + ((-720088171) * i6);
        int i17 = i16 * i16;
        int i18 = (((-954023988) * i5) - 252706816) + ((-260227018) * i) + ((-346898485) * i12) + (i14 * 346898485) + (346898485 * i15) + ((-607125504) * i4) + (565182464 * i2) + (1611661312 * i6) + ((-409206784) * i17);
        int i19 = ((i5 * (-1931095572)) - 2087550970) + (i * (-1931094842)) + (i12 * (-365)) + (i14 * 365) + (i15 * 365) + (i4 * (-1931095207)) + (i2 * (-789048161)) + (i6 * 356376013) + (i17 * 423362560);
        switch (i18 + (i19 * i19 * (-1901854720))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return Messages_gKt(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public StockTradingTermTradeAnalyticsImpl(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtils = iAnalytics;
    }

    private static /* synthetic */ void ColorUtilsCompanion(StockTradingTermTradeAnalyticsImpl stockTradingTermTradeAnalyticsImpl, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(-2130084501, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 2130084504, new Object[]{stockTradingTermTradeAnalyticsImpl, str, null}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        } else {
            ColorUtilsCompanion(-2130084501, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 2130084504, new Object[]{stockTradingTermTradeAnalyticsImpl, str, null}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
            int i3 = 40 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final String string;
        StockTradingTermTradeAnalyticsImpl stockTradingTermTradeAnalyticsImpl = (StockTradingTermTradeAnalyticsImpl) objArr[0];
        final String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        if (str2 != null) {
            StringBuilder sb = new StringBuilder("Negociar - ");
            sb.append(str2);
            string = sb.toString();
        } else {
            string = "Negociar";
        }
        stockTradingTermTradeAnalyticsImpl.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda13
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    unit = (Unit) StockTradingTermTradeAnalyticsImpl.ColorUtilsCompanion(-354458430, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 354458431, new Object[]{string, str, (Bundle) obj}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
                    int i6 = 33 / 0;
                } else {
                    unit = (Unit) StockTradingTermTradeAnalyticsImpl.ColorUtilsCompanion(-354458430, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 354458431, new Object[]{string, str, (Bundle) obj}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
                }
                int i7 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 34 / 0;
                }
                return unit;
            }
        });
        int i4 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit ICustomTabsCallback(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void WakelockPlusApiCompanioncodec2(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            ColorUtilsCompanion(this, str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        ColorUtilsCompanion(this, str);
        int i3 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void WakelockPlusApiCompanion(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            ColorUtilsCompanion(-2130084501, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 2130084504, new Object[]{this, str, "Nao foi possivel carregar a lista de termos"}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
            return;
        }
        Intrinsics.checkNotNullParameter(str, "");
        ColorUtilsCompanion(-2130084501, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 2130084504, new Object[]{this, str, "Nao foi possivel carregar a lista de termos"}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        int i3 = 70 / 0;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        ColorUtilsCompanion(-2130084501, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 2130084504, new Object[]{this, str, "Fora de horario"}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        ColorUtilsCompanion(-2130084501, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 2130084504, new Object[]{this, str, "Negociacao indisponivel"}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingTermTradeAnalyticsImpl stockTradingTermTradeAnalyticsImpl = (StockTradingTermTradeAnalyticsImpl) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        final String str2 = "Negociar - Selecionar um termo da lista";
        stockTradingTermTradeAnalyticsImpl.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingTermTradeAnalyticsImpl.ColorUtils(str2, str, (Bundle) obj);
                int i5 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("Bolsa_Ativos", str);
            bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
            bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingTermTradeAnalyticsImpl.IsEnabledMessageCompanion(str, (Bundle) obj);
                int i5 = FlutterError + 73;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 30 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(String str, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", "Negociar");
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
        String lowerCase = PendingItem.CATEGORY_TERM_STRING.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        StringBuilder sb = new StringBuilder("compra ");
        sb.append(lowerCase);
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, sb.toString());
        bundle.putString("teste_ab", "v_nova_boleta_limitada");
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void ColorUtilsCompanion(final String str, final String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda12
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessage = StockTradingTermTradeAnalyticsImpl.ToggleMessage(str, str2, (Bundle) obj);
                int i5 = IsEnabledMessageCompanion + 25;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitToggleMessage;
            }
        });
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ICustomTabsCallbackDefault(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", "Comprar");
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
        if (str2 != null) {
            int i2 = IsEnabledMessageCompanion + 83;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                bundle.putString("service_id", str2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            bundle.putString("service_id", str2);
            int i3 = IsEnabledMessageCompanion + 25;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i5 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 23 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        final String str2 = "Enviar ordem de compra - Sucesso";
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessageCompanion = StockTradingTermTradeAnalyticsImpl.ToggleMessageCompanion(str2, str, (Bundle) obj);
                int i5 = ColorUtils + 97;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 70 / 0;
                }
                return unitToggleMessageCompanion;
            }
        });
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ICustomTabsCallbackStub(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void ToggleMessage(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        final String str2 = "Enviar ordem de compra - Sucesso";
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitWakelockPlusApi;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitWakelockPlusApi = StockTradingTermTradeAnalyticsImpl.WakelockPlusApi(str2, str, (Bundle) obj);
                    int i4 = 26 / 0;
                } else {
                    unitWakelockPlusApi = StockTradingTermTradeAnalyticsImpl.WakelockPlusApi(str2, str, (Bundle) obj);
                }
                int i5 = IsEnabledMessageCompanion + 119;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitWakelockPlusApi;
                }
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 39 / 0;
        }
    }

    private static final Unit CoroutineDebuggingKt(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", str);
        bundle.putString("post_trade", str2);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void WakelockPlusApi(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        final String str2 = "Enviar ordem de compra - Erro";
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 37;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingTermTradeAnalyticsImpl.ColorUtilsCompanion(str2, str, (Bundle) obj);
                int i5 = FlutterError + 87;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ArtificialStackFrames(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void FlutterError(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        final String str2 = "Enviar ordem de compra - Erro";
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockTradingTermTradeAnalyticsImpl.ColorUtilsCompanion(25061808, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -25061806, new Object[]{str2, str, (Bundle) obj}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
                int i4 = FlutterError + 65;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unit;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", str);
        bundle.putString("post_trade", str2);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void ToggleMessageCompanion(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        final String str2 = "Enviar ordem de compra - Tentar novamente";
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApiCompanioncodec2 = StockTradingTermTradeAnalyticsImpl.WakelockPlusApiCompanioncodec2(str2, str, (Bundle) obj);
                int i5 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitWakelockPlusApiCompanioncodec2;
            }
        });
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit _BOUNDARY(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("Bolsa_Ativos", str);
            bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
            bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void Messages_gKt(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        final String str2 = "Enviar ordem de compra - Tentar novamente";
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 53;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTradingTermTradeAnalyticsImpl.ColorUtilsCompanion(453063464, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -453063460, new Object[]{str2, str, (Bundle) obj}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 75;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit _CREATION(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", str);
            bundle.putString("post_trade", str2);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", str);
        bundle.putString("post_trade", str2);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void ColorUtilsCompanion(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        final String str2 = "Enviar ordem de compra - Fora do horario";
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessage = StockTradingTermTradeAnalyticsImpl.IsEnabledMessage(str2, str, (Bundle) obj);
                    int i4 = 71 / 0;
                } else {
                    unitIsEnabledMessage = StockTradingTermTradeAnalyticsImpl.IsEnabledMessage(str2, str, (Bundle) obj);
                }
                int i5 = ColorUtils + 3;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Unit unit;
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("Bolsa_Ativos", str);
            bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
            bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
            unit = Unit.INSTANCE;
            int i3 = 4 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("Bolsa_Ativos", str);
            bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
            bundle.putString(PendingItem.CATEGORY_ORDER_STRING, PendingItem.CATEGORY_TERM_STRING);
            unit = Unit.INSTANCE;
        }
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void ColorUtils(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        final String str2 = "Enviar ordem de compra - Fora do horario";
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str3 = str2;
                if (i4 == 0) {
                    return StockTradingTermTradeAnalyticsImpl.Messages_gKt(str3, str, (Bundle) obj);
                }
                Unit unitMessages_gKt = StockTradingTermTradeAnalyticsImpl.Messages_gKt(str3, str, (Bundle) obj);
                int i5 = 42 / 0;
                return unitMessages_gKt;
            }
        });
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", str);
            bundle.putString("post_trade", str2);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", str);
        bundle.putString("post_trade", str2);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void ColorUtils(final StockTradingTermTradeAnalyticsModel stockTradingTermTradeAnalyticsModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeAnalyticsModel, "");
        this.ColorUtils.FlutterError("purchase", new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingTermTradeAnalyticsImpl.IsEnabledMessageCompanion(stockTradingTermTradeAnalyticsModel, (Bundle) obj);
                int i5 = IsEnabledMessage + 89;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(StockTradingTermTradeAnalyticsModel stockTradingTermTradeAnalyticsModel, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeAnalyticsModel, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString(FirebaseAnalytics.Param.TRANSACTION_ID, stockTradingTermTradeAnalyticsModel.getOrderId());
        bundle.putString("total_value", stockTradingTermTradeAnalyticsModel.getTotalValue());
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, stockTradingTermTradeAnalyticsModel.getTicker());
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, stockTradingTermTradeAnalyticsModel.getDueDate());
        bundle.putDouble("item_price", stockTradingTermTradeAnalyticsModel.getPrice());
        bundle.putDouble("item_quantity", stockTradingTermTradeAnalyticsModel.getQuantity());
        bundle.putString("item_var", stockTradingTermTradeAnalyticsModel.getNetChange());
        bundle.putDouble("item_ult", stockTradingTermTradeAnalyticsModel.getLastPrice());
        bundle.putString("item_tax", stockTradingTermTradeAnalyticsModel.getTax());
        bundle.putString("item_volume", stockTradingTermTradeAnalyticsModel.getVolume());
        bundle.putString(FirebaseAnalytics.Param.CURRENCY, "BRL");
        bundle.putString(FirebaseAnalytics.Param.ITEM_CATEGORY, "RV");
        String lowerCase = PendingItem.CATEGORY_TERM_STRING.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        StringBuilder sb = new StringBuilder("compra ");
        sb.append(lowerCase);
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, sb.toString());
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockTradingTermTradeAnalyticsImpl stockTradingTermTradeAnalyticsImpl = (StockTradingTermTradeAnalyticsImpl) objArr[0];
        final StockTradingTermTradeAnalyticsModel stockTradingTermTradeAnalyticsModel = (StockTradingTermTradeAnalyticsModel) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeAnalyticsModel, "");
        stockTradingTermTradeAnalyticsImpl.ColorUtils.FlutterError(FirebaseAnalytics.Event.ADD_TO_CART, new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingTermTradeAnalyticsImpl.FlutterError(stockTradingTermTradeAnalyticsModel, (Bundle) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = StockTradingTermTradeAnalyticsImpl.FlutterError(stockTradingTermTradeAnalyticsModel, (Bundle) obj);
                int i4 = IsEnabledMessageCompanion + 77;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        });
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
        return null;
    }

    private static final Unit IsEnabledMessage(StockTradingTermTradeAnalyticsModel stockTradingTermTradeAnalyticsModel, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingTermTradeAnalyticsModel, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("total_value", stockTradingTermTradeAnalyticsModel.getTotalValue());
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, stockTradingTermTradeAnalyticsModel.getTicker());
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, stockTradingTermTradeAnalyticsModel.getDueDate());
        bundle.putDouble("item_price", stockTradingTermTradeAnalyticsModel.getPrice());
        bundle.putDouble("item_quantity", stockTradingTermTradeAnalyticsModel.getQuantity());
        bundle.putString("item_var", stockTradingTermTradeAnalyticsModel.getNetChange());
        bundle.putDouble("item_ult", stockTradingTermTradeAnalyticsModel.getLastPrice());
        bundle.putString("item_tax", stockTradingTermTradeAnalyticsModel.getTax());
        bundle.putString("item_volume", stockTradingTermTradeAnalyticsModel.getVolume());
        bundle.putString(FirebaseAnalytics.Param.CURRENCY, "BRL");
        bundle.putString(FirebaseAnalytics.Param.ITEM_CATEGORY, "RV");
        String lowerCase = PendingItem.CATEGORY_TERM_STRING.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        StringBuilder sb = new StringBuilder("compra ");
        sb.append(lowerCase);
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, sb.toString());
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return _CREATION(str, str2, bundle);
        }
        _CREATION(str, str2, bundle);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(str, str2, bundle);
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(str, str2, bundle);
        int i4 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitICustomTabsCallback;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void WakelockPlusApiCodec(String str) {
        ColorUtilsCompanion(1759312393, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -1759312393, new Object[]{this, str}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics
    public final void IsEnabledMessage(StockTradingTermTradeAnalyticsModel stockTradingTermTradeAnalyticsModel) {
        ColorUtilsCompanion(485429524, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -485429516, new Object[]{this, stockTradingTermTradeAnalyticsModel}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    private void ColorUtils(String str, String str2) {
        ColorUtilsCompanion(-2130084501, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 2130084504, new Object[]{this, str, str2}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    private static final Unit ICustomTabsCallbackStubProxy(String str, String str2, Bundle bundle) {
        return (Unit) ColorUtilsCompanion(-254249049, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 254249054, new Object[]{str, str2, bundle}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    private static final Unit WakelockPlusApiCodec(String str, String str2, Bundle bundle) {
        return (Unit) ColorUtilsCompanion(1874838595, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -1874838588, new Object[]{str, str2, bundle}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(String str, String str2, Bundle bundle) {
        return (Unit) ColorUtilsCompanion(223318671, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -223318665, new Object[]{str, str2, bundle}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    static {
        int i = IsEnabledMessage + 107;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            int i2 = 72 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(str, bundle);
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanioncodec2(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(str, str2, bundle);
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
        return unit_BOUNDARY;
    }

    public static /* synthetic */ Unit WakelockPlusApi(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(str, str2, bundle);
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitCoroutineDebuggingKt;
        }
        throw null;
    }

    public static /* synthetic */ Unit Messages_gKt(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(223318671, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -223318665, new Object[]{str, str2, bundle}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        int i4 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsCallbackStub(str, str2, bundle);
            throw null;
        }
        Unit unitICustomTabsCallbackStub = ICustomTabsCallbackStub(str, str2, bundle);
        int i3 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitICustomTabsCallbackStub;
    }

    public static /* synthetic */ Unit ToggleMessage(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsCallbackDefault(str, str2, bundle);
        }
        ICustomTabsCallbackDefault(str, str2, bundle);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(String str, String str2, Bundle bundle) {
        return (Unit) ColorUtilsCompanion(25061808, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -25061806, new Object[]{str, str2, bundle}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingTermTradeAnalyticsModel stockTradingTermTradeAnalyticsModel, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingTermTradeAnalyticsModel, bundle);
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, String str2, Bundle bundle) {
        return (Unit) ColorUtilsCompanion(453063464, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -453063460, new Object[]{str, str2, bundle}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ArtificialStackFrames(str, str2, bundle);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitArtificialStackFrames = ArtificialStackFrames(str, str2, bundle);
        int i3 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitArtificialStackFrames;
    }

    public static /* synthetic */ Unit FlutterError(String str, String str2, Bundle bundle) {
        return (Unit) ColorUtilsCompanion(-354458430, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 354458431, new Object[]{str, str2, bundle}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) ColorUtilsCompanion(1874838595, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -1874838588, new Object[]{str, str2, bundle}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        }
        Object[] objArr = {str, str2, bundle};
        int i3 = 7 / 0;
        return (Unit) ColorUtilsCompanion(1874838595, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -1874838588, objArr, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit FlutterError(StockTradingTermTradeAnalyticsModel stockTradingTermTradeAnalyticsModel, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(stockTradingTermTradeAnalyticsModel, bundle);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingTermTradeAnalyticsModel, bundle);
        int i3 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtils(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(-254249049, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 254249054, new Object[]{str, str2, bundle}, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        int i4 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }
}
