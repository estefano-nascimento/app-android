package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.OpDescriptor;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lkotlinx/coroutines/ResumeAwaitOnCompletion;", "T", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/CancellableContinuationImpl;", "p0", "<init>", "(Lkotlinx/coroutines/CancellableContinuationImpl;)V", "", "", "FlutterError", "(Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "Lkotlinx/coroutines/CancellableContinuationImpl;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ResumeAwaitOnCompletion<T> extends JobNode {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CancellableContinuationImpl<T> IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        FlutterError(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResumeAwaitOnCompletion(CancellableContinuationImpl<? super T> cancellableContinuationImpl) {
        this.IsEnabledMessage = cancellableContinuationImpl;
    }

    @Override // kotlinx.coroutines.CompletionHandlerBase
    public final void FlutterError(Throwable p0) {
        Object obj;
        JobSupport jobSupport = this.IsEnabledMessage;
        if (jobSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            jobSupport = null;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = JobSupport.ColorUtils;
        while (true) {
            obj = atomicReferenceFieldUpdater.get(jobSupport);
            if (!(obj instanceof OpDescriptor)) {
                break;
            } else {
                ((OpDescriptor) obj).IsEnabledMessageCompanion(jobSupport);
            }
        }
        if (DebugKt.IsEnabledMessage() && !(!(obj instanceof Incomplete))) {
            throw new AssertionError();
        }
        if (obj instanceof CompletedExceptionally) {
            CancellableContinuationImpl<T> cancellableContinuationImpl = this.IsEnabledMessage;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(((CompletedExceptionally) obj).FlutterError)));
        } else {
            CancellableContinuationImpl<T> cancellableContinuationImpl2 = this.IsEnabledMessage;
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuationImpl2.resumeWith(Result.m1872constructorimpl(JobSupportKt.ColorUtilsCompanion(obj)));
        }
    }
}
