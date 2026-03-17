package br.com.xpinc.pix.withdraw.search.domain.presentation.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/presentation/analytics/PixWithdrawSearchAnalytics;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/analytics/IPixWithdrawSearchAnalytics;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "IsEnabledMessage", "()V", "FlutterError", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchActivity;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawSearchAnalytics implements IPixWithdrawSearchAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final PixWithdrawSearchActivity FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    @Inject
    public PixWithdrawSearchAnalytics(PixWithdrawSearchActivity pixWithdrawSearchActivity, IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(pixWithdrawSearchActivity, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.FlutterError = pixWithdrawSearchActivity;
        this.ColorUtilsCompanion = iAnalytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/presentation/analytics/PixWithdrawSearchAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.pix.withdraw.search.domain.presentation.analytics.IPixWithdrawSearchAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.IsEnabledMessage(this.FlutterError, "Pix_SaqueTroco_buscar_locais");
            int i3 = 66 / 0;
        } else {
            this.ColorUtilsCompanion.IsEnabledMessage(this.FlutterError, "Pix_SaqueTroco_buscar_locais");
        }
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.pix.withdraw.search.domain.presentation.analytics.IPixWithdrawSearchAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.pix.withdraw.search.domain.presentation.analytics.PixWithdrawSearchAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                IsEnabledMessage = i3 % 128;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i3 % 2 == 0) {
                    PixWithdrawSearchAnalytics.ColorUtilsCompanion(analyticsParams);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = PixWithdrawSearchAnalytics.ColorUtilsCompanion(analyticsParams);
                int i4 = ColorUtils + 15;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return analyticsParamsColorUtilsCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("Pix_SaqueTroco_buscar_locais");
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("buscar");
        int i4 = ColorUtils + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessage + 63;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(analyticsParams);
        int i4 = ColorUtils + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsFlutterError;
    }
}
