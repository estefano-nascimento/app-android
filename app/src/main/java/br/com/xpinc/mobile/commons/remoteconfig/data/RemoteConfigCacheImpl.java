package br.com.xpinc.mobile.commons.remoteconfig.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigCacheImpl;", "Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "FlutterError", "", "IsEnabledMessage", "()I", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConfigCacheImpl implements RemoteConfigCache {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ICache FlutterError;

    @Inject
    public RemoteConfigCacheImpl(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.FlutterError = iCache;
    }

    @Override // br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigCache
    public final int IsEnabledMessage() {
        int i = 2 % 2;
        Integer num = (Integer) this.FlutterError.ColorUtils("REMOTE_CONFIG_INITILIZATION_IN_MS");
        if (num == null) {
            return 0;
        }
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iIntValue = num.intValue();
        int i4 = ColorUtilsCompanion + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iIntValue;
    }

    @Override // br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigCache
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.FlutterError.ColorUtils("REMOTE_CONFIG_INITILIZATION_IN_MS", Integer.valueOf(i));
        } else {
            this.FlutterError.ColorUtils("REMOTE_CONFIG_INITILIZATION_IN_MS", Integer.valueOf(i));
            int i4 = 50 / 0;
        }
    }
}
