package io.ktor.client.features;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "content", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "HttpSend.kt", FlutterError = "io.ktor.client.features.HttpSend$Feature$install$1", IsEnabledMessage = {0, 0, 1, 1, 1, 1}, IsEnabledMessageCompanion = {92, 99, 108}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0"}, ToggleMessageCompanion = {"$this$intercept", "sender", "$this$intercept", "sender", "currentCall", "callChanged"})
final class HttpSend$Feature$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    final /* synthetic */ HttpSend $feature;
    final /* synthetic */ HttpClient $scope;
    int I$0;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: Removed duplicated region for block: B:19:0x008c A[PHI: r1 r6 r7 r8 r9
      0x008c: PHI (r1v7 int) = (r1v9 int), (r1v12 int) binds: [B:18:0x007b, B:25:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r6v3 java.util.Iterator) = (r6v5 java.util.Iterator), (r6v7 java.util.Iterator) binds: [B:18:0x007b, B:25:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r7v1 io.ktor.client.call.HttpClientCall) = (r7v5 io.ktor.client.call.HttpClientCall), (r7v6 io.ktor.client.call.HttpClientCall) binds: [B:18:0x007b, B:25:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r8v0 io.ktor.client.features.HttpSend$DefaultSender) = (r8v2 io.ktor.client.features.HttpSend$DefaultSender), (r8v4 io.ktor.client.features.HttpSend$DefaultSender) binds: [B:18:0x007b, B:25:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r9v0 io.ktor.util.pipeline.PipelineContext) = (r9v1 io.ktor.util.pipeline.PipelineContext), (r9v3 io.ktor.util.pipeline.PipelineContext) binds: [B:18:0x007b, B:25:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00ac -> B:24:0x00af). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b7 -> B:28:0x00b5). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.features.HttpSend$Feature$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        return ((HttpSend$Feature$install$1) create(pipelineContext, obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Continuation<Unit> create(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        Intrinsics.checkNotNullParameter(pipelineContext, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(continuation, "");
        HttpSend$Feature$install$1 httpSend$Feature$install$1 = new HttpSend$Feature$install$1(this.$feature, this.$scope, continuation);
        httpSend$Feature$install$1.L$0 = pipelineContext;
        httpSend$Feature$install$1.L$1 = obj;
        return httpSend$Feature$install$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpSend$Feature$install$1(HttpSend httpSend, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.$feature = httpSend;
        this.$scope = httpClient;
    }
}
