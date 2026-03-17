package br.com.xpinc.finance.financecomponents.allowlist.investmentaccount;

import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\n\"\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/investmentaccount/CanReactivateDigitalAccountFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/investmentaccount/ICanReactivateDigitalAccountFeatureFlag;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "FlutterError", "", "()Z", "IsEnabledMessage", "(Z)V", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CanReactivateDigitalAccountFeatureFlag implements ICanReactivateDigitalAccountFeatureFlag {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ICache FlutterError;

    @Inject
    public CanReactivateDigitalAccountFeatureFlag(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.FlutterError = iCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/investmentaccount/CanReactivateDigitalAccountFeatureFlag$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean ColorUtils() {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) this.FlutterError.ColorUtils("financeCanReactivateDigitalAccount");
        if (bool != null) {
            int i4 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        int i6 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return zBooleanValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.ColorUtils("financeCanReactivateDigitalAccount", Boolean.valueOf(z));
            throw null;
        }
        this.FlutterError.ColorUtils("financeCanReactivateDigitalAccount", Boolean.valueOf(z));
        int i3 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 60 / 0;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 91;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
