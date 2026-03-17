package br.com.xpinc.finance.financecomponents.allowlist.directdebit;

import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\f\u001a\u00020\t8W@VX\u0096\f¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/directdebit/DirectDebitFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/directdebit/IDirectDebitFeatureFlag;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "IsEnabledMessage", "", "ColorUtils", "()Z", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DirectDebitFeatureFlag implements IDirectDebitFeatureFlag {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ICache IsEnabledMessage;

    @Inject
    public DirectDebitFeatureFlag(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.IsEnabledMessage = iCache;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/directdebit/DirectDebitFeatureFlag$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.financecomponents.allowlist.directdebit.IDirectDebitFeatureFlag
    public final boolean ColorUtils() {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) this.IsEnabledMessage.ColorUtils("isDirectDebitEnabled");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
            int i4 = ColorUtils + 125;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = ColorUtils + 91;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            zBooleanValue = false;
        }
        int i8 = FlutterError + 31;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return zBooleanValue;
    }

    static {
        int i = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
