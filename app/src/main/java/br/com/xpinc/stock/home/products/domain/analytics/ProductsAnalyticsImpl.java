package br.com.xpinc.stock.home.products.domain.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.dynatrace.android.agent.Global;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/products/domain/analytics/ProductsAnalyticsImpl;", "Lbr/com/xpinc/stock/home/products/domain/analytics/ProductsAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductsAnalyticsImpl implements ProductsAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics ColorUtils;

    @Inject
    public ProductsAnalyticsImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.ColorUtils = analytics;
    }

    @Override // br.com.xpinc.stock.home.products.domain.analytics.ProductsAnalytics
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final String strReplace$default = StringsKt.replace$default(p0, " ", Global.HYPHEN, false, 4, (Object) null);
        this.ColorUtils.ToggleMessage(new Function1() { // from class: br.com.xpinc.stock.home.products.domain.analytics.ProductsAnalyticsImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = ProductsAnalyticsImpl.ColorUtils(strReplace$default, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-widget-products_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str2);
        selectContentAnalyticsEventBuilder.IsEnabledMessage(str);
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessage + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/products/domain/analytics/ProductsAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 57;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(str, selectContentAnalyticsEventBuilder);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(str, selectContentAnalyticsEventBuilder);
        int i3 = IsEnabledMessage + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }
}
