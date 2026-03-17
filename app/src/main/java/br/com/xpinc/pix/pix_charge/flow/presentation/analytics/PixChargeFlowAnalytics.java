package br.com.xpinc.pix.pix_charge.flow.presentation.analytics;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/analytics/PixChargeFlowAnalytics;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/analytics/IPixChargeFlowAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowActivity;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowActivity;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "ColorUtils", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeFlowAnalytics implements IPixChargeFlowAnalytics {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final PixChargeFlowActivity ColorUtils;
    private final IAnalytics IsEnabledMessageCompanion;

    @Inject
    public PixChargeFlowAnalytics(IAnalytics iAnalytics, PixChargeFlowActivity pixChargeFlowActivity) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(pixChargeFlowActivity, "");
        this.IsEnabledMessageCompanion = iAnalytics;
        this.ColorUtils = pixChargeFlowActivity;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/analytics/PixChargeFlowAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.pix.pix_charge.flow.presentation.analytics.IPixChargeFlowAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils, "Depositar_valor");
            throw null;
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils, "Depositar_valor");
        int i3 = ToggleMessageCompanion + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    static {
        int i = ColorUtilsCompanion + 45;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
