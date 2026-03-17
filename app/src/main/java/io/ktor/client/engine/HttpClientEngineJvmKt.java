package io.ktor.client.engine;

import io.ktor.client.engine.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/engine/HttpClientEngine;", "Lkotlinx/coroutines/Job;", "parentJob", "Lkotlin/coroutines/CoroutineContext;", "createCallContext", "(Lio/ktor/client/engine/HttpClientEngine;Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class HttpClientEngineJvmKt {
    public static final Object createCallContext(HttpClientEngine httpClientEngine, Job job, Continuation<? super CoroutineContext> continuation) {
        CompletableJob completableJobIsEnabledMessage = JobKt.IsEnabledMessage(job);
        CoroutineContext coroutineContextPlus = httpClientEngine.getCoroutineContext().plus(completableJobIsEnabledMessage).plus(HttpClientEngineKt.getCALL_COROUTINE());
        Job job2 = (Job) continuation.get$context().get(Job.FlutterError);
        if (job2 != null) {
            CompletableJob completableJob = completableJobIsEnabledMessage;
            completableJob.invokeOnCompletion(new UtilsKt.AnonymousClass2(Job.DefaultImpls.IsEnabledMessage(job2, true, false, new UtilsKt$attachToUserJob$cleanupHandler$1(completableJob), 2)));
        }
        return coroutineContextPlus;
    }
}
