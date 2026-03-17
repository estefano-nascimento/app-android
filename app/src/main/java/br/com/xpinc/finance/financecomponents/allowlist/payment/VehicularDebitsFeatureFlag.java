package br.com.xpinc.finance.financecomponents.allowlist.payment;

import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\t8W@VX\u0096\f¢\u0006\u0006\u001a\u0004\b\u0006\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/payment/VehicularDebitsFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IVehicularDebitsFeatureFlag;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "IsEnabledMessageCompanion", "", "()Z", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VehicularDebitsFeatureFlag implements IVehicularDebitsFeatureFlag {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ICache IsEnabledMessageCompanion;

    @Inject
    public VehicularDebitsFeatureFlag(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.IsEnabledMessageCompanion = iCache;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/payment/VehicularDebitsFeatureFlag$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r1
      0x0029: PHI (r1v7 java.lang.Boolean) = (r1v6 java.lang.Boolean), (r1v13 java.lang.Boolean) binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.finance.financecomponents.allowlist.payment.IVehicularDebitsFeatureFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessage() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.allowlist.payment.VehicularDebitsFeatureFlag.FlutterError
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.allowlist.payment.VehicularDebitsFeatureFlag.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = "FINANCE_IS_VEHICULAR_PAYMENT_ENABLED"
            if (r1 == 0) goto L1f
            br.com.xpinc.mobile.commons.cache.ICache r1 = r4.IsEnabledMessageCompanion
            java.lang.Object r1 = r1.ColorUtils(r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r3 = 19
            int r3 = r3 / r2
            if (r1 == 0) goto L2d
            goto L29
        L1f:
            br.com.xpinc.mobile.commons.cache.ICache r1 = r4.IsEnabledMessageCompanion
            java.lang.Object r1 = r1.ColorUtils(r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L2d
        L29:
            boolean r2 = r1.booleanValue()
        L2d:
            int r1 = br.com.xpinc.finance.financecomponents.allowlist.payment.VehicularDebitsFeatureFlag.FlutterError
            int r1 = r1 + 19
            int r3 = r1 % 128
            br.com.xpinc.finance.financecomponents.allowlist.payment.VehicularDebitsFeatureFlag.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.allowlist.payment.VehicularDebitsFeatureFlag.IsEnabledMessage():boolean");
    }

    static {
        int i = ColorUtils + 37;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
