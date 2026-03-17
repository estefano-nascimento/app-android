package br.com.xp.push.approvals.data;

import br.com.xp.push.approvals.domain.ApprovalsContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\f\u0010\u0010R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012"}, d2 = {"Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$IAnalyticsApproval;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;)V", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage", "ColorUtils", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApprovalsAnalytics implements ApprovalsContract.IAnalyticsApproval {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAnalyticsCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalytics FlutterError;

    @Inject
    public ApprovalsAnalytics(IAnalytics iAnalytics, IAnalyticsCache iAnalyticsCache) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(iAnalyticsCache, "");
        this.FlutterError = iAnalytics;
        this.IsEnabledMessageCompanion = iAnalyticsCache;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion("push");
        int i4 = ToggleMessage + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IAnalytics.DefaultImpls.IsEnabledMessageCompanion(this.FlutterError, "approvals_analytics");
            int i3 = 51 / 0;
        } else {
            IAnalytics.DefaultImpls.IsEnabledMessageCompanion(this.FlutterError, "approvals_analytics");
        }
        int i4 = FlutterError + 125;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.ColorUtilsCompanion("approvals_analytics", "pending", new Pair[0]);
        int i4 = FlutterError + 41;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.ColorUtilsCompanion("approvals_analytics", "assigned", new Pair[0]);
        } else {
            this.FlutterError.ColorUtilsCompanion("approvals_analytics", "assigned", new Pair[0]);
        }
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.ColorUtilsCompanion("approvals_analytics", "rejected", new Pair[1]);
        } else {
            this.FlutterError.ColorUtilsCompanion("approvals_analytics", "rejected", new Pair[0]);
        }
        int i3 = FlutterError + 17;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 48 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/approvals/data/ApprovalsAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static void ColorUtilsCompanion(PendingItem p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = IsEnabledMessageCompanion + 15;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
