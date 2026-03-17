package br.com.xpinc.stock.trading.simpletrading.domain;

import android.os.Bundle;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "()V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingSimpleTradeAnalyticsImpl implements StockTradingSimpleTradeAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final IAnalytics IsEnabledMessage;

    @Inject
    public StockTradingSimpleTradeAnalyticsImpl(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessage = iAnalytics;
    }

    @Override // br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 41;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingSimpleTradeAnalyticsImpl.IsEnabledMessageCompanion(p0, (Bundle) obj);
                int i5 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "Limitada - Menu Configurar Validade");
        bundle.putString("editar_validade", str);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessage.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingSimpleTradeAnalyticsImpl.IsEnabledMessageCompanion((Bundle) obj);
                int i5 = FlutterError + 119;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 97 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ativos", "Limitada - Menu Configurar Validade");
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return unit;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 79;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 49 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(str, bundle);
        int i4 = ColorUtilsCompanion + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(bundle);
        }
        ColorUtilsCompanion(bundle);
        throw null;
    }
}
