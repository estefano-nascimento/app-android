package br.com.xpinc.widgets.tabbar.data;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.extensions.StringExtKt;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.widgets.tabbar.data.model.TabBarItem;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import com.dynatrace.android.agent.Global;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\n\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\n\u0010\u0011R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/TabBarAnalyticsImpl;", "Lbr/com/xpinc/widgets/tabbar/data/TabBarAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "", "ColorUtils", "(Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;)V", "", "FlutterError", "(Ljava/lang/String;)V", "IsEnabledMessage", "(Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;)Ljava/lang/String;", "(Ljava/lang/String;)Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabBarAnalyticsImpl implements TabBarAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CustomerCache ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics IsEnabledMessage;

    @Inject
    public TabBarAnalyticsImpl(Analytics analytics, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.IsEnabledMessage = analytics;
        this.ColorUtilsCompanion = customerCache;
    }

    @Override // br.com.xpinc.widgets.tabbar.data.TabBarAnalytics
    public final void ColorUtils(final TabBarList p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.IsEnabledMessage("view_bottom_bar", new Function1() { // from class: br.com.xpinc.widgets.tabbar.data.TabBarAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = TabBarAnalyticsImpl.IsEnabledMessageCompanion(this.ColorUtils, p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(TabBarAnalyticsImpl tabBarAnalyticsImpl, TabBarList tabBarList, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(tabBarList, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("bottom_bar_items", IsEnabledMessage(tabBarList));
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("numero_conta_cliente", tabBarAnalyticsImpl.ColorUtilsCompanion.ColorUtilsCompanion());
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = customAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = ColorUtils + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.widgets.tabbar.data.TabBarAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.ToggleMessage(new Function1() { // from class: br.com.xpinc.widgets.tabbar.data.TabBarAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    TabBarAnalyticsImpl.FlutterError(this.FlutterError, p0, (SelectContentAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = TabBarAnalyticsImpl.FlutterError(this.FlutterError, p0, (SelectContentAnalyticsEventBuilder) obj);
                int i4 = ColorUtils + 17;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(TabBarAnalyticsImpl tabBarAnalyticsImpl, String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_bottom-bar_click_bottom_item");
        selectContentAnalyticsEventBuilder.IsEnabledMessage(ColorUtils(str));
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = ColorUtils + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    private static String IsEnabledMessage(TabBarList p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (Object obj : p0.getItems()) {
            int i3 = ColorUtils + 47;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            sb.append(ColorUtils(((TabBarItem) obj).getTitle()));
            if (i2 < CollectionsKt.getLastIndex(p0.getItems())) {
                int i5 = FlutterError + 85;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                sb.append("|");
                int i7 = ColorUtils + 15;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
            }
            i2++;
            int i9 = FlutterError + 103;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private static String ColorUtils(String p0) {
        int i = 2 % 2;
        String lowerCase = StringExtKt.IsEnabledMessage(new Regex("\\s").replace(p0, Global.HYPHEN)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return lowerCase;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/TabBarAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 117;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(TabBarAnalyticsImpl tabBarAnalyticsImpl, String str, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(tabBarAnalyticsImpl, str, selectContentAnalyticsEventBuilder);
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(TabBarAnalyticsImpl tabBarAnalyticsImpl, TabBarList tabBarList, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(tabBarAnalyticsImpl, tabBarList, customAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 62 / 0;
        }
        return analyticsEventBuilderIsEnabledMessage;
    }
}
