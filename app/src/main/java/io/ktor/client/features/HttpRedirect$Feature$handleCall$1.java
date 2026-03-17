package io.ktor.client.features;

import io.ktor.client.features.HttpRedirect;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0082@¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lio/ktor/client/features/Sender;", "Lio/ktor/client/request/HttpRequestBuilder;", "context", "Lio/ktor/client/call/HttpClientCall;", "origin", "", "allowHttpsDowngrade", "Lkotlin/coroutines/Continuation;", "continuation", "", "handleCall", "(Lio/ktor/client/features/Sender;Lio/ktor/client/request/HttpRequestBuilder;Lio/ktor/client/call/HttpClientCall;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "handleCall", ColorUtilsCompanion = "HttpRedirect.kt", FlutterError = "io.ktor.client.features.HttpRedirect$Feature", IsEnabledMessage = {0, 0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {94}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"}, ToggleMessageCompanion = {"$this$handleCall", "call", "requestBuilder", "originProtocol", "originAuthority", "allowHttpsDowngrade"})
final class HttpRedirect$Feature$handleCall$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HttpRedirect.Companion this$0;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleCall(null, null, null, false, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpRedirect$Feature$handleCall$1(HttpRedirect.Companion companion, Continuation continuation) {
        super(continuation);
        this.this$0 = companion;
    }
}
