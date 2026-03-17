package br.com.xpinc.pix.withdraw.places.presentation.analytics;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/presentation/analytics/PixWithdrawPlacesAnalytics;", "Lbr/com/xpinc/pix/withdraw/places/presentation/analytics/IPixWithdrawPlacesAnalytics;", "Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "ColorUtils", "()V", "IsEnabledMessage", "Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesActivity;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawPlacesAnalytics implements IPixWithdrawPlacesAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PixWithdrawPlacesActivity IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IAnalytics ColorUtils;

    @Inject
    public PixWithdrawPlacesAnalytics(PixWithdrawPlacesActivity pixWithdrawPlacesActivity, IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(pixWithdrawPlacesActivity, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessageCompanion = pixWithdrawPlacesActivity;
        this.ColorUtils = iAnalytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/presentation/analytics/PixWithdrawPlacesAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.pix.withdraw.places.presentation.analytics.IPixWithdrawPlacesAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessage(this.IsEnabledMessageCompanion, "Pix_SaqueTroco_locais");
        int i4 = FlutterError + 79;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 65;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
