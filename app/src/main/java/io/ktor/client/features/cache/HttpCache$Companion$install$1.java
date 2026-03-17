package io.ktor.client.features.cache;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.UtilsKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "content", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "HttpCache.kt", FlutterError = "io.ktor.client.features.cache.HttpCache$Companion$install$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {77}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class HttpCache$Companion$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    final /* synthetic */ HttpCache $feature;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PipelineContext pipelineContext = (PipelineContext) this.L$0;
            Object obj2 = this.L$1;
            if (!(obj2 instanceof OutgoingContent.NoContent)) {
                return Unit.INSTANCE;
            }
            if (!(!Intrinsics.areEqual(((HttpRequestBuilder) pipelineContext.getContext()).getMethod(), HttpMethod.INSTANCE.getGet())) && HttpCacheKt.canStore(((HttpRequestBuilder) pipelineContext.getContext()).getUrl().getProtocol())) {
                HttpCacheEntry httpCacheEntryFindResponse = this.$feature.findResponse((HttpRequestBuilder) pipelineContext.getContext(), (OutgoingContent) obj2);
                if (httpCacheEntryFindResponse == null) {
                    return Unit.INSTANCE;
                }
                if (!HttpCacheEntryKt.shouldValidate(httpCacheEntryFindResponse)) {
                    pipelineContext.finish();
                    HttpClientCall call = httpCacheEntryFindResponse.produceResponse$ktor_client_core().getCall();
                    this.L$0 = null;
                    this.label = 1;
                    if (pipelineContext.proceedWith(call, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    String str = httpCacheEntryFindResponse.getResponseHeaders().get(HttpHeaders.INSTANCE.getETag());
                    if (str != null) {
                        UtilsKt.header((HttpRequestBuilder) pipelineContext.getContext(), HttpHeaders.INSTANCE.getIfNoneMatch(), str);
                    }
                    String str2 = httpCacheEntryFindResponse.getResponseHeaders().get(HttpHeaders.INSTANCE.getLastModified());
                    if (str2 != null) {
                        UtilsKt.header((HttpRequestBuilder) pipelineContext.getContext(), HttpHeaders.INSTANCE.getIfModifiedSince(), str2);
                    }
                    return Unit.INSTANCE;
                }
            } else {
                return Unit.INSTANCE;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        return ((HttpCache$Companion$install$1) create(pipelineContext, obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Continuation<Unit> create(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        Intrinsics.checkNotNullParameter(pipelineContext, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(continuation, "");
        HttpCache$Companion$install$1 httpCache$Companion$install$1 = new HttpCache$Companion$install$1(this.$feature, continuation);
        httpCache$Companion$install$1.L$0 = pipelineContext;
        httpCache$Companion$install$1.L$1 = obj;
        return httpCache$Companion$install$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCache$Companion$install$1(HttpCache httpCache, Continuation continuation) {
        super(3, continuation);
        this.$feature = httpCache;
    }
}
