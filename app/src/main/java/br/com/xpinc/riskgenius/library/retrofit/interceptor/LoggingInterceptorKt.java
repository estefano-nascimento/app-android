package br.com.xpinc.riskgenius.library.retrofit.interceptor;

import kotlin.Metadata;
import okhttp3.Interceptor;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "Lokhttp3/Interceptor;", "ColorUtilsCompanion", "(Z)Lokhttp3/Interceptor;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LoggingInterceptorKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static final Interceptor ColorUtilsCompanion(boolean z) {
        HttpLoggingInterceptor.Level level;
        int i = 2 % 2;
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        if (z) {
            int i2 = FlutterError + 121;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                HttpLoggingInterceptor.Level level2 = HttpLoggingInterceptor.Level.BODY;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            level = HttpLoggingInterceptor.Level.BODY;
        } else {
            level = HttpLoggingInterceptor.Level.NONE;
            int i3 = FlutterError + 25;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        httpLoggingInterceptor.setLevel(level);
        return httpLoggingInterceptor;
    }
}
