package br.com.xpinc.stock.management.position.presentation.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.stock.commons.extensions.StringExtensionsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/management/position/presentation/domain/StockPositionFaqDetailAnalyticsImpl;", "Lbr/com/xpinc/stock/management/position/presentation/domain/StockPositionFaqDetailAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;)V", "", "IsEnabledMessage", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionFaqDetailAnalyticsImpl implements StockPositionFaqDetailAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAnalyticsCache ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Analytics IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtils;

    @Inject
    public StockPositionFaqDetailAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository, IAnalyticsCache iAnalyticsCache) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        Intrinsics.checkNotNullParameter(iAnalyticsCache, "");
        this.IsEnabledMessage = analytics;
        this.ColorUtils = xpIncBrandsRepository;
        this.ColorUtilsCompanion = iAnalyticsCache;
    }

    @Override // br.com.xpinc.stock.management.position.presentation.domain.StockPositionFaqDetailAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        final String strIsEnabledMessage = StringExtensionsKt.IsEnabledMessage(this.ColorUtilsCompanion.ColorUtilsCompanion(), "Lista-completa");
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.management.position.presentation.domain.StockPositionFaqDetailAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockPositionFaqDetailAnalyticsImpl.ColorUtilsCompanion(this.ColorUtils, strIsEnabledMessage, (CustomAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = StockPositionFaqDetailAnalyticsImpl.ColorUtilsCompanion(this.ColorUtils, strIsEnabledMessage, (CustomAnalyticsEventBuilder) obj);
                int i4 = FlutterError + 97;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtils(StockPositionFaqDetailAnalyticsImpl stockPositionFaqDetailAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFaqDetailAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = stockPositionFaqDetailAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - faq detalhe");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "StockPositionFaqDetailActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Lista-completa", str);
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/presentation/domain/StockPositionFaqDetailAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = Messages_gKt + 3;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(StockPositionFaqDetailAnalyticsImpl stockPositionFaqDetailAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(stockPositionFaqDetailAnalyticsImpl, str, customAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(stockPositionFaqDetailAnalyticsImpl, str, customAnalyticsEventBuilder);
        int i3 = IsEnabledMessage + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return analyticsEventBuilderColorUtils;
        }
        throw null;
    }
}
