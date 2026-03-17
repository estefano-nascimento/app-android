package io.ktor.client.engine.mock;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/client/engine/mock/MockRequestHandleScope;", "", "Lkotlin/coroutines/CoroutineContext;", "callContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/coroutines/CoroutineContext;", "getCallContext$ktor_client_mock", "()Lkotlin/coroutines/CoroutineContext;"}, k = 1, mv = {1, 4, 1})
public final class MockRequestHandleScope {
    private final CoroutineContext callContext;

    public MockRequestHandleScope(CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "");
        this.callContext = coroutineContext;
    }

    /* JADX INFO: renamed from: getCallContext$ktor_client_mock, reason: from getter */
    public final CoroutineContext getCallContext() {
        return this.callContext;
    }
}
