package br.com.xpinc.finance.financecomponents.allowlist.insurance;

import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/InsuranceFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/IInsuranceFeatureFlag;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "IsEnabledMessageCompanion", "", "FlutterError", "()Z", "(Z)V", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InsuranceFeatureFlag implements IInsuranceFeatureFlag {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ICache IsEnabledMessageCompanion;

    @Inject
    public InsuranceFeatureFlag(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.IsEnabledMessageCompanion = iCache;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/InsuranceFeatureFlag$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.financecomponents.allowlist.insurance.IInsuranceFeatureFlag
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) this.IsEnabledMessageCompanion.ColorUtils("isInsuranceAccountCard");
        if (bool != null) {
            int i4 = FlutterError + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return bool.booleanValue();
        }
        int i6 = ColorUtils + 119;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // br.com.xpinc.finance.financecomponents.allowlist.insurance.IInsuranceFeatureFlag
    public final void IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtils("isInsuranceAccountCard", Boolean.valueOf(z));
        } else {
            this.IsEnabledMessageCompanion.ColorUtils("isInsuranceAccountCard", Boolean.valueOf(z));
            int i3 = 64 / 0;
        }
    }

    static {
        int i = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
