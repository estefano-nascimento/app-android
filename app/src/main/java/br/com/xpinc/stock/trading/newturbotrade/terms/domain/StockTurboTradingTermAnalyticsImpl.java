package br.com.xpinc.stock.trading.newturbotrade.terms.domain;

import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.stock.commons.extensions.StringExtensionsKt;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0015\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/StockTurboTradingTermAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/StockTurboTradingTermAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermActivity;", "p1", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "p2", "", "p3", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;Ljava/lang/String;)V", "", "IsEnabledMessage", "()V", "FlutterError", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermActivity;", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTurboTradingTermAnalyticsImpl implements StockTurboTradingTermAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final StockTurboTradingTermActivity ColorUtils;
    private final IAnalytics FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IAnalyticsCache IsEnabledMessage;

    @Inject
    public StockTurboTradingTermAnalyticsImpl(IAnalytics iAnalytics, StockTurboTradingTermActivity stockTurboTradingTermActivity, IAnalyticsCache iAnalyticsCache, String str) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(stockTurboTradingTermActivity, "");
        Intrinsics.checkNotNullParameter(iAnalyticsCache, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = iAnalytics;
        this.ColorUtils = stockTurboTradingTermActivity;
        this.IsEnabledMessage = iAnalyticsCache;
        this.IsEnabledMessageCompanion = str;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.terms.domain.StockTurboTradingTermAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.IsEnabledMessage(this.ColorUtils, StringExtensionsKt.IsEnabledMessage(StringExtensionsKt.IsEnabledMessage(StringExtensionsKt.IsEnabledMessage(this.IsEnabledMessage.ColorUtilsCompanion(), this.IsEnabledMessageCompanion), "Turbo"), PendingItem.CATEGORY_TERM_STRING));
        int i4 = IsEnabledMessage + 1;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.terms.domain.StockTurboTradingTermAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final String strIsEnabledMessage = StringExtensionsKt.IsEnabledMessage(this.IsEnabledMessage.ColorUtilsCompanion(), "Turbo");
        IAnalytics.DefaultImpls.IsEnabledMessage(this.FlutterError, new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.terms.domain.StockTurboTradingTermAnalyticsImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = strIsEnabledMessage;
                if (i4 != 0) {
                    return StockTurboTradingTermAnalyticsImpl.IsEnabledMessage(str, p0, (AnalyticsImpl.AnalyticsParams) obj);
                }
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = StockTurboTradingTermAnalyticsImpl.IsEnabledMessage(str, p0, (AnalyticsImpl.AnalyticsParams) obj);
                int i5 = 9 / 0;
                return analyticsParamsIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessage + 11;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 94 / 0;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(String str, String str2, AnalyticsImpl.AnalyticsParams analyticsParams) {
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError("aceitar");
            analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str2);
            int i3 = 68 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError("aceitar");
            analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str2);
        }
        int i4 = IsEnabledMessage + 43;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsIsEnabledMessage;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/StockTurboTradingTermAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = Messages_gKt + 19;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, String str2, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(str, str2, analyticsParams);
        int i4 = IsEnabledMessage + 35;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsColorUtilsCompanion;
    }
}
