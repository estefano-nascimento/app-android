package br.com.xpinc.pix.pix_receipts.expanded.domain;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/expanded/domain/PixReceiptExpandedAnalytics;", "Lbr/com/xpinc/pix/pix_receipts/expanded/domain/IPixReceiptExpandedAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedActivity;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedActivity;)V", "", "IsEnabledMessageCompanion", "()V", "FlutterError", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedActivity;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixReceiptExpandedAnalytics implements IPixReceiptExpandedAnalytics {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;
    private final Analytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PixReceiptExpandedActivity IsEnabledMessage;

    @Inject
    public PixReceiptExpandedAnalytics(Analytics analytics, PixReceiptExpandedActivity pixReceiptExpandedActivity) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(pixReceiptExpandedActivity, "");
        this.ColorUtilsCompanion = analytics;
        this.IsEnabledMessage = pixReceiptExpandedActivity;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/expanded/domain/PixReceiptExpandedAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.pix.pix_receipts.expanded.domain.IPixReceiptExpandedAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.expanded.domain.PixReceiptExpandedAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    PixReceiptExpandedAnalytics.IsEnabledMessageCompanion(this.FlutterError, (ScreenViewAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = PixReceiptExpandedAnalytics.IsEnabledMessageCompanion(this.FlutterError, (ScreenViewAnalyticsEventBuilder) obj);
                int i4 = IsEnabledMessage + 29;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(PixReceiptExpandedAnalytics pixReceiptExpandedAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixReceiptExpandedAnalytics, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(pixReceiptExpandedAnalytics.ColorUtilsCompanion.IsEnabledMessage("transferir pix - comprovante"));
        String simpleName = Reflection.getOrCreateKotlinClass(pixReceiptExpandedAnalytics.IsEnabledMessage.getClass()).getSimpleName();
        screenViewAnalyticsEventBuilder.FlutterError(simpleName != null ? simpleName : "");
        screenViewAnalyticsEventBuilder.ToggleMessage("transferir");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        throw null;
    }

    @Override // br.com.xpinc.pix.pix_receipts.expanded.domain.IPixReceiptExpandedAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.expanded.domain.PixReceiptExpandedAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = PixReceiptExpandedAnalytics.ColorUtilsCompanion((SelectContentAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessage + 49;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder FlutterError(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("button");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("transferir_pix_comprovante_compartilhar");
        selectContentAnalyticsEventBuilder.IsEnabledMessage("compartilhar");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = FlutterError + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    static {
        int i = IsEnabledMessage + 63;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(PixReceiptExpandedAnalytics pixReceiptExpandedAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(pixReceiptExpandedAnalytics, screenViewAnalyticsEventBuilder);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(pixReceiptExpandedAnalytics, screenViewAnalyticsEventBuilder);
        int i3 = FlutterError + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(selectContentAnalyticsEventBuilder);
        }
        FlutterError(selectContentAnalyticsEventBuilder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
