package br.com.xpinc.finance.financecomponents.allowlist.transference;

import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\r\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/transference/TEDFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;Ljava/lang/String;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "ColorUtilsCompanion", "Ljava/lang/String;", "", "FlutterError", "()Z", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TEDFeatureFlag implements ITEDFeatureFlag {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ICache ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    @Inject
    public TEDFeatureFlag(ICache iCache, String str) {
        Intrinsics.checkNotNullParameter(iCache, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = iCache;
        this.ColorUtils = str;
    }

    @Override // br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag
    public final boolean FlutterError() {
        boolean zBooleanValue;
        int i = 2 % 2;
        Boolean bool = (Boolean) this.ColorUtilsCompanion.ColorUtils(this.ColorUtils);
        if (bool != null) {
            int i2 = FlutterError + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        int i4 = IsEnabledMessageCompanion + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return zBooleanValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag
    public final void FlutterError(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.ColorUtils(this.ColorUtils, Boolean.valueOf(z));
            obj.hashCode();
            throw null;
        }
        this.ColorUtilsCompanion.ColorUtils(this.ColorUtils, Boolean.valueOf(z));
        int i3 = FlutterError + 33;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
