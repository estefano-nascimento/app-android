package br.com.xpinc.stock.management.position.faq.domain;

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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/management/position/faq/domain/StockPositionFaqAnalyticsImpl;", "Lbr/com/xpinc/stock/management/position/faq/domain/StockPositionFaqAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "IsEnabledMessage", "()V", "FlutterError", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionFaqAnalyticsImpl implements StockPositionFaqAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics FlutterError;

    @Inject
    public StockPositionFaqAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.FlutterError = analytics;
        this.ColorUtils = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.management.position.faq.domain.StockPositionFaqAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.management.position.faq.domain.StockPositionFaqAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFaqAnalyticsImpl stockPositionFaqAnalyticsImpl = this.ColorUtilsCompanion;
                CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) obj;
                if (i4 == 0) {
                    return StockPositionFaqAnalyticsImpl.IsEnabledMessageCompanion(stockPositionFaqAnalyticsImpl, customAnalyticsEventBuilder);
                }
                StockPositionFaqAnalyticsImpl.IsEnabledMessageCompanion(stockPositionFaqAnalyticsImpl, customAnalyticsEventBuilder);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder ColorUtils(StockPositionFaqAnalyticsImpl stockPositionFaqAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFaqAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = stockPositionFaqAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - faq posicoes");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "StockPositionFaqActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", "Faq Listagem Completa Posicoes");
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.management.position.faq.domain.StockPositionFaqAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.management.position.faq.domain.StockPositionFaqAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 87;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = StockPositionFaqAnalyticsImpl.FlutterError(this.IsEnabledMessageCompanion, (CustomAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 36 / 0;
                }
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(StockPositionFaqAnalyticsImpl stockPositionFaqAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFaqAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = stockPositionFaqAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - faq posicoes");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "StockPositionFaqActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", "Faq Listagem Posicoes");
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/faq/domain/StockPositionFaqAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessage + 21;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(StockPositionFaqAnalyticsImpl stockPositionFaqAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(stockPositionFaqAnalyticsImpl, customAnalyticsEventBuilder);
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtils;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(StockPositionFaqAnalyticsImpl stockPositionFaqAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(stockPositionFaqAnalyticsImpl, customAnalyticsEventBuilder);
            obj.hashCode();
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(stockPositionFaqAnalyticsImpl, customAnalyticsEventBuilder);
        int i3 = ColorUtils + 65;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return analyticsEventBuilderColorUtilsCompanion;
        }
        throw null;
    }
}
