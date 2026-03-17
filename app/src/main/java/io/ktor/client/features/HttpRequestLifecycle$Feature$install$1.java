package io.ktor.client.features;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.io.NativeUtilsJvmKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "HttpRequestLifecycle.kt", FlutterError = "io.ktor.client.features.HttpRequestLifecycle$Feature$install$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {37}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"executionContext"})
final class HttpRequestLifecycle$Feature$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    final /* synthetic */ HttpClient $scope;
    private /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CompletableJob completableJob;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                completableJob = (CompletableJob) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    completableJob.IsEnabledMessage();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    try {
                        completableJob.IsEnabledMessageCompanion(th);
                        throw th;
                    } catch (Throwable th2) {
                        completableJob.IsEnabledMessage();
                        throw th2;
                    }
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PipelineContext pipelineContext = (PipelineContext) this.L$0;
        CompletableJob completableJobIsEnabledMessage = JobKt.IsEnabledMessage(((HttpRequestBuilder) pipelineContext.getContext()).getExecutionContext());
        NativeUtilsJvmKt.makeShared(completableJobIsEnabledMessage);
        CoroutineContext.Element element = this.$scope.getCoroutineContext().get(Job.FlutterError);
        Intrinsics.checkNotNull(element);
        HttpRequestLifecycleKt.attachToClientEngineJob(completableJobIsEnabledMessage, (Job) element);
        try {
            ((HttpRequestBuilder) pipelineContext.getContext()).setExecutionContext$ktor_client_core(completableJobIsEnabledMessage);
            this.L$0 = completableJobIsEnabledMessage;
            this.label = 1;
            if (pipelineContext.proceed(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            completableJob = completableJobIsEnabledMessage;
            completableJob.IsEnabledMessage();
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            completableJob = completableJobIsEnabledMessage;
            completableJob.IsEnabledMessageCompanion(th);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        return ((HttpRequestLifecycle$Feature$install$1) create(pipelineContext, obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Continuation<Unit> create(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        Intrinsics.checkNotNullParameter(pipelineContext, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(continuation, "");
        HttpRequestLifecycle$Feature$install$1 httpRequestLifecycle$Feature$install$1 = new HttpRequestLifecycle$Feature$install$1(this.$scope, continuation);
        httpRequestLifecycle$Feature$install$1.L$0 = pipelineContext;
        return httpRequestLifecycle$Feature$install$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpRequestLifecycle$Feature$install$1(HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.$scope = httpClient;
    }
}
