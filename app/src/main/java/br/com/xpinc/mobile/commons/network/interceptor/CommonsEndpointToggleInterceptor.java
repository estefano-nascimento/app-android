package br.com.xpinc.mobile.commons.network.interceptor;

import br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggle;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsEndpointToggleInterceptor;", "Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/network/ret/RemoteEndpointToggle;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/network/ret/RemoteEndpointToggle;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "FlutterError", "Lbr/com/xpinc/mobile/commons/network/ret/RemoteEndpointToggle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsEndpointToggleInterceptor implements Interceptor {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final RemoteEndpointToggle FlutterError;

    @Inject
    public CommonsEndpointToggleInterceptor(RemoteEndpointToggle remoteEndpointToggle) {
        Intrinsics.checkNotNullParameter(remoteEndpointToggle, "");
        this.FlutterError = remoteEndpointToggle;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Request.Builder builderNewBuilder = p0.request().newBuilder();
        RemoteEndpointToggle remoteEndpointToggle = this.FlutterError;
        String string = p0.request().url().toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        builderNewBuilder.url(remoteEndpointToggle.IsEnabledMessage(string));
        Response responseProceed = p0.proceed(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "");
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return responseProceed;
    }
}
