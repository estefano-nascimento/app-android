package kotlinx.coroutines;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\t\u001a\u00020\b*\u00020\u00052\u0010\b\u0002\u0010\u0001\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u0003\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0003\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\b*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0003\u001a\u00020\b*\u00020\u00052\u0010\b\u0002\u0010\u0001\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\u0003\u0010\n\u001a\u001b\u0010\t\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\t\u0010\u0012\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0005¢\u0006\u0004\b\t\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u0018\u001a\u00020\u0016*\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0017\"\u0015\u0010\u0014\u001a\u00020\u0000*\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/Job;", "p0", "Lkotlinx/coroutines/CompletableJob;", "IsEnabledMessage", "(Lkotlinx/coroutines/Job;)Lkotlinx/coroutines/CompletableJob;", "Lkotlin/coroutines/CoroutineContext;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/FlutterError;", "", "FlutterError", "(Lkotlin/coroutines/CoroutineContext;Ljava/util/concurrent/CancellationException;)V", "", "", "p1", "(Lkotlinx/coroutines/Job;Ljava/lang/String;Ljava/lang/Throwable;)V", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/DisposableHandle;", "(Lkotlinx/coroutines/Job;Lkotlinx/coroutines/DisposableHandle;)Lkotlinx/coroutines/DisposableHandle;", "(Lkotlin/coroutines/CoroutineContext;)V", "ColorUtils", "(Lkotlinx/coroutines/Job;)V", "", "(Lkotlin/coroutines/CoroutineContext;)Z", "ColorUtilsCompanion", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/Job;"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "kotlinx/coroutines/JobKt")
public final /* synthetic */ class JobKt__JobKt {
    public static final CompletableJob IsEnabledMessage(Job job) {
        return new JobImpl(job);
    }

    public static /* synthetic */ CompletableJob IsEnabledMessage$default(Job job, int i, Object obj) {
        if ((i & 1) != 0) {
            job = null;
        }
        return JobKt.IsEnabledMessage(job);
    }

    public static final DisposableHandle FlutterError(Job job, DisposableHandle disposableHandle) {
        return job.invokeOnCompletion(new DisposeOnCompletion(disposableHandle));
    }

    public static final Object IsEnabledMessageCompanion(Job job, Continuation<? super Unit> continuation) {
        job.cancel((CancellationException) null);
        Object objJoin = job.join(continuation);
        return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
    }

    public static final boolean IsEnabledMessage(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.get(Job.FlutterError);
        if (job != null) {
            return job.isActive();
        }
        return true;
    }

    public static /* synthetic */ void FlutterError$default(CoroutineContext coroutineContext, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        JobKt.FlutterError(coroutineContext, cancellationException);
    }

    public static final void FlutterError(CoroutineContext coroutineContext, CancellationException cancellationException) {
        Job job = (Job) coroutineContext.get(Job.FlutterError);
        if (job != null) {
            job.cancel(cancellationException);
        }
    }

    public static final void ColorUtils(Job job) {
        if (!job.isActive()) {
            throw job.getCancellationException();
        }
    }

    public static final void FlutterError(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.get(Job.FlutterError);
        if (job != null) {
            JobKt.ColorUtils(job);
        }
    }

    public static final void IsEnabledMessage(Job job, String str, Throwable th) {
        job.cancel(ExceptionsKt.IsEnabledMessage(str, th));
    }

    public static /* synthetic */ void IsEnabledMessage$default(Job job, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        JobKt.IsEnabledMessage(job, str, th);
    }

    public static /* synthetic */ void IsEnabledMessage$default(CoroutineContext coroutineContext, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        JobKt.IsEnabledMessage(coroutineContext, cancellationException);
    }

    public static final void IsEnabledMessage(CoroutineContext coroutineContext, CancellationException cancellationException) {
        Sequence<Job> children;
        Job job = (Job) coroutineContext.get(Job.FlutterError);
        if (job == null || (children = job.getChildren()) == null) {
            return;
        }
        Iterator<Job> it = children.iterator();
        while (it.hasNext()) {
            it.next().cancel(cancellationException);
        }
    }

    public static final Job ColorUtilsCompanion(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.get(Job.FlutterError);
        if (job != null) {
            return job;
        }
        StringBuilder sb = new StringBuilder("Current context doesn't contain Job in it: ");
        sb.append(coroutineContext);
        throw new IllegalStateException(sb.toString().toString());
    }
}
