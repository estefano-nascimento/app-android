package br.com.xpinc.stock.analysis.watchlist.create.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisSymbolSearchAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisSymbolSearchAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "ColorUtilsCompanion", "()V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "FlutterError", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisSymbolSearchAnalyticsImpl implements StockAnalysisSymbolSearchAnalytics {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Analytics FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpIncBrandsRepository IsEnabledMessageCompanion;

    @Inject
    public StockAnalysisSymbolSearchAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.FlutterError = analytics;
        this.IsEnabledMessageCompanion = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisSymbolSearchAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisSymbolSearchAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = StockAnalysisSymbolSearchAnalyticsImpl.IsEnabledMessageCompanion(this.FlutterError, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 51;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilderIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(StockAnalysisSymbolSearchAnalyticsImpl stockAnalysisSymbolSearchAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisSymbolSearchAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = stockAnalysisSymbolSearchAnalyticsImpl.IsEnabledMessageCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - buscar ticker");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "StockAnalysisWatchlistSymbolSearchFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Ativos", "Buscar Ativos");
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisSymbolSearchAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApiCompanion + 29;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(StockAnalysisSymbolSearchAnalyticsImpl stockAnalysisSymbolSearchAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(stockAnalysisSymbolSearchAnalyticsImpl, customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }
}
