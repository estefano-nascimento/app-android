package br.com.xpinc.termspolicy.core.data.service.interceptor;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/interceptor/TermsPolicyEmptyInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "p0", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyEmptyInterceptor implements Interceptor {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Response responseProceed = p0.proceed(p0.request());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "");
        int i4 = IsEnabledMessageCompanion + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return responseProceed;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
