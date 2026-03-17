package io.ktor.client.engine;

import io.ktor.client.HttpClientDsl;
import io.ktor.util.KtorExperimentalAPI;
import java.net.Proxy;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@HttpClientDsl
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR0\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016R(\u0010\u001a\u001a\u00020\u00198\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f"}, d2 = {"Lio/ktor/client/engine/HttpClientEngineConfig;", "", "<init>", "()V", "", "pipelining", "Z", "getPipelining", "()Z", "setPipelining", "(Z)V", "Ljava/net/Proxy;", "Lio/ktor/client/engine/IsEnabledMessage;", "proxy", "Ljava/net/Proxy;", "getProxy", "()Ljava/net/Proxy;", "setProxy", "(Ljava/net/Proxy;)V", "getProxy$annotations", "", "getResponse", "()Ljava/lang/Void;", "getResponse$annotations", "response", "", "threadsCount", "I", "getThreadsCount", "()I", "setThreadsCount", "(I)V", "getThreadsCount$annotations"}, k = 1, mv = {1, 4, 1})
public class HttpClientEngineConfig {
    private boolean pipelining;
    private Proxy proxy;
    private int threadsCount = 4;

    @KtorExperimentalAPI
    public static /* synthetic */ void getProxy$annotations() {
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Response config is deprecated. See [HttpPlainText] feature for charset configuration")
    public static /* synthetic */ void getResponse$annotations() {
    }

    @KtorExperimentalAPI
    public static /* synthetic */ void getThreadsCount$annotations() {
    }

    public final Void getResponse() {
        throw new IllegalStateException("Unbound [HttpClientCall] is deprecated. Consider using [request<HttpResponse>(block)] instead.".toString());
    }

    public final void setThreadsCount(int i) {
        this.threadsCount = i;
    }

    public final void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    public final void setPipelining(boolean z) {
        this.pipelining = z;
    }

    public final int getThreadsCount() {
        return this.threadsCount;
    }

    public final Proxy getProxy() {
        return this.proxy;
    }

    public final boolean getPipelining() {
        return this.pipelining;
    }
}
