package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\n8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/CompletableDeferredImpl;", "T", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/coroutines/Job;", "p0", "<init>", "(Lkotlinx/coroutines/Job;)V", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ColorUtilsCompanion", "(Ljava/lang/Object;)Z", "", "FlutterError", "(Ljava/lang/Throwable;)Z", "()Ljava/lang/Object;", "S_", "()Z", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CompletableDeferredImpl<T> extends JobSupport implements CompletableDeferred<T> {
    @Override // kotlinx.coroutines.JobSupport
    public final boolean S_() {
        return true;
    }

    public CompletableDeferredImpl(Job job) {
        super(true);
        ColorUtils(job);
    }

    @Override // kotlinx.coroutines.Deferred
    public final T ColorUtilsCompanion() {
        return (T) WakelockPlusApi();
    }

    @Override // kotlinx.coroutines.Deferred
    public final Object IsEnabledMessageCompanion(Continuation<? super T> continuation) {
        Object objColorUtilsCompanion = ColorUtilsCompanion((Continuation<Object>) continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objColorUtilsCompanion;
    }

    @Override // kotlinx.coroutines.CompletableDeferred
    public final boolean ColorUtilsCompanion(T p0) {
        return ToggleMessageCompanion(p0);
    }

    @Override // kotlinx.coroutines.CompletableDeferred
    public final boolean FlutterError(Throwable p0) {
        return ToggleMessageCompanion(new CompletedExceptionally(p0));
    }
}
