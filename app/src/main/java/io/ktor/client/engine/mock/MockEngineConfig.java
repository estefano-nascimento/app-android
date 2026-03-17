package io.ktor.client.engine.mock;

import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u000e\u001a\u00020\r22\u0010\f\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004¢\u0006\u0002\b\u000bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fRL\u0010\u0011\u001a4\u00120\u0012.\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004¢\u0006\u0002\b\u000b0\u00108\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/engine/mock/MockEngineConfig;", "Lio/ktor/client/engine/HttpClientEngineConfig;", "<init>", "()V", "Lkotlin/Function3;", "Lio/ktor/client/engine/mock/MockRequestHandleScope;", "Lio/ktor/client/request/HttpRequestData;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "Lio/ktor/client/request/HttpResponseData;", "", "Lkotlin/ExtensionFunctionType;", "handler", "", "addHandler", "(Lkotlin/jvm/functions/Function3;)V", "", "requestHandlers", "Ljava/util/List;", "getRequestHandlers", "()Ljava/util/List;", "", "reuseHandlers", "Z", "getReuseHandlers", "()Z", "setReuseHandlers", "(Z)V"}, k = 1, mv = {1, 4, 1})
public final class MockEngineConfig extends HttpClientEngineConfig {
    private final List<Function3<MockRequestHandleScope, HttpRequestData, Continuation<? super HttpResponseData>, Object>> requestHandlers = new ArrayList();
    private boolean reuseHandlers = true;

    public final void addHandler(Function3<? super MockRequestHandleScope, ? super HttpRequestData, ? super Continuation<? super HttpResponseData>, ? extends Object> handler) {
        Intrinsics.checkNotNullParameter(handler, "");
        this.requestHandlers.add(handler);
    }

    public final void setReuseHandlers(boolean z) {
        this.reuseHandlers = z;
    }

    public final boolean getReuseHandlers() {
        return this.reuseHandlers;
    }

    public final List<Function3<MockRequestHandleScope, HttpRequestData, Continuation<? super HttpResponseData>, Object>> getRequestHandlers() {
        return this.requestHandlers;
    }
}
