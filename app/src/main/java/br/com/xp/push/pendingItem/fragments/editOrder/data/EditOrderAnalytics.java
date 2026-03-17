package br.com.xp.push.pendingItem.fragments.editOrder.data;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/data/EditOrderAnalytics;", "", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;)V", "Landroidx/appcompat/app/AppCompatActivity;", "", "ColorUtils", "(Landroidx/appcompat/app/AppCompatActivity;)V", "", "FlutterError", "(I)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditOrderAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAnalyticsCache ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Analytics ColorUtils;

    @Inject
    public EditOrderAnalytics(Analytics analytics, IAnalyticsCache iAnalyticsCache) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(iAnalyticsCache, "");
        this.ColorUtils = analytics;
        this.ColorUtilsCompanion = iAnalyticsCache;
    }

    public final void ColorUtils(final AppCompatActivity p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Analytics analytics = this.ColorUtils;
        String strColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtilsCompanion);
        sb.append("_Ordens");
        final String strIsEnabledMessage = analytics.IsEnabledMessage(sb.toString());
        this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.data.EditOrderAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderM354$r8$lambda$x5OKCeyS5RAAkoPjUexdw_b0J0 = EditOrderAnalytics.m354$r8$lambda$x5OKCeyS5RAAkoPjUexdw_b0J0(strIsEnabledMessage, p0, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 31;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderM354$r8$lambda$x5OKCeyS5RAAkoPjUexdw_b0J0;
            }
        });
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder FlutterError(String str, AppCompatActivity appCompatActivity, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(str);
        String simpleName = appCompatActivity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "");
        screenViewAnalyticsEventBuilder.FlutterError(simpleName);
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    public final void FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0 ? p0 == 1 : p0 == 1) {
            final String strIsEnabledMessage = this.ColorUtils.IsEnabledMessage("ordens fundos - push fundos");
            this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.data.EditOrderAnalytics$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    AnalyticsEventBuilder analyticsEventBuilderM353$r8$lambda$MXYN823JzPgeNunaDTBrhFKx28;
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 61;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 == 0) {
                        analyticsEventBuilderM353$r8$lambda$MXYN823JzPgeNunaDTBrhFKx28 = EditOrderAnalytics.m353$r8$lambda$MXYN823JzPgeNunaDTBrhFKx28(strIsEnabledMessage, (ScreenViewAnalyticsEventBuilder) obj);
                        int i5 = 95 / 0;
                    } else {
                        analyticsEventBuilderM353$r8$lambda$MXYN823JzPgeNunaDTBrhFKx28 = EditOrderAnalytics.m353$r8$lambda$MXYN823JzPgeNunaDTBrhFKx28(strIsEnabledMessage, (ScreenViewAnalyticsEventBuilder) obj);
                    }
                    int i6 = ColorUtils + 85;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return analyticsEventBuilderM353$r8$lambda$MXYN823JzPgeNunaDTBrhFKx28;
                }
            });
        }
        int i3 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final AnalyticsEventBuilder FlutterError(String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(str);
        Intrinsics.checkNotNullExpressionValue("EditOrderViewFragment", "");
        screenViewAnalyticsEventBuilder.FlutterError("EditOrderViewFragment");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/data/EditOrderAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApi + 83;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$x5OKCeyS5RAAkoPjUexdw_-b0J0, reason: not valid java name */
    public static /* synthetic */ AnalyticsEventBuilder m354$r8$lambda$x5OKCeyS5RAAkoPjUexdw_b0J0(String str, AppCompatActivity appCompatActivity, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(str, appCompatActivity, screenViewAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$MXYN82-3JzPgeNunaDTBrhFKx28, reason: not valid java name */
    public static /* synthetic */ AnalyticsEventBuilder m353$r8$lambda$MXYN823JzPgeNunaDTBrhFKx28(String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(str, screenViewAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }
}
