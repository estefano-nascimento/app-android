package br.com.xpinc.termspolicy.core.data.service.interceptor;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/interceptor/TermsPolicyEmptyContentInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "p0", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyEmptyContentInterceptor implements Interceptor {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        long jContentLength;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Response responseProceed = p0.proceed(p0.request());
        if (responseProceed.isSuccessful() && responseProceed.code() == 204) {
            ResponseBody responseBodyBody = responseProceed.body();
            if (responseBodyBody != null) {
                int i2 = IsEnabledMessageCompanion + 75;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                jContentLength = responseBodyBody.contentLength();
            } else {
                jContentLength = 0;
            }
            if (jContentLength <= 0) {
                responseProceed = responseProceed.newBuilder().code(200).body(ResponseBody.create(MediaType.parse("application/json"), "{\"data\": [] }")).build();
                int i4 = IsEnabledMessageCompanion + 79;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        Intrinsics.checkNotNull(responseProceed);
        return responseProceed;
    }
}
