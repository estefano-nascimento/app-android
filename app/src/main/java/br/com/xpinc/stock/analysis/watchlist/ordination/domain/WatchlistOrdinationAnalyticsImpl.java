package br.com.xpinc.stock.analysis.watchlist.ordination.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/domain/WatchlistOrdinationAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/domain/WatchlistOrdinationAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "ColorUtils", "()V", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistOrdinationAnalyticsImpl implements WatchlistOrdinationAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics IsEnabledMessageCompanion;

    @Inject
    public WatchlistOrdinationAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.IsEnabledMessageCompanion = analytics;
        this.ColorUtilsCompanion = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.ordination.domain.WatchlistOrdinationAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.domain.WatchlistOrdinationAnalyticsImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistOrdinationAnalyticsImpl watchlistOrdinationAnalyticsImpl = this.FlutterError;
                CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) obj;
                if (i4 != 0) {
                    return WatchlistOrdinationAnalyticsImpl.FlutterError(watchlistOrdinationAnalyticsImpl, customAnalyticsEventBuilder);
                }
                WatchlistOrdinationAnalyticsImpl.FlutterError(watchlistOrdinationAnalyticsImpl, customAnalyticsEventBuilder);
                throw null;
            }
        });
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(WatchlistOrdinationAnalyticsImpl watchlistOrdinationAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistOrdinationAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = watchlistOrdinationAnalyticsImpl.ColorUtilsCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - ordenacao watchlist");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "WatchlistOrdinationActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Ativos", "Ordenar lista");
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.ordination.domain.WatchlistOrdinationAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.domain.WatchlistOrdinationAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 1;
                ColorUtils = i3 % 128;
                CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) obj;
                if (i3 % 2 != 0) {
                    return WatchlistOrdinationAnalyticsImpl.ColorUtilsCompanion(customAnalyticsEventBuilder);
                }
                WatchlistOrdinationAnalyticsImpl.ColorUtilsCompanion(customAnalyticsEventBuilder);
                throw null;
            }
        });
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtils(CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("app_renda-variavel-_click_%1$s", Arrays.copyOf(new Object[]{"Ordenar lista"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", "Ordenar lista");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("pagename", "Bolsa_Ativos");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_lista", "Ordenar lista");
        int i4 = ColorUtils + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/domain/WatchlistOrdinationAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApi + 3;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 16 / 0;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(WatchlistOrdinationAnalyticsImpl watchlistOrdinationAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(watchlistOrdinationAnalyticsImpl, customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtils;
    }
}
