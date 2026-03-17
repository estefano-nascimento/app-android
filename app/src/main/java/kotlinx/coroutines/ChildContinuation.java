package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u0015\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lkotlinx/coroutines/ChildContinuation;", "Lkotlinx/coroutines/JobCancellingNode;", "Lkotlinx/coroutines/CancellableContinuationImpl;", "p0", "<init>", "(Lkotlinx/coroutines/CancellableContinuationImpl;)V", "", "", "FlutterError", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/CancellableContinuationImpl;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChildContinuation extends JobCancellingNode {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final CancellableContinuationImpl<?> IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        CancellableContinuationImpl<?> cancellableContinuationImpl = this.IsEnabledMessage;
        JobSupport jobSupport = this.IsEnabledMessage;
        if (jobSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            jobSupport = null;
        }
        cancellableContinuationImpl.ColorUtilsCompanion(cancellableContinuationImpl.FlutterError((Job) jobSupport));
        return Unit.INSTANCE;
    }

    public ChildContinuation(CancellableContinuationImpl<?> cancellableContinuationImpl) {
        this.IsEnabledMessage = cancellableContinuationImpl;
    }

    @Override // kotlinx.coroutines.CompletionHandlerBase
    public final void FlutterError(Throwable p0) {
        CancellableContinuationImpl<?> cancellableContinuationImpl = this.IsEnabledMessage;
        JobSupport jobSupport = this.IsEnabledMessage;
        if (jobSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            jobSupport = null;
        }
        cancellableContinuationImpl.ColorUtilsCompanion(cancellableContinuationImpl.FlutterError((Job) jobSupport));
    }
}
