package br.com.xpinc.mobile.commons.cache.deeplink.di;

import android.content.Context;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.cache.deeplink.DeeplinkCache;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/commons/cache/deeplink/di/CommonsDeeplinkCacheModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "Landroid/content/Context;", "p1", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/cache/ICache;Landroid/content/Context;)Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsDeeplinkCacheModule {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    @Provides
    @Singleton
    public final IDeeplinkCache FlutterError(ICache p0, Context p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        DeeplinkCache deeplinkCache = new DeeplinkCache(p0, p1);
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return deeplinkCache;
    }
}
