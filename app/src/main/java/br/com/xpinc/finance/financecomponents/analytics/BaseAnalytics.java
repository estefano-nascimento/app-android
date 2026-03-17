package br.com.xpinc.finance.financecomponents.analytics;

import br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ErrorAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.samsung.android.sdk.samsungpay.v2.InternalConst;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0016J,\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0007H\u0016J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/analytics/BaseAnalytics;", "", "analytics", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "getAnalytics", "()Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "flow", "", "getFlow", "()Ljava/lang/String;", "sendScreenView", "", InternalConst.EXTRA_CLASS_NAME, "screenViewTag", "sendSelectContent", "itemLabel", "action", "contentType", "sendErrorEvent", "errorType", "Companion", "analytics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BaseAnalytics {
    public static final Companion FlutterError = Companion.IsEnabledMessageCompanion;

    void ColorUtils(String str, String str2, String str3, String str4);

    void ColorUtilsCompanion(String str, String str2);

    Analytics ToggleMessageCompanion();

    String WakelockPlusApiCodec();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/analytics/BaseAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        static final /* synthetic */ Companion IsEnabledMessageCompanion = new Companion();

        private Companion() {
        }

        static {
            int i = ColorUtilsCompanion + 27;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        public static void ColorUtils(final BaseAnalytics baseAnalytics, final String str, final String str2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            baseAnalytics.ToggleMessageCompanion().WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics$DefaultImpls$$ExternalSyntheticLambda2
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 27;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = BaseAnalytics.DefaultImpls.IsEnabledMessageCompanion(baseAnalytics, str, str2, (ScreenViewAnalyticsEventBuilder) obj);
                    int i5 = ColorUtils + 125;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return analyticsEventBuilderIsEnabledMessageCompanion;
                }
            });
            int i2 = ColorUtilsCompanion + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }

        private static AnalyticsEventBuilder IsEnabledMessage(BaseAnalytics baseAnalytics, String str, String str2, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(baseAnalytics, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
            screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
            screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("conta digital");
            screenViewAnalyticsEventBuilder.ToggleMessage(baseAnalytics.WakelockPlusApiCodec());
            screenViewAnalyticsEventBuilder.FlutterError(str);
            ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilderIsEnabledMessage = screenViewAnalyticsEventBuilder.IsEnabledMessage(baseAnalytics.ToggleMessageCompanion().IsEnabledMessage(baseAnalytics.WakelockPlusApiCodec(), str2));
            int i4 = ColorUtilsCompanion + 53;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return screenViewAnalyticsEventBuilderIsEnabledMessage;
        }

        public static /* synthetic */ void IsEnabledMessage(BaseAnalytics baseAnalytics, String str, String str2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            baseAnalytics.ColorUtils(str, str2, "clique", "button");
            int i4 = ColorUtils + 93;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public static void FlutterError(final BaseAnalytics baseAnalytics, String str, final String str2, String str3, final String str4) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            final String strColorUtils = baseAnalytics.ToggleMessageCompanion().ColorUtils(str, str3, str2);
            baseAnalytics.ToggleMessageCompanion().ToggleMessage(new Function1() { // from class: br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics$DefaultImpls$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int Messages_gKt = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 67;
                    Messages_gKt = i3 % 128;
                    if (i3 % 2 == 0) {
                        BaseAnalytics.DefaultImpls.ColorUtils(baseAnalytics, str4, strColorUtils, str2, (SelectContentAnalyticsEventBuilder) obj);
                        throw null;
                    }
                    AnalyticsEventBuilder analyticsEventBuilderColorUtils = BaseAnalytics.DefaultImpls.ColorUtils(baseAnalytics, str4, strColorUtils, str2, (SelectContentAnalyticsEventBuilder) obj);
                    int i4 = Messages_gKt + 125;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        return analyticsEventBuilderColorUtils;
                    }
                    throw null;
                }
            });
            int i2 = ColorUtilsCompanion + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }

        private static AnalyticsEventBuilder FlutterError(BaseAnalytics baseAnalytics, String str, String str2, String str3, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(baseAnalytics, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
            selectContentAnalyticsEventBuilder.ToggleMessage(baseAnalytics.WakelockPlusApiCodec());
            selectContentAnalyticsEventBuilder.WakelockPlusApiCompanion("conta digital");
            selectContentAnalyticsEventBuilder.ColorUtilsCompanion(str);
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str2);
            SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilderIsEnabledMessage = selectContentAnalyticsEventBuilder.IsEnabledMessage(str3);
            int i4 = ColorUtilsCompanion + 57;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 63 / 0;
            }
            return selectContentAnalyticsEventBuilderIsEnabledMessage;
        }

        private static AnalyticsEventBuilder IsEnabledMessage(BaseAnalytics baseAnalytics, String str, String str2, ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(baseAnalytics, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(errorAnalyticsEventBuilder, "");
            errorAnalyticsEventBuilder.WakelockPlusApi("v2");
            errorAnalyticsEventBuilder.WakelockPlusApiCompanion("conta digital");
            errorAnalyticsEventBuilder.ToggleMessage(baseAnalytics.WakelockPlusApiCodec());
            errorAnalyticsEventBuilder.FlutterError(str);
            ErrorAnalyticsEventBuilder errorAnalyticsEventBuilderColorUtilsCompanion = errorAnalyticsEventBuilder.ColorUtilsCompanion(baseAnalytics.ToggleMessageCompanion().IsEnabledMessage(baseAnalytics.WakelockPlusApiCodec(), str2));
            int i4 = ColorUtils + 5;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 32 / 0;
            }
            return errorAnalyticsEventBuilderColorUtilsCompanion;
        }

        public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(BaseAnalytics baseAnalytics, String str, String str2, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
            int i = 2 % 2;
            int i2 = ColorUtils + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(baseAnalytics, str, str2, screenViewAnalyticsEventBuilder);
            int i4 = ColorUtilsCompanion + 123;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return analyticsEventBuilderIsEnabledMessage;
            }
            throw null;
        }

        public static /* synthetic */ AnalyticsEventBuilder ColorUtils(BaseAnalytics baseAnalytics, String str, String str2, String str3, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
            int i = 2 % 2;
            int i2 = ColorUtils + 115;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                FlutterError(baseAnalytics, str, str2, str3, selectContentAnalyticsEventBuilder);
                throw null;
            }
            AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(baseAnalytics, str, str2, str3, selectContentAnalyticsEventBuilder);
            int i3 = ColorUtils + 27;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return analyticsEventBuilderFlutterError;
            }
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(BaseAnalytics baseAnalytics, String str, String str2, ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(baseAnalytics, str, str2, errorAnalyticsEventBuilder);
            int i4 = ColorUtils + 17;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return analyticsEventBuilderIsEnabledMessage;
            }
            throw null;
        }
    }
}
