package br.com.xpinc.stock.services.serviceswidget.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.stock.services.serviceswidget.domain.model.ServicesWidgetAnalyticsData;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalyticsImpl;", "Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "Lbr/com/xpinc/stock/services/serviceswidget/domain/model/ServicesWidgetAnalyticsData;", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "IsEnabledMessage", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "ColorUtilsCompanion", "", "()Ljava/lang/String;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServicesWidgetAnalyticsImpl implements ServicesWidgetAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics IsEnabledMessage;

    @Inject
    public ServicesWidgetAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.IsEnabledMessage = analytics;
        this.ColorUtilsCompanion = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetAnalytics
    public final void IsEnabledMessageCompanion(final List<ServicesWidgetAnalyticsData> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 65;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ServicesWidgetAnalyticsImpl servicesWidgetAnalyticsImpl = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    return ServicesWidgetAnalyticsImpl.FlutterError(servicesWidgetAnalyticsImpl, p0, (CustomAnalyticsEventBuilder) obj);
                }
                ServicesWidgetAnalyticsImpl.FlutterError(servicesWidgetAnalyticsImpl, p0, (CustomAnalyticsEventBuilder) obj);
                throw null;
            }
        });
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder ColorUtils(ServicesWidgetAnalyticsImpl servicesWidgetAnalyticsImpl, List list, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(servicesWidgetAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = servicesWidgetAnalyticsImpl.ColorUtilsCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - widget servicos");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "ServicesWidgetFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i2 = ColorUtilsCompanion + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ServicesWidgetAnalyticsData servicesWidgetAnalyticsData = (ServicesWidgetAnalyticsData) it.next();
            customAnalyticsEventBuilder.IsEnabledMessageCompanion(servicesWidgetAnalyticsData.getServiceName(), servicesWidgetAnalyticsData.getStatus());
            int i4 = ColorUtilsCompanion + 79;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        return customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Home RV");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetAnalytics
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = i2 + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return "Inativo";
        }
        obj.hashCode();
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = Messages_gKt + 17;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(ServicesWidgetAnalyticsImpl servicesWidgetAnalyticsImpl, List list, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(servicesWidgetAnalyticsImpl, list, customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderColorUtils;
        }
        throw null;
    }
}
