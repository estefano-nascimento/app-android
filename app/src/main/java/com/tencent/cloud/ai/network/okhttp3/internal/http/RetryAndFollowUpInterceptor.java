package com.tencent.cloud.ai.network.okhttp3.internal.http;

import com.google.common.net.HttpHeaders;
import com.tencent.cloud.ai.network.okhttp3.Interceptor;
import com.tencent.cloud.ai.network.okhttp3.OkHttpClient;
import com.tencent.cloud.ai.network.okhttp3.Request;
import com.tencent.cloud.ai.network.okhttp3.RequestBody;
import com.tencent.cloud.ai.network.okhttp3.Response;
import com.tencent.cloud.ai.network.okhttp3.internal.connection.j;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes10.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {
    public final OkHttpClient IsEnabledMessage;

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient) {
        this.IsEnabledMessage = okHttpClient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0235 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x023a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0183  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.tencent.cloud.ai.network.okhttp3.internal.connection.c, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [javax.net.ssl.SSLSocketFactory] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [javax.net.ssl.HostnameVerifier] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [com.tencent.cloud.ai.network.okhttp3.e] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.tencent.cloud.ai.network.okhttp3.internal.http.RealInterceptorChain] */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.tencent.cloud.ai.network.okhttp3.internal.http.RetryAndFollowUpInterceptor] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.tencent.cloud.ai.network.okhttp3.internal.connection.j] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.cloud.ai.network.okhttp3.Response intercept(com.tencent.cloud.ai.network.okhttp3.Interceptor.Chain r31) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.http.RetryAndFollowUpInterceptor.intercept(com.tencent.cloud.ai.network.okhttp3.Interceptor$Chain):com.tencent.cloud.ai.network.okhttp3.Response");
    }

    private static int IsEnabledMessageCompanion(Response response, int i) {
        String strColorUtils = response.Messages_gKt.ColorUtils(HttpHeaders.RETRY_AFTER);
        if (strColorUtils == null) {
            strColorUtils = null;
        }
        if (strColorUtils == null) {
            return i;
        }
        if (strColorUtils.matches("\\d+")) {
            return Integer.valueOf(strColorUtils).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean FlutterError(IOException iOException, j jVar, boolean z, Request request) {
        boolean z2;
        if (!this.IsEnabledMessage.ICustomTabsServiceStubProxy) {
            return false;
        }
        if (z) {
            RequestBody requestBody = request.FlutterError;
            if (iOException instanceof FileNotFoundException) {
                return false;
            }
        }
        if ((iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z)) {
            return false;
        }
        com.tencent.cloud.ai.network.okhttp3.internal.connection.c cVar = jVar.ToggleMessageCompanion;
        synchronized (cVar.IsEnabledMessage) {
            z2 = cVar.ToggleMessage;
        }
        return z2 && jVar.ToggleMessageCompanion.ColorUtils();
    }
}
