package br.com.xpinc.mobile.commons.session.network.di;

import br.com.xpinc.mobile.commons.session.network.interceptor.CommonsPlatformInterceptor;
import dagger.Binds;
import dagger.Module;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Consider migrate to [CommonsPlatformInterceptor] from network module", replaceWith = @ReplaceWith(expression = "CommonsPlatformInterceptor", imports = {"br.com.xpinc.mobile.commons.network.di.CommonsPlatformInterceptor"}))
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/network/di/CommonsInterceptorModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/session/network/interceptor/CommonsPlatformInterceptor;", "p0", "Lokhttp3/Interceptor;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/session/network/interceptor/CommonsPlatformInterceptor;)Lokhttp3/Interceptor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsInterceptorModule {
    @Binds
    public abstract Interceptor ColorUtils(CommonsPlatformInterceptor p0);
}
