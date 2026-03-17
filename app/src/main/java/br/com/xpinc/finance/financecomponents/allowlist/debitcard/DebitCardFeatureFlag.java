package br.com.xpinc.finance.financecomponents.allowlist.debitcard;

import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b\n\u0010\u000bR\u001e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b\u0006\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/debitcard/DebitCardFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/debitcard/IDebitCardFeatureFlag;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "ColorUtilsCompanion", "", "IsEnabledMessage", "(I)V", "", "(Z)V", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DebitCardFeatureFlag implements IDebitCardFeatureFlag {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ICache ColorUtilsCompanion;

    @Inject
    public DebitCardFeatureFlag(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.ColorUtilsCompanion = iCache;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/debitcard/DebitCardFeatureFlag$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.financecomponents.allowlist.debitcard.IDebitCardFeatureFlag
    public final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.ColorUtilsCompanion.ColorUtils("debitCardStatus", Integer.valueOf(i));
        } else {
            this.ColorUtilsCompanion.ColorUtils("debitCardStatus", Integer.valueOf(i));
            throw null;
        }
    }

    @Override // br.com.xpinc.finance.financecomponents.allowlist.debitcard.IDebitCardFeatureFlag
    public final void FlutterError(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.ColorUtils("isDebitCardEnabled", Boolean.valueOf(z));
            throw null;
        }
        this.ColorUtilsCompanion.ColorUtils("isDebitCardEnabled", Boolean.valueOf(z));
        int i3 = ColorUtils + 85;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 84 / 0;
        }
    }

    static {
        int i = ColorUtilsCompanion + 55;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
