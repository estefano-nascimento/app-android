package br.com.xpinc.mobile.facialbiometrics.shared.extensions;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lretrofit2/Response;", "", "FlutterError", "(Lretrofit2/Response;)Z"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ResponseExtensionsKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r3.rawResponse.code() == 143) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r3.rawResponse.code() == 200) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        r3 = br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt.IsEnabledMessageCompanion + 57;
        br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt.ColorUtils = r3 % 128;
        r3 = r3 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean FlutterError(retrofit2.Response<?> r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt.ColorUtils
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            okhttp3.Response r3 = r3.rawResponse
            int r3 = r3.code()
            r1 = 143(0x8f, float:2.0E-43)
            if (r3 != r1) goto L36
            goto L2b
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            okhttp3.Response r3 = r3.rawResponse
            int r3 = r3.code()
            r1 = 200(0xc8, float:2.8E-43)
            if (r3 != r1) goto L36
        L2b:
            int r3 = br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt.IsEnabledMessageCompanion
            int r3 = r3 + 57
            int r1 = r3 % 128
            br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt.ColorUtils = r1
            int r3 = r3 % r0
            r3 = 1
            goto L37
        L36:
            r3 = 0
        L37:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt.FlutterError(retrofit2.Response):boolean");
    }
}
