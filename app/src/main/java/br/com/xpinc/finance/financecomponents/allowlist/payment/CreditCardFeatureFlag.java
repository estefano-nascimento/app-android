package br.com.xpinc.finance.financecomponents.allowlist.payment;

import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\t8W@VX\u0096\f¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/payment/CreditCardFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/ICreditCardFeatureFlag;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "IsEnabledMessage", "", "ColorUtilsCompanion", "()Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CreditCardFeatureFlag implements ICreditCardFeatureFlag {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ICache IsEnabledMessage;

    @Inject
    public CreditCardFeatureFlag(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.IsEnabledMessage = iCache;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/payment/CreditCardFeatureFlag$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.financecomponents.allowlist.payment.ICreditCardFeatureFlag
    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) this.IsEnabledMessage.ColorUtils("hasCreditCard");
        if (bool == null) {
            int i4 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return bool.booleanValue();
        }
        bool.booleanValue();
        throw null;
    }

    static {
        int i = ColorUtils + 9;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
