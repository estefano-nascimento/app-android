package io.ktor.client.features;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.features.HttpRedirect;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/client/features/Sender;", "Lio/ktor/client/call/HttpClientCall;", "origin", "Lio/ktor/client/request/HttpRequestBuilder;", "context", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "HttpRedirect.kt", FlutterError = "io.ktor.client.features.HttpRedirect$Feature$install$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {58}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class HttpRedirect$Feature$install$1 extends SuspendLambda implements Function4<Sender, HttpClientCall, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {
    final /* synthetic */ HttpRedirect $feature;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Object L$1;
    private /* synthetic */ Object L$2;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Sender sender = (Sender) this.L$0;
            HttpClientCall httpClientCall = (HttpClientCall) this.L$1;
            HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.L$2;
            if (this.$feature.getCheckHttpMethod() && !HttpRedirectKt.ALLOWED_FOR_REDIRECT.contains(httpClientCall.getRequest().getMethod())) {
                return httpClientCall;
            }
            HttpRedirect.Companion companion = HttpRedirect.INSTANCE;
            boolean allowHttpsDowngrade = this.$feature.getAllowHttpsDowngrade();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            obj = companion.handleCall(sender, httpRequestBuilder, httpClientCall, allowHttpsDowngrade, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Sender sender, HttpClientCall httpClientCall, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
        return ((HttpRedirect$Feature$install$1) create(sender, httpClientCall, httpRequestBuilder, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Continuation<Unit> create(Sender sender, HttpClientCall httpClientCall, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
        Intrinsics.checkNotNullParameter(sender, "");
        Intrinsics.checkNotNullParameter(httpClientCall, "");
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        Intrinsics.checkNotNullParameter(continuation, "");
        HttpRedirect$Feature$install$1 httpRedirect$Feature$install$1 = new HttpRedirect$Feature$install$1(this.$feature, continuation);
        httpRedirect$Feature$install$1.L$0 = sender;
        httpRedirect$Feature$install$1.L$1 = httpClientCall;
        httpRedirect$Feature$install$1.L$2 = httpRequestBuilder;
        return httpRedirect$Feature$install$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpRedirect$Feature$install$1(HttpRedirect httpRedirect, Continuation continuation) {
        super(4, continuation);
        this.$feature = httpRedirect;
    }
}
