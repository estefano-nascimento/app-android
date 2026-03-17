package io.ktor.client.features.logging;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponse;", "Lio/ktor/client/call/HttpClientCall;", "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Logging.kt", FlutterError = "io.ktor.client.features.logging.Logging$Companion$install$2", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {186, 188}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$intercept", "$this$intercept"})
final class Logging$Companion$install$2 extends SuspendLambda implements Function3<PipelineContext<HttpResponse, HttpClientCall>, HttpResponse, Continuation<? super Unit>, Object> {
    final /* synthetic */ Logging $feature;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069 A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11, types: [io.ktor.util.pipeline.PipelineContext] */
    /* JADX WARN: Type inference failed for: r0v2, types: [io.ktor.util.pipeline.PipelineContext] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v5, types: [io.ktor.util.pipeline.PipelineContext, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r0 = r4.L$0
            io.ktor.util.pipeline.PipelineContext r0 = (io.ktor.util.pipeline.PipelineContext) r0
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L16
            goto L5d
        L16:
            r5 = move-exception
            goto L73
        L18:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L20:
            java.lang.Object r1 = r4.L$0
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L71
            goto L3f
        L28:
            r0 = r1
            goto L73
        L2a:
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.Object r5 = r4.L$0
            r1 = r5
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            io.ktor.client.features.logging.Logging r5 = r4.$feature     // Catch: java.lang.Throwable -> L71
            r4.L$0 = r1     // Catch: java.lang.Throwable -> L71
            r4.label = r3     // Catch: java.lang.Throwable -> L71
            java.lang.Object r5 = r5.beginLogging(r4)     // Catch: java.lang.Throwable -> L71
            if (r5 != r0) goto L3f
            return r0
        L3f:
            io.ktor.client.features.logging.Logging r5 = r4.$feature     // Catch: java.lang.Throwable -> L71
            java.lang.Object r3 = r1.getContext()     // Catch: java.lang.Throwable -> L71
            io.ktor.client.call.HttpClientCall r3 = (io.ktor.client.call.HttpClientCall) r3     // Catch: java.lang.Throwable -> L71
            io.ktor.client.statement.HttpResponse r3 = r3.getResponse()     // Catch: java.lang.Throwable -> L71
            io.ktor.client.features.logging.Logging.access$logResponse(r5, r3)     // Catch: java.lang.Throwable -> L71
            java.lang.Object r5 = r1.getSubject()     // Catch: java.lang.Throwable -> L71
            r4.L$0 = r1     // Catch: java.lang.Throwable -> L71
            r4.label = r2     // Catch: java.lang.Throwable -> L71
            java.lang.Object r5 = r1.proceedWith(r5, r4)     // Catch: java.lang.Throwable -> L71
            if (r5 != r0) goto L5d
            return r0
        L5d:
            io.ktor.client.features.logging.Logging r5 = r4.$feature
            io.ktor.client.features.logging.LogLevel r5 = r5.getLevel()
            boolean r5 = r5.getBody()
            if (r5 != 0) goto L6e
            io.ktor.client.features.logging.Logging r5 = r4.$feature
            io.ktor.client.features.logging.Logging.access$doneLogging(r5)
        L6e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L71:
            r5 = move-exception
            goto L28
        L73:
            io.ktor.client.features.logging.Logging r1 = r4.$feature     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r0 = r0.getContext()     // Catch: java.lang.Throwable -> L7f
            io.ktor.client.call.HttpClientCall r0 = (io.ktor.client.call.HttpClientCall) r0     // Catch: java.lang.Throwable -> L7f
            io.ktor.client.features.logging.Logging.access$logResponseException(r1, r0, r5)     // Catch: java.lang.Throwable -> L7f
            throw r5     // Catch: java.lang.Throwable -> L7f
        L7f:
            r5 = move-exception
            io.ktor.client.features.logging.Logging r0 = r4.$feature
            io.ktor.client.features.logging.LogLevel r0 = r0.getLevel()
            boolean r0 = r0.getBody()
            if (r0 != 0) goto L91
            io.ktor.client.features.logging.Logging r0 = r4.$feature
            io.ktor.client.features.logging.Logging.access$doneLogging(r0)
        L91:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.features.logging.Logging$Companion$install$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(PipelineContext<HttpResponse, HttpClientCall> pipelineContext, HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        return ((Logging$Companion$install$2) create(pipelineContext, httpResponse, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Continuation<Unit> create(PipelineContext<HttpResponse, HttpClientCall> pipelineContext, HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        Intrinsics.checkNotNullParameter(pipelineContext, "");
        Intrinsics.checkNotNullParameter(httpResponse, "");
        Intrinsics.checkNotNullParameter(continuation, "");
        Logging$Companion$install$2 logging$Companion$install$2 = new Logging$Companion$install$2(this.$feature, continuation);
        logging$Companion$install$2.L$0 = pipelineContext;
        return logging$Companion$install$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Logging$Companion$install$2(Logging logging, Continuation continuation) {
        super(3, continuation);
        this.$feature = logging;
    }
}
