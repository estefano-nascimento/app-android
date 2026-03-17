package br.com.xpinc.pix.pix_receipts.pending.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/pending/analytics/PixPendingReceiptAnalytics;", "Lbr/com/xpinc/pix/pix_receipts/pending/analytics/IPixPendingReceiptAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "IsEnabledMessageCompanion", "()V", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixPendingReceiptAnalytics implements IPixPendingReceiptAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Analytics ColorUtilsCompanion;

    @Inject
    public PixPendingReceiptAnalytics(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.ColorUtilsCompanion = analytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/pending/analytics/PixPendingReceiptAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.pix.pix_receipts.pending.analytics.IPixPendingReceiptAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.pending.analytics.PixPendingReceiptAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = PixPendingReceiptAnalytics.ColorUtils(this.IsEnabledMessageCompanion, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = FlutterError + 13;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 33 / 0;
                }
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder FlutterError(PixPendingReceiptAnalytics pixPendingReceiptAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixPendingReceiptAnalytics, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("conta digital");
        screenViewAnalyticsEventBuilder.ToggleMessage("pix");
        screenViewAnalyticsEventBuilder.FlutterError("PixPendingReceiptActivity");
        ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilderIsEnabledMessage = screenViewAnalyticsEventBuilder.IsEnabledMessage(pixPendingReceiptAnalytics.ColorUtilsCompanion.IsEnabledMessage("pix", "comprovante em processamento"));
        int i4 = IsEnabledMessage + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return screenViewAnalyticsEventBuilderIsEnabledMessage;
        }
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(PixPendingReceiptAnalytics pixPendingReceiptAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(pixPendingReceiptAnalytics, screenViewAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }
}
