package br.com.xpinc.stock.trading.basetrade.domain;

import android.os.Bundle;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeAnalyticsModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.client.request.BuildersKt;
import java.util.Arrays;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\fJ/\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0012J'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0012J'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0012J\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u000e\u0010\u0015J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\n\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "p1", "p2", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "p3", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeAnalyticsModel;", "(Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeAnalyticsModel;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockBaseTradeAnalyticsImpl implements StockBaseTradeAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalytics ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~i4;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i3 | i2);
        int i12 = i4 | i11;
        int i13 = (~(i4 | i2)) | (~(i7 | i8 | i9)) | i11 | (~(i3 | i4));
        int i14 = i3 + i2 + i + (1272450877 * i5) + ((-51365948) * i6);
        int i15 = i14 * i14;
        int i16 = ((-261444822) * i3) + 922746880 + ((-1437248296) * i2) + ((-1175803474) * i10) + (i12 * 587901737) + (587901737 * i13) + ((-849346560) * i) + ((-1881145344) * i5) + ((-578813952) * i6) + ((-124846080) * i15);
        int i17 = (i3 * 1187242746) + 1002376400 + (i2 * 1187242392) + (i10 * (-354)) + (i12 * 177) + (i13 * 177) + (i * 1187242569) + (i5 * (-1484311963)) + (i6 * 1141305060) + (i15 * 516358144);
        switch (i16 + (i17 * i17 * (-861863936))) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                StockBaseTradeAnalyticsModel stockBaseTradeAnalyticsModel = (StockBaseTradeAnalyticsModel) objArr[0];
                Bundle bundle = (Bundle) objArr[1];
                int i18 = 2 % 2;
                Intrinsics.checkNotNullParameter(stockBaseTradeAnalyticsModel, "");
                Intrinsics.checkNotNullParameter(bundle, "");
                bundle.putString(FirebaseAnalytics.Param.CURRENCY, "BRL");
                bundle.putString("total_value", stockBaseTradeAnalyticsModel.getTotalValue());
                bundle.putString(FirebaseAnalytics.Param.ITEM_ID, stockBaseTradeAnalyticsModel.getTicker());
                bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, stockBaseTradeAnalyticsModel.getStockName());
                bundle.putString(FirebaseAnalytics.Param.ITEM_CATEGORY, "RV");
                String side = stockBaseTradeAnalyticsModel.getSide();
                String orderType = stockBaseTradeAnalyticsModel.getOrderType();
                StringBuilder sb = new StringBuilder();
                sb.append(side);
                sb.append(" ");
                sb.append(orderType);
                bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, sb.toString());
                bundle.putDouble("item_price", stockBaseTradeAnalyticsModel.getPrice());
                bundle.putDouble("item_quantity", stockBaseTradeAnalyticsModel.getQuantity());
                bundle.putString("item_var", stockBaseTradeAnalyticsModel.getVariationPercentage());
                bundle.putDouble("item_ult", stockBaseTradeAnalyticsModel.getLastPrice());
                bundle.putString("item_expiration", stockBaseTradeAnalyticsModel.getExpiration());
                Unit unit = Unit.INSTANCE;
                int i19 = IsEnabledMessageCompanion + 117;
                ColorUtils = i19 % 128;
                int i20 = i19 % 2;
                return unit;
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                String str3 = (String) objArr[2];
                Bundle bundle2 = (Bundle) objArr[3];
                int i21 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 51;
                ColorUtils = i22 % 128;
                int i23 = i22 % 2;
                Unit unitFlutterError = FlutterError(str, str2, str3, bundle2);
                int i24 = IsEnabledMessageCompanion + 47;
                ColorUtils = i24 % 128;
                int i25 = i24 % 2;
                return unitFlutterError;
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                return FlutterError(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    @Inject
    public StockBaseTradeAnalyticsImpl(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtils = iAnalytics;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockBaseTradeAnalyticsImpl stockBaseTradeAnalyticsImpl = (StockBaseTradeAnalyticsImpl) objArr[0];
        final String str = (String) objArr[1];
        final String str2 = (String) objArr[2];
        String str3 = (String) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        stockBaseTradeAnalyticsImpl.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    StockBaseTradeAnalyticsImpl.ColorUtils(str, str2, (Bundle) obj);
                    throw null;
                }
                Unit unitColorUtils = StockBaseTradeAnalyticsImpl.ColorUtils(str, str2, (Bundle) obj);
                int i4 = ColorUtilsCompanion + 15;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 89 / 0;
                }
                return unitColorUtils;
            }
        });
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
        return null;
    }

    private static final Unit Messages_gKt(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", "Menu Tipo de Ordem");
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, str2);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StringBuilder sb = new StringBuilder("Ordem ");
        sb.append(p0);
        final String string = sb.toString();
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    StockBaseTradeAnalyticsImpl.FlutterError(string, (Bundle) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = StockBaseTradeAnalyticsImpl.FlutterError(string, (Bundle) obj);
                int i4 = IsEnabledMessage + 113;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        });
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 72 / 0;
        }
    }

    private static final Unit IsEnabledMessage(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "Menu Tipo de Ordem");
            bundle.putString("editar_ordem", str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "Menu Tipo de Ordem");
        bundle.putString("editar_ordem", str);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void IsEnabledMessage(final String p0, final String p1, final String p2, final String p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 117;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockBaseTradeAnalyticsImpl.IsEnabledMessageCompanion(p3, p2, p1, p0, (Bundle) obj);
                int i5 = ToggleMessageCompanion + 37;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        String str3 = (String) objArr[2];
        String str4 = (String) objArr[3];
        Bundle bundle = (Bundle) objArr[4];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", "Negociar");
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, str2);
        bundle.putString("view_options", str3);
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        sb.append(" ");
        sb.append(lowerCase);
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, sb.toString());
        bundle.putString("teste_ab", "v_nova_boleta_limitada");
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void IsEnabledMessageCompanion(final String p0, final String p1, final String p2, final String p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 0;
            private static int WakelockPlusApi = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = WakelockPlusApi + 111;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                if (i4 == 0) {
                    return StockBaseTradeAnalyticsImpl.IsEnabledMessage(str, p2, p1, p3, (Bundle) obj);
                }
                StockBaseTradeAnalyticsImpl.IsEnabledMessage(str, p2, p1, p3, (Bundle) obj);
                throw null;
            }
        });
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(String str, String str2, String str3, String str4, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, str3);
        if (str4 != null) {
            int i4 = IsEnabledMessageCompanion + 89;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            bundle.putString("service_id", str4);
        }
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void ColorUtils(String p0, final String p1, final String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("Enviar ordem de %s -", Arrays.copyOf(new Object[]{p0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Sucesso");
        final String string = sb.toString();
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockBaseTradeAnalyticsImpl.ColorUtils(string, p2, p1, (Bundle) obj);
                int i5 = ColorUtils + 69;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        });
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit WakelockPlusApiCompanion(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, str3);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void IsEnabledMessage(String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("Enviar ordem de %s -", Arrays.copyOf(new Object[]{p0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Sucesso");
        final String string = sb.toString();
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockBaseTradeAnalyticsImpl.IsEnabledMessageCompanion(new Object[]{string, p1, (Bundle) obj}, BuildersKt.IsEnabledMessage(), -647597356, 647597359, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                int i5 = ColorUtilsCompanion + 99;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit WakelockPlusApi(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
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

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void ColorUtilsCompanion(String p0, final String p1, final String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("Enviar ordem de %s -", Arrays.copyOf(new Object[]{p0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Erro");
        final String string = sb.toString();
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StockBaseTradeAnalyticsImpl.IsEnabledMessageCompanion(new Object[]{string, p1, p2, (Bundle) obj}, BuildersKt.IsEnabledMessage(), -1887901972, 1887901976, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                }
                int i4 = 40 / 0;
                return (Unit) StockBaseTradeAnalyticsImpl.IsEnabledMessageCompanion(new Object[]{string, p1, p2, (Bundle) obj}, BuildersKt.IsEnabledMessage(), -1887901972, 1887901976, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
            }
        });
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, str2);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str3);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void FlutterError(String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("Enviar ordem de %s -", Arrays.copyOf(new Object[]{p0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Erro");
        final String string = sb.toString();
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 119;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockBaseTradeAnalyticsImpl.FlutterError(string, p1, (Bundle) obj);
                int i5 = IsEnabledMessage + 111;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 77 / 0;
                }
                return unitFlutterError;
            }
        });
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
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
        int i3 = ColorUtils + 51;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 58 / 0;
        }
        return unit2;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void IsEnabledMessageCompanion(String p0, final String p1, final String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("Enviar ordem de %s -", Arrays.copyOf(new Object[]{p0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" Tentar novamente");
        final String string = sb.toString();
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                String str2 = string;
                if (i4 != 0) {
                    return StockBaseTradeAnalyticsImpl.IsEnabledMessageCompanion(str2, p2, p1, (Bundle) obj);
                }
                StockBaseTradeAnalyticsImpl.IsEnabledMessageCompanion(str2, p2, p1, (Bundle) obj);
                throw null;
            }
        });
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(PendingItem.CATEGORY_ORDER_STRING, str3);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockBaseTradeAnalyticsImpl stockBaseTradeAnalyticsImpl = (StockBaseTradeAnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        final String str2 = (String) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format("Enviar ordem de %s -", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append(" Tentar novamente");
        final String string = sb.toString();
        stockBaseTradeAnalyticsImpl.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                String str4 = string;
                if (i4 != 0) {
                    return StockBaseTradeAnalyticsImpl.IsEnabledMessage(str4, str2, (Bundle) obj);
                }
                StockBaseTradeAnalyticsImpl.IsEnabledMessage(str4, str2, (Bundle) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit ToggleMessage(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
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

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void IsEnabledMessage(final StockBaseTradeAnalyticsModel p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError("purchase", new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 19;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeAnalyticsModel stockBaseTradeAnalyticsModel = p0;
                Bundle bundle = (Bundle) obj;
                if (i4 != 0) {
                    return StockBaseTradeAnalyticsImpl.FlutterError(stockBaseTradeAnalyticsModel, bundle);
                }
                StockBaseTradeAnalyticsImpl.FlutterError(stockBaseTradeAnalyticsModel, bundle);
                throw null;
            }
        });
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(StockBaseTradeAnalyticsModel stockBaseTradeAnalyticsModel, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeAnalyticsModel, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString(FirebaseAnalytics.Param.TRANSACTION_ID, stockBaseTradeAnalyticsModel.getOrderId());
        bundle.putString(FirebaseAnalytics.Param.CURRENCY, "BRL");
        bundle.putString("total_value", stockBaseTradeAnalyticsModel.getTotalValue());
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, stockBaseTradeAnalyticsModel.getTicker());
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, stockBaseTradeAnalyticsModel.getStockName());
        bundle.putString(FirebaseAnalytics.Param.ITEM_CATEGORY, "RV");
        String side = stockBaseTradeAnalyticsModel.getSide();
        String orderType = stockBaseTradeAnalyticsModel.getOrderType();
        StringBuilder sb = new StringBuilder();
        sb.append(side);
        sb.append(" ");
        sb.append(orderType);
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, sb.toString());
        bundle.putDouble("item_price", stockBaseTradeAnalyticsModel.getPrice());
        bundle.putDouble("item_quantity", stockBaseTradeAnalyticsModel.getQuantity());
        bundle.putString("item_var", stockBaseTradeAnalyticsModel.getVariationPercentage());
        bundle.putDouble("item_ult", stockBaseTradeAnalyticsModel.getLastPrice());
        bundle.putString("item_expiration", stockBaseTradeAnalyticsModel.getExpiration());
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void FlutterError(final StockBaseTradeAnalyticsModel p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError(FirebaseAnalytics.Event.ADD_TO_CART, new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessageCompanion = StockBaseTradeAnalyticsImpl.IsEnabledMessageCompanion(p0, (Bundle) obj);
                    int i4 = 59 / 0;
                } else {
                    unitIsEnabledMessageCompanion = StockBaseTradeAnalyticsImpl.IsEnabledMessageCompanion(p0, (Bundle) obj);
                }
                int i5 = ColorUtils + 31;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(str, str2, bundle);
        int i4 = ColorUtils + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void FlutterError(String p0, String p1, String p2) {
        IsEnabledMessageCompanion(new Object[]{this, p0, p1, p2}, BuildersKt.IsEnabledMessage(), 518185322, -518185316, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics
    public final void IsEnabledMessageCompanion(String p0, String p1) {
        IsEnabledMessageCompanion(new Object[]{this, p0, p1}, BuildersKt.IsEnabledMessage(), 302981329, -302981328, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    private static final Unit ColorUtils(StockBaseTradeAnalyticsModel stockBaseTradeAnalyticsModel, Bundle bundle) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{stockBaseTradeAnalyticsModel, bundle}, BuildersKt.IsEnabledMessage(), 1591045298, -1591045296, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    private static final Unit IsEnabledMessageCompanion(String str, String str2, Bundle bundle) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{str, str2, bundle}, BuildersKt.IsEnabledMessage(), 1017753898, -1017753898, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    private static final Unit FlutterError(String str, String str2, String str3, String str4, Bundle bundle) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{str, str2, str3, str4, bundle}, BuildersKt.IsEnabledMessage(), -620854628, 620854633, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 9;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, String str2, String str3, String str4, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(str, str2, str3, str4, bundle);
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(str, str2, bundle);
        if (i3 == 0) {
            int i4 = 1 / 0;
        }
        int i5 = ColorUtils + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, String str2, String str3, Bundle bundle) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{str, str2, str3, bundle}, BuildersKt.IsEnabledMessage(), -1887901972, 1887901976, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    public static /* synthetic */ Unit FlutterError(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(str, bundle);
        }
        IsEnabledMessage(str, bundle);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, String str2, String str3, String str4, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(new Object[]{str, str2, str3, str4, bundle}, BuildersKt.IsEnabledMessage(), -620854628, 620854633, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(str, str2, str3, bundle);
        int i4 = ColorUtils + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit FlutterError(StockBaseTradeAnalyticsModel stockBaseTradeAnalyticsModel, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockBaseTradeAnalyticsModel, bundle);
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit FlutterError(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(new Object[]{str, str2, bundle}, BuildersKt.IsEnabledMessage(), 1017753898, -1017753898, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
        int i4 = IsEnabledMessageCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBaseTradeAnalyticsModel stockBaseTradeAnalyticsModel, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessageCompanion(new Object[]{stockBaseTradeAnalyticsModel, bundle}, BuildersKt.IsEnabledMessage(), 1591045298, -1591045296, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(String str, String str2, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(str, str2, bundle);
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(String str, String str2, Bundle bundle) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{str, str2, bundle}, BuildersKt.IsEnabledMessage(), -647597356, 647597359, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(String str, String str2, String str3, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(str, str2, str3, bundle);
        int i4 = ColorUtils + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanion;
    }
}
